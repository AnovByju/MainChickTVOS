package com.ansub.tvhome;

import android.accessibilityservice.AccessibilityService;
import android.content.*;
import android.content.res.AssetFileDescriptor;
import android.database.ContentObserver;
import android.graphics.*;
import android.media.AudioManager;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.*;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.WeakHashMap;

/** Passive system-wide media-volume HUD. Stock remote and CEC remain untouched. */
public final class VolumeHud {
    private static final WeakHashMap<AccessibilityService,State> STATES=new WeakHashMap<>();
    private static final int STREAM=AudioManager.STREAM_MUSIC;
    private static final String VOLUME="android.media.VOLUME_CHANGED_ACTION";
    private static final String MUTE="android.media.STREAM_MUTE_CHANGED_ACTION";
    private static final String MASTER_MUTE="android.media.MASTER_MUTE_CHANGED_ACTION";
    private static final String STREAM_EXTRA="android.media.EXTRA_VOLUME_STREAM_TYPE";
    private static final String VALUE_EXTRA="android.media.EXTRA_VOLUME_STREAM_VALUE";
    private static final String PREV_EXTRA="android.media.EXTRA_PREV_VOLUME_STREAM_VALUE";
    private VolumeHud(){}

    /** Existing, user-enabled service calls this after Android binds it. */
    public static void start(AccessibilityService service){
        if(service==null)return;
        dispose(service);
        // Only this exact, physically measured Hisense configuration is eligible.
        // Its native bar remains present and continues receiving all remote input.
        WindowManager windows=(WindowManager)service.getSystemService(Context.WINDOW_SERVICE);
        if(!supportsGeometry(windows)||
                !service.getSharedPreferences("config",Context.MODE_PRIVATE).getBoolean("supplemental_volume_hud",true)){
            Log.i("VolumeHud","Native-only volume display; incompatible geometry or disabled");
            return;
        }
        try{
            State s=new State(service);STATES.put(service,s);s.start();
        }catch(RuntimeException e){Log.w("VolumeHud","Unable to start passive monitor",e);}
    }
    private static boolean supportsGeometry(WindowManager windows){
        if(windows==null||Build.VERSION.SDK_INT!=30||
                !"Hisense".equalsIgnoreCase(Build.MANUFACTURER)||
                !"SmartTV 4K FFM".equals(Build.MODEL)||
                !"songshan_emH_FFM".equals(Build.PRODUCT))return false;
        DisplayMetrics dm=new DisplayMetrics();
        windows.getDefaultDisplay().getRealMetrics(dm);
        return dm.widthPixels==1920&&dm.heightPixels==1080&&dm.densityDpi==320
                &&windows.getDefaultDisplay().getRotation()==Surface.ROTATION_0;
    }
    /** Optional visual treatment; never a system volume-panel replacement. */
    public static void setSupplementalEnabled(AccessibilityService service,boolean enabled){
        if(service==null)return;
        service.getSharedPreferences("config",Context.MODE_PRIVATE).edit()
                .putBoolean("supplemental_volume_hud",enabled).apply();
        start(service);
    }
    public static void dispose(AccessibilityService service){
        State s=STATES.remove(service);
        if(s!=null)s.dispose();
    }
    private static final class State {
        final AccessibilityService service;
        final Handler handler=new Handler(Looper.getMainLooper());
        final AudioManager audio;
        final WindowManager wm;
        HudView view;
        boolean receiverRegistered,observerRegistered,baseline;
        int lastVolume,lastPercent,lastMin,lastMax;
        boolean lastMute;
        SoundPool feedbackPool;
        int feedbackSample;
        boolean feedbackReady;
        long lastFeedbackAt=-1000L;
        final Runnable delayedRead=()->sample(true);
        final Runnable delayedRead2=()->sample(true);
        final Runnable hide=()->removeOverlay();
        final BroadcastReceiver receiver=new BroadcastReceiver(){
            @Override public void onReceive(Context context,Intent intent){
                if(intent==null)return;
                String action=intent.getAction();
                if((VOLUME.equals(action)||MUTE.equals(action))&&
                        intent.getIntExtra(STREAM_EXTRA,-1)!=STREAM)return;
                if(!VOLUME.equals(action)&&!MUTE.equals(action)&&!MASTER_MUTE.equals(action))return;
                // Only the AudioManager reading determines displayed volume.
                // Matching vendor reports can also extend the native mask lifetime.
                if(VOLUME.equals(action))observeVolumeBroadcast(intent);
                else observe();
            }
        };
        final ContentObserver observer=new ContentObserver(handler){
            @Override public void onChange(boolean selfChange,Uri uri){observe();}
            @Override public void onChange(boolean selfChange){observe();}
        };
        State(AccessibilityService service){
            this.service=service;
            audio=(AudioManager)service.getSystemService(Context.AUDIO_SERVICE);
            wm=(WindowManager)service.getSystemService(Context.WINDOW_SERVICE);
        }
        void start(){
            sample(false); // Baseline silently; launching the service must not display a HUD.
            preloadFeedback(); // Small bundled click, no network or per-step decoding.
            IntentFilter filter=new IntentFilter();
            filter.addAction(VOLUME);filter.addAction(MUTE);filter.addAction(MASTER_MUTE);
            try{
                if(Build.VERSION.SDK_INT>=33)
                    service.registerReceiver(receiver,filter,Context.RECEIVER_NOT_EXPORTED);
                else service.registerReceiver(receiver,filter);
                receiverRegistered=true;
            }catch(RuntimeException e){Log.w("VolumeHud","Volume broadcast unavailable",e);}
            // Some TV firmware dispatches its HAL-backed change directly to Settings.
            // Observe only known media-volume routes, including Hisense's hmdi_arc spelling.
            for(String key:new String[]{"volume_music","volume_music_speaker",
                    "volume_music_headset","volume_music_headphone","volume_music_bt_a2dp",
                    "volume_music_hdmi","volume_music_hdmi_arc","volume_music_hmdi_arc",
                    "volume_music_hdmi_earc","volume_music_usb_device"}){
                try{
                    service.getContentResolver().registerContentObserver(Settings.System.getUriFor(key),false,observer);
                    observerRegistered=true;
                }catch(RuntimeException ignored){}
            }
            Log.i("VolumeHud","Passive volume monitor bound; broadcast="+receiverRegistered+
                    ", settings="+observerRegistered);
        }
        void preloadFeedback(){
            try{
                SoundPool pool=new SoundPool.Builder().setMaxStreams(1)
                        .setAudioAttributes(new AudioAttributes.Builder()
                                .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build())
                        .build();
                feedbackPool=pool;
                pool.setOnLoadCompleteListener((loaded,id,status)->{
                    if(loaded==feedbackPool&&status==0)feedbackReady=true;
                });
                try(AssetFileDescriptor afd=service.getAssets().openFd("ui-sounds/click.wav")){
                    feedbackSample=pool.load(afd,1);
                }
                if(feedbackSample<=0)releaseFeedback();
            }catch(Exception e){releaseFeedback();Log.w("VolumeHud","Optional feedback sample unavailable",e);}
        }
        void playFeedback(int percent,boolean muted){
            SoundPool pool=feedbackPool;
            if(pool==null||!feedbackReady||feedbackSample<=0||muted||percent<=0)return;
            long now=SystemClock.uptimeMillis();
            // ARC can emit closely spaced updates. We play one verified change,
            // not each duplicate broadcast, with a short burst limit.
            if(now-lastFeedbackAt<115)return;
            try{
                if(audio==null||audio.isStreamMute(STREAM)||
                        audio.isStreamMute(AudioManager.STREAM_SYSTEM)||
                        audio.getStreamVolume(AudioManager.STREAM_SYSTEM)<=0)return;
                float level=percent/100f;
                // Moderate gain even at full TV volume. The OS still controls
                // output volume and its route; we never request audio focus.
                float gain=.12f+.34f*level;
                float pitch=.94f+.12f*level;
                if(pool.play(feedbackSample,gain,gain,1,0,pitch)!=0)lastFeedbackAt=now;
            }catch(RuntimeException ignored){}
        }
        void releaseFeedback(){
            SoundPool pool=feedbackPool;feedbackPool=null;feedbackReady=false;feedbackSample=0;
            if(pool!=null)try{pool.setOnLoadCompleteListener(null);pool.release();}catch(RuntimeException ignored){}
        }
        void observeVolumeBroadcast(Intent event){
            final int reported=event.getIntExtra(VALUE_EXTRA,Integer.MIN_VALUE);
            final int previous=event.getIntExtra(PREV_EXTRA,Integer.MIN_VALUE);
            boolean plausible=baseline&&reported>=lastMin&&reported<=lastMax&&
                    previous>=lastMin&&previous<=lastMax;
            // Hisense's ARC controller can start the stock panel before the
            // AudioManager change is visible. Pre-arm the opaque cover on a
            // plausible changed report, rendering the previous *actual* sample;
            // the normal sample immediately below becomes authoritative.
            if(view==null&&plausible&&previous==lastVolume&&reported!=previous&&showOverlay()){
                view.update(lastPercent,lastMute);stayVisible();
            }
            observe();
            // Native flags=257 extends its lifetime even for an unchanged ARC
            // report. Do likewise without triggering the sound or changing volume.
            if(view!=null&&plausible)stayVisible();
            // A physical press at an endpoint may report the same value. Only
            // this measured vendor's ARC-tagged report may create an unchanged
            // endpoint mask, and only when verified against actual sampled volume.
            boolean arcReport=event.getBooleanExtra("isSkipSetAudioPortGain",false)
                    &&event.getIntExtra("device",0)==0x40000;
            if(view==null&&arcReport&&plausible&&reported==previous&&reported==lastVolume
                    &&(lastPercent==0||lastPercent==100)&&showOverlay()){
                view.update(lastPercent,lastMute);stayVisible();
            }
        }
        void observe(){
            sample(true);
            // ARC reports volume asynchronously; re-read after delivery settles.
            handler.removeCallbacks(delayedRead);handler.removeCallbacks(delayedRead2);
            handler.postDelayed(delayedRead,150);handler.postDelayed(delayedRead2,500);
        }
        void sample(boolean show){
            if(audio==null)return;
            try{
                int max=audio.getStreamMaxVolume(STREAM);
                int min=Build.VERSION.SDK_INT>=28?audio.getStreamMinVolume(STREAM):0;
                int val=audio.getStreamVolume(STREAM);
                boolean mute=audio.isStreamMute(STREAM);
                if(max<=min)return;
                boolean volumeStep=baseline&&lastVolume!=val;
                boolean changed=baseline&&(volumeStep||lastMute!=mute);
                lastVolume=val;lastMute=mute;lastMin=min;lastMax=max;baseline=true;
                int percent=Math.max(0,Math.min(100,Math.round((val-min)*100f/(max-min))));
                lastPercent=percent;
                if(!show||!changed)return;
                if(!showOverlay())return;
                view.update(percent,mute);
                if(volumeStep)playFeedback(percent,mute);
                stayVisible();
                Log.d("VolumeHud","Observed media volume: "+percent+" mute="+mute);
            }catch(RuntimeException e){Log.w("VolumeHud","Volume state unavailable",e);}
        }
        boolean showOverlay(){
            if(!supportsGeometry(wm)){removeOverlay();return false;}
            if(view==null){
                HudView v=new HudView(service);
                // No transparent opening animation: the opaque cover must conceal
                // the native pixels immediately to avoid visually doubled text.
                WindowManager.LayoutParams lp=new WindowManager.LayoutParams(
                        684,84,
                        WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|
                        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE|
                        WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                        PixelFormat.TRANSLUCENT);
                // Measured stock media row: [658,968]–[1294,1040].
                // Cover only that row plus a six-pixel border. The transparent
                // native window extends much farther up; its other controls remain visible.
                lp.gravity=Gravity.TOP|Gravity.LEFT;
                lp.x=634;lp.y=962;
                lp.setTitle("MainChickTVOS volume");
                try{wm.addView(v,lp);}catch(RuntimeException e){Log.w("VolumeHud","Overlay unavailable",e);return false;}
                view=v;
            }
            return true;
        }
        void stayVisible(){
            handler.removeCallbacks(hide);
            if(view!=null){
                int timeout=3000;
                if(Build.VERSION.SDK_INT>=29){
                    AccessibilityManager am=(AccessibilityManager)service.getSystemService(Context.ACCESSIBILITY_SERVICE);
                    if(am!=null)timeout=am.getRecommendedTimeoutMillis(3000,AccessibilityManager.FLAG_CONTENT_CONTROLS);
                }
                // Native row uses a 3s timeout plus a 250ms exit, and ARC's
                // final duplicate callback may arrive late. Keep the cover
                // fully opaque through the exit with a 650ms additional margin.
                // Do not animate window alpha: that would unmask native pixels.
                handler.postDelayed(hide,Math.max(3000,timeout)+900);
            }
        }
        void removeOverlay(){
            handler.removeCallbacks(hide);
            HudView old=view;view=null;
            if(old!=null){
                old.animate().cancel();
                try{wm.removeViewImmediate(old);}catch(RuntimeException ignored){}
            }
        }
        void dispose(){
            removeOverlay();handler.removeCallbacksAndMessages(null);releaseFeedback();
            if(receiverRegistered)try{service.unregisterReceiver(receiver);}catch(RuntimeException ignored){}
            if(observerRegistered)try{service.getContentResolver().unregisterContentObserver(observer);}catch(RuntimeException ignored){}
            receiverRegistered=observerRegistered=false;
        }
    }
    /** Draws only an adaptive-size volume capsule, without sampling other apps. */
    private static final class HudView extends View{
        final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
        final RectF body=new RectF(0,0,684,84);
        final Path speaker=new Path(),glassClip=new Path();
        int percent=0;
        boolean muted=false;
        float fraction=0,target=0;
        long tickStart=0;
        float from=0;
        HudView(Context context){super(context);setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);}
        boolean hasValue;
        void update(int next,boolean mute){
            percent=next;muted=mute;
            float wanted=mute?0:next/100f;
            if(!hasValue){hasValue=true;fraction=target=wanted;tickStart=0;invalidate();return;}
            if(wanted!=target){
                from=fraction;target=wanted;tickStart=SystemClock.uptimeMillis();
            }
            invalidate();
        }
        @Override protected void onDraw(Canvas c){
            super.onDraw(c);
            if(tickStart>0){
                float t=Math.min(1f,(SystemClock.uptimeMillis()-tickStart)/115f);
                fraction=from+(target-from)*(1f-(1f-t)*(1f-t));
                if(t<1f)postInvalidateOnAnimation();else tickStart=0;
            }
            c.save();c.scale(getWidth()/684f,getHeight()/84f);
            // V4 glass: mask the stock volume rectangle with a single opaque base.
            // When Home is visible, the existing wallpaper-only Gaussian blur supplies
            // real contextual colors; other apps use a neutral glass approximation.
            p.setStyle(Paint.Style.FILL);p.setShader(null);p.setColor(0xff303032);
            c.drawRoundRect(body,42,42,p);
            c.save();glassClip.reset();glassClip.addRoundRect(body,42,42,Path.Direction.CW);c.clipPath(glassClip);
            Bitmap backdrop=HomeGlass.volumeBackdrop();int tint=150;
            if(backdrop!=null&&!backdrop.isRecycled()){
                p.setColor(Color.WHITE);p.setFilterBitmap(true);
                c.drawBitmap(backdrop,null,new RectF(-634,-962,1286,118),p);
                float peak=0;for(int k=0;k<3;k++){int x=Math.max(0,Math.min(backdrop.getWidth()-1,Math.round((.36f+k*.14f)*backdrop.getWidth())));int y=Math.min(backdrop.getHeight()-1,Math.round(.93f*backdrop.getHeight()));int color=backdrop.getPixel(x,y);peak=Math.max(peak,(.2126f*Color.red(color)+.7152f*Color.green(color)+.0722f*Color.blue(color))/255f);}
                tint=Math.min(213,122+Math.round(peak*84));
            }
            p.setShader(new LinearGradient(0,0,0,84,
                new int[]{Color.argb(tint+8,58,56,55),Color.argb(tint,37,36,36),Color.argb(tint+7,46,44,44)},
                new float[]{0,.55f,1},Shader.TileMode.CLAMP));c.drawRect(body,p);
            // A subtle top/bottom light reflection, not an oversized glossy slab.
            p.setShader(new LinearGradient(0,0,0,84,new int[]{0x08ffffff,0x02ffffff,0x00000000,0x06ffffff},new float[]{0,.23f,.74f,1},Shader.TileMode.CLAMP));c.drawRect(body,p);
            p.setShader(new LinearGradient(0,0,684,0,new int[]{0x25000000,0x00000000,0x00000000,0x22000000},new float[]{0,.055f,.945f,1},Shader.TileMode.CLAMP));c.drawRect(body,p);c.restore();
            p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.6f);
            RectF edge=new RectF(.8f,.8f,683.2f,83.2f);
            p.setShader(new LinearGradient(0,0,0,84,new int[]{0x74ffffff,0x1dffffff,0x13ffffff,0x62ffffff},new float[]{0,.27f,.72f,1},Shader.TileMode.CLAMP));c.drawRoundRect(edge,41.2f,41.2f,p);
            p.setStrokeWidth(1.2f);p.setShader(new LinearGradient(0,0,684,0,new int[]{0x73000000,0,0,0x64000000},new float[]{0,.065f,.935f,1},Shader.TileMode.CLAMP));c.drawRoundRect(edge,41.2f,41.2f,p);
            p.setShader(null);
            // Icon and volume track align with the native controls below this
            // non-touchable window. Input still belongs to the real stock row.
            c.save();c.translate(60,42);c.scale(.86f,.86f);
            p.setStyle(Paint.Style.FILL);p.setColor(0xfff8fbff);
            speaker.reset();speaker.moveTo(-21,-9);speaker.lineTo(-10,-9);
            speaker.lineTo(5,-22);speaker.lineTo(5,22);
            speaker.lineTo(-10,9);speaker.lineTo(-21,9);speaker.close();
            c.drawPath(speaker,p);
            p.setStyle(Paint.Style.STROKE);p.setStrokeCap(Paint.Cap.ROUND);
            p.setStrokeWidth(3.8f);
            if(muted||percent==0){
                c.drawLine(13,-9,28,9,p);c.drawLine(28,-9,13,9,p);
            }else{
                c.drawArc(0,-16,27,16,-53,106,false,p);
                if(percent>45)c.drawArc(-4,-25,44,25,-46,92,false,p);
            }
            c.restore();
            p.setStyle(Paint.Style.FILL);p.setStrokeCap(Paint.Cap.BUTT);
            // Measured native slider x764..1200 inclusive, relative x112..548.
            RectF rail=new RectF(130,36,566,48);
            p.setShader(new LinearGradient(0,36,0,48,new int[]{0x55000000,0x45ffffff},null,Shader.TileMode.CLAMP));c.drawRoundRect(rail,6,6,p);
            p.setShader(null);p.setColor(0x3cffffff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1);c.drawRoundRect(rail,6,6,p);p.setStyle(Paint.Style.FILL);
            if(fraction>.002f){
                float end=130+436*fraction;p.setColor(Color.WHITE);
                p.setShader(new LinearGradient(0,36,0,48,new int[]{0xfffdfdff,0xffcdd6df},null,Shader.TileMode.CLAMP));
                c.drawRoundRect(new RectF(130,36,end,48),6,6,p);p.setShader(null);
                p.setColor(0x31000000);c.drawCircle(end,43,9.2f,p);p.setColor(Color.WHITE);p.setShader(new LinearGradient(0,33,0,51,new int[]{0xffffffff,0xffd9e0e6},null,Shader.TileMode.CLAMP));c.drawCircle(end,42,8.0f,p);p.setShader(null);
            }
            p.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
            p.setTextSize(muted?20:27);p.setTextAlign(Paint.Align.CENTER);
            p.setColor(0xfffafaff);
            c.drawText(muted?"Mute":Integer.toString(percent),630,51,p);
            c.restore();
        }
    }
}
