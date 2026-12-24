package com.ansub.tvhome;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import java.util.Arrays;
import java.util.Calendar;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.io.InputStream;
import java.io.File;

/** Launcher-only live wallpaper. No overlay permission, network traffic or background video. */
public final class LiveWallpaper {
    private LiveWallpaper(){}
    private static final int AERIAL=15, TIME=16, PROCEDURAL=17;
    private static final String[] MODES={"Aerial Collection","Time of Day","Procedural","Snowy Mountains","Glacier","Tropical Island","Morning Hills","Pacific Sunset","Milky Way","Golden Gate Bridge","New York Skyline",OnlineWallpaperGallery.NAME,MacDynamicWallpapers.NAME};
    static final String[] STILL_FILES={"fjord.jpg","glacier.jpg","island.jpg","dawn.jpg","sunset.jpg","night.jpg","bridge.jpg","newyork.jpg"};
    // High-resolution offline landscape photographs. Never stream or decode video.
    private static final String[] PHOTOS={"wallpapers/fjord.jpg","wallpapers/glacier.jpg","wallpapers/island.jpg"};
    private static final String[] CREDITS={"Norway fjord / Bjoertvedt / CC BY-SA 3.0","Vatnajokull / Nicolamquin / CC BY 3.0","Hondaafushi / Syd Sujuaan / CC0"};
    private static final String[] TIME_PHOTOS={"wallpapers/dawn.jpg","wallpapers/island.jpg","wallpapers/sunset.jpg","wallpapers/night.jpg"};
    private static final String[] TIME_CREDITS={"Sunrise at Ooty / Siennapraisi / CC BY-SA 4.0","Hondaafushi / Syd Sujuaan / CC0","Ruby Beach sunset / C. Bubar / NPS public domain","Milky Way / binnyva / CC BY-SA 2.0"};
    private static final long ROTATION_MS=180000L, FADE_MS=1200L, TIME_CHECK_MS=30000L;
    private static int timePhase(){
      final int hour=Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
      if(hour>=5&&hour<9)return 0;
      if(hour>=9&&hour<17)return 1;
      if(hour>=17&&hour<20)return 2;
      return 3;
    }
    private static final ExecutorService DECODER=Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r,"wallpaper-decode");t.setDaemon(true);return t;});
    private static final WeakHashMap<Activity,State> STATES=new WeakHashMap<>();
    private static final int BG=0xff0d1627;
    private static final int[][] PALETTES={
      {0xff15203f,0xff495e7e,0xffbd8367,0xffe7ad78}, // sunrise
      {0xff102846,0xff3c6c89,0xff5cabb5,0xff94cad3}, // daylight
      {0xff28172b,0xff644360,0xffad6257,0xffe5a26d}, // sunset
      {0xff090f22,0xff162c45,0xff344e71,0xff6c7fa0}  // night
    };
    public static String[] extendNames(String[] original){
      if(original.length!=AERIAL)return original;
      String[] all=Arrays.copyOf(original,original.length+MODES.length);
      System.arraycopy(MODES,0,all,original.length,MODES.length);
      return all;
    }
    public static int[][] extendPalettes(int[][] original){
      if(original.length!=AERIAL)return original;
      int[][] all=Arrays.copyOf(original,original.length+MODES.length);
      all[AERIAL]=new int[]{0xff0d253a,0xff21475c,0xff071824,0x885cb9c9,0x665fa38a};
      all[TIME]=new int[]{0xff22192a,0xff5b3d59,0xff0d172a,0xaaed9a68,0x887b9bd3};
      all[PROCEDURAL]=new int[]{0xff101a32,0xff28455f,0xff101c29,0x8876cdd6,0x668a77ba};for(int i=18;i<all.length;i++)all[i]=all[AERIAL].clone();
      return all;
    }
    /** Returns true for live wallpaper, false for all original static and Custom modes. */
    public static boolean apply(Activity host,int index){
      if(host==null)return false;
      android.content.SharedPreferences prefs=host.getSharedPreferences("config",0);
      boolean restored=LocalProfileRestore.apply(host); if(restored){index=MacDynamicWallpapers.MODE;} if(!prefs.contains("wallpaper")){prefs.edit().putString("wallpaper",MacDynamicWallpapers.NAME).putInt("macDynamicGroup",1).apply();index=MacDynamicWallpapers.MODE;}
      State st=STATES.get(host);
      if(index<AERIAL||index>=AERIAL+MODES.length){
        if(st!=null){st.mode=-1;st.detach();}
        return false;
      }
      if(st==null){st=new State(host);STATES.put(host,st);}
      if(st.mode!=index||st.layer==null){
        st.detach(); st.mode=index;
        host.getWindow().setBackgroundDrawable(new ColorDrawable(BG));
        if(st.resumed)st.attach();
      }
      return true;
    }
    public static void refreshOnline(Activity host){State st=STATES.get(host);if(st!=null&&st.mode==OnlineWallpaperGallery.MODE&&st.resumed&&st.photos!=null){st.loadPhoto();return;}if(st!=null){st.detach();st.mode=-1;}apply(host,OnlineWallpaperGallery.MODE); }
    public static void refreshDynamic(Activity host){State st=STATES.get(host);if(st!=null){st.detach();st.mode=-1;}apply(host,MacDynamicWallpapers.MODE);MacDynamicWallpapers.scheduleCleanup(host);}
    public static void resume(Activity host){MacDynamicWallpapers.restoreCleanup(host);
      State st=STATES.get(host);
      if(st==null){st=new State(host);STATES.put(host,st);}
      st.resumed=true;
      if(st.mode>=AERIAL)st.attach();
    }
    public static void pause(Activity host){State st=STATES.get(host);if(st!=null){st.resumed=false;st.detach();}}
    public static void destroy(Activity host){State st=STATES.remove(host);if(st!=null){st.resumed=false;st.detach();}}
    public static boolean nextAerial(Activity host){State st=STATES.get(host);if(st==null||!st.resumed||st.mode!=AERIAL||st.photos==null)return false;st.handler.removeCallbacks(st.rotate);st.photo=(st.photo+1)%PHOTOS.length;st.loadPhoto();return true;}
    public static boolean isLive(Activity host){State st=STATES.get(host);return st!=null&&st.mode==PROCEDURAL&&st.layer!=null;}
    /** Only render the wallpaper layer, never the app cards or personal content. */
    public static android.graphics.Bitmap captureBackdrop(Activity host,int w,int h){
      State st=STATES.get(host);if(st==null||st.layer==null||st.gradient==null)return null;
      if(w<=0||h<=0)return null;
      Bitmap result=null;
      try{
        result=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);
        Canvas c=new Canvas(result);c.drawColor(BG);int gw=st.gradient.getWidth(),gh=st.gradient.getHeight();
        if(gw>0&&gh>0){c.save();c.scale(w/(float)gw,h/(float)gh);st.gradient.draw(c);c.restore();}
        if(st.photos!=null){st.photos.drawInto(c,w,h);c.drawColor(0x38000000);}
        return result;
      }catch(RuntimeException|OutOfMemoryError e){if(result!=null)result.recycle();return null;}
    }
    private static Bitmap decodeFileForDisplay(File f,Activity host){
      BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;BitmapFactory.decodeFile(f.getAbsolutePath(),o);int w=host.getResources().getDisplayMetrics().widthPixels,h=host.getResources().getDisplayMetrics().heightPixels;o.inSampleSize=1;while(o.outWidth/(o.inSampleSize*2)>=w&&o.outHeight/(o.inSampleSize*2)>=h)o.inSampleSize*=2;o.inJustDecodeBounds=false;o.inPreferredConfig=Bitmap.Config.ARGB_8888;o.inScaled=false;return BitmapFactory.decodeFile(f.getAbsolutePath(),o);
    }
    private static Bitmap fitToDisplay(Bitmap b,Activity host){
      if(b==null)return null;android.util.DisplayMetrics dm=host.getResources().getDisplayMetrics();
      float scale=Math.min(1f,Math.max(dm.widthPixels/(float)b.getWidth(),dm.heightPixels/(float)b.getHeight()));
      if(scale>=.98f)return b;try{Bitmap scaled=Bitmap.createScaledBitmap(b,Math.max(1,Math.round(b.getWidth()*scale)),Math.max(1,Math.round(b.getHeight()*scale)),true);if(scaled!=b)b.recycle();return scaled;}catch(RuntimeException|OutOfMemoryError ex){return b;}
    }
    private static final class State{
      final Activity host;
      final Handler handler=new Handler(Looper.getMainLooper());
      boolean resumed=false;
      int mode=-1, photo=0, failures=0, shownPhase=-1;
      volatile int generation=0;
      FrameLayout layer;
      GradientView gradient;
      PhotoView photos;
      final Runnable rotate=()->{if(mode==AERIAL)photo=(photo+1)%PHOTOS.length;loadPhoto();};
      State(Activity a){host=a;}
      void attach(){
        if(!resumed||host.isFinishing()||host.isDestroyed()||layer!=null||mode<AERIAL)return;
        View content=host.findViewById(android.R.id.content);
        if(!(content instanceof FrameLayout))return;
        FrameLayout parent=(FrameLayout)content;
        layer=new FrameLayout(host);
        layer.setFocusable(false);
        layer.setClickable(false);
        layer.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS);
        gradient=new GradientView(host,mode==TIME);
        layer.addView(gradient,new FrameLayout.LayoutParams(-1,-1));
        if(mode==AERIAL||mode==TIME||mode>=18){
          photos=new PhotoView(host);
          layer.addView(photos,new FrameLayout.LayoutParams(-1,-1));
          View shade=new View(host);shade.setBackgroundColor(0x38000000);shade.setFocusable(false);
          layer.addView(shade,new FrameLayout.LayoutParams(-1,-1));

        }
        parent.addView(layer,0,new FrameLayout.LayoutParams(-1,-1));
        if(photos!=null){failures=0;shownPhase=-1;loadPhoto();if(mode==MacDynamicWallpapers.MODE)MacDynamicWallpapers.prefetch(host,MacDynamicWallpapers.group(host));}
      }
      void detach(){
        generation++;
        handler.removeCallbacks(rotate);
        if(gradient!=null)gradient.running=false;
        if(layer!=null&&layer.getParent() instanceof ViewGroup)((ViewGroup)layer.getParent()).removeView(layer);
        if(photos!=null)photos.release();
        layer=null;gradient=null;photos=null;
      }
      private void showMacPreview(final int group,final int phase){
        if(photos==null||photos.current!=null)return;
        final int ticket=++generation;
        DECODER.execute(()->{
          Bitmap result=null;
          String preview=MacWallpaperCatalog.photos(phase,1).get(0).thumb;
          try(InputStream in=host.getAssets().open(preview.substring("asset:".length()))){
            BitmapFactory.Options options=new BitmapFactory.Options();options.inPreferredConfig=Bitmap.Config.RGB_565;
            result=BitmapFactory.decodeStream(in,null,options);
          }catch(Exception|OutOfMemoryError ignored){}
          final Bitmap thumbnail=result;
          handler.post(()->{
            if(thumbnail==null)return;
            if(ticket!=generation||!resumed||photos==null||photos.current!=null||mode!=MacDynamicWallpapers.MODE||
                MacDynamicWallpapers.group(host)!=group){thumbnail.recycle();return;}
            photos.setPhoto(thumbnail,150L);
            if(gradient!=null)gradient.running=false;
            HomeGlass.backdropChanged(host);
          });
        });
      }
      void loadMacDynamic(){
        final int group=MacDynamicWallpapers.group(host),desired=MacDynamicWallpapers.phase(group);
        if(desired<0)return;
        int selected=desired;
        if(!MacDynamicWallpapers.ready(host,desired)){
          MacDynamicWallpapers.ensure(host,desired,ok->{if(ok&&resumed&&mode==MacDynamicWallpapers.MODE&&MacDynamicWallpapers.group(host)==group){handler.removeCallbacks(rotate);handler.post(rotate);}});
          if(shownPhase>=0){handler.postDelayed(rotate,TIME_CHECK_MS);return;}
          selected=MacDynamicWallpapers.fallback(host,group);
          if(selected<0){showMacPreview(group,desired);handler.postDelayed(rotate,TIME_CHECK_MS);return;}
        }
        if(shownPhase==selected){handler.postDelayed(rotate,TIME_CHECK_MS);return;}
        final int chosen=selected,ticket=++generation;
        DECODER.execute(()->{
          Bitmap b=null;try{b=decodeFileForDisplay(MacDynamicWallpapers.file(host,chosen),host);}catch(Exception|OutOfMemoryError ignored){}
          final Bitmap next=fitToDisplay(b,host);handler.post(()->{
            if(ticket!=generation||!resumed||photos==null||mode!=MacDynamicWallpapers.MODE||MacDynamicWallpapers.group(host)!=group){if(next!=null)next.recycle();return;}
            if(next!=null){shownPhase=chosen;photos.setPhoto(next,FADE_MS);if(gradient!=null)gradient.running=false;handler.postDelayed(()->{if(resumed&&ticket==generation)HomeGlass.backdropChanged(host);},1250);android.util.Log.i("MacDynamic","Displayed group "+group+" variant "+chosen);}
            handler.postDelayed(rotate,TIME_CHECK_MS);
          });
        });
      }
      void loadPhoto(){
        if(!resumed||(mode==PROCEDURAL||mode<AERIAL)||photos==null)return;
        handler.removeCallbacks(rotate);
        if(mode==MacDynamicWallpapers.MODE){loadMacDynamic();return;}
        final boolean timed=mode==TIME;final boolean still=mode>=18;final int expected=mode;
        final boolean online=mode==OnlineWallpaperGallery.MODE;final int chosen=still?mode-18:timed?timePhase():photo;
        if(timed&&chosen==shownPhase){handler.postDelayed(rotate,TIME_CHECK_MS);return;}
        final int ticket=++generation;
        final String path=online?"online-wallpaper.jpg":still?"wallpapers/"+STILL_FILES[chosen]:timed?TIME_PHOTOS[chosen]:PHOTOS[chosen];
        final String credit=online?host.getSharedPreferences("config",0).getString("onlineWallpaperCredit","Wikimedia Commons"):still?new String[]{CREDITS[0],CREDITS[1],CREDITS[2],TIME_CREDITS[0],TIME_CREDITS[2],TIME_CREDITS[3],"Umer Sayyam / CC0", "Davidswiki / CC BY-SA 4.0"}[chosen]:timed?TIME_CREDITS[chosen]:CREDITS[chosen];
        final android.util.DisplayMetrics dm=host.getResources().getDisplayMetrics();
        final int sw=Math.max(dm.widthPixels,dm.heightPixels);
        final android.app.ActivityManager am=(android.app.ActivityManager)host.getSystemService(Activity.ACTIVITY_SERVICE);
        // Keep full 4K only on 4K displays with enough app heap. 1080p is sufficient for the rest.
        final boolean use4K=sw>=3200&&am!=null&&am.getMemoryClass()>=192&&!am.isLowRamDevice();
        DECODER.execute(()->{
          if(ticket!=generation)return;
          Bitmap b=null;
          try{
            BitmapFactory.Options opts=new BitmapFactory.Options();
            opts.inSampleSize=online||use4K?1:2;opts.inScaled=false;opts.inPreferredConfig=use4K?Bitmap.Config.ARGB_8888:Bitmap.Config.RGB_565;
            if(online)b=decodeFileForDisplay(new File(host.getFilesDir(),path),host);else try(InputStream in=host.getAssets().open(path)){b=BitmapFactory.decodeStream(in,null,opts);}
          }catch(Exception|OutOfMemoryError ignored){}
          final Bitmap next=fitToDisplay(b,host);
          handler.post(()->{
            if(ticket!=generation||photos==null||!resumed||mode!=expected){if(next!=null)next.recycle();return;}
            if(next==null){
              if(timed){handler.postDelayed(rotate,TIME_CHECK_MS);return;}
              if(!still&&++failures<PHOTOS.length){photo=(photo+1)%PHOTOS.length;loadPhoto();}
              return;
            }
            failures=0;if(timed)shownPhase=chosen;
            photos.setPhoto(next,still?220L:FADE_MS);
            if(gradient!=null)gradient.running=false;
            if(!still)handler.postDelayed(rotate,timed?TIME_CHECK_MS:ROTATION_MS);handler.postDelayed(()->{if(resumed&&generation==ticket)HomeGlass.backdropChanged(host);},still?300:1250);
          });
        });
      }
    }
    private static final class PhotoView extends View{
      final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG|Paint.DITHER_FLAG);
      final RectF dest=new RectF();
      Bitmap current,previous;
      long fadeStart,fadeDuration=FADE_MS;
      PhotoView(Activity host){super(host);setFocusable(false);setClickable(false);}
      void setPhoto(Bitmap next,long duration){
        // Retire any old frame safely via GC once RenderThread releases it.
        previous=current;current=next;fadeDuration=duration;fadeStart=SystemClock.elapsedRealtime();invalidate();
      }
      void release(){
        current=null;previous=null;
        // Drop references after detaching; avoid recycling buffers still referenced by RenderThread.
        // VM will release them when display lists are done.
      }
      void drawPhoto(Canvas c,Bitmap b,int w,int h,int alpha){
        if(b==null||b.isRecycled()||alpha<=0)return;
        float scale=Math.max(w/(float)b.getWidth(),h/(float)b.getHeight());
        float bw=b.getWidth()*scale,bh=b.getHeight()*scale;
        dest.set((w-bw)*.5f,(h-bh)*.5f,(w+bw)*.5f,(h+bh)*.5f);
        paint.setAlpha(alpha);c.drawBitmap(b,null,dest,paint);paint.setAlpha(255);
      }
      float progress(){float f=Math.min(1f,(SystemClock.elapsedRealtime()-fadeStart)/(float)fadeDuration);return f*f*(3f-2f*f);}
      void drawInto(Canvas c,int w,int h){
        float fade=progress();drawPhoto(c,previous,w,h,255);drawPhoto(c,current,w,h,Math.round(255*fade));
      }
      @Override protected void onDraw(Canvas c){
        super.onDraw(c);drawInto(c,getWidth(),getHeight());
        if(current!=null&&progress()<1f&&isShown())postInvalidateOnAnimation();
        else previous=null;
      }
    }
    private static final class GradientView extends View{
      final boolean time;
      final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
      final long born=SystemClock.elapsedRealtime();
      boolean running=true;
      GradientView(Activity host,boolean td){super(host);time=td;setFocusable(false);setClickable(false);}
      @Override protected void onAttachedToWindow(){super.onAttachedToWindow();running=true;invalidate();}
      @Override protected void onDetachedFromWindow(){running=false;super.onDetachedFromWindow();}
      static int mix(int a,int b,float f){
        f=Math.max(0,Math.min(1,f));
        return Color.argb(255,Math.round(Color.red(a)+(Color.red(b)-Color.red(a))*f),Math.round(Color.green(a)+(Color.green(b)-Color.green(a))*f),Math.round(Color.blue(a)+(Color.blue(b)-Color.blue(a))*f));
      }
      int[] timePalette(){
        Calendar c=Calendar.getInstance();
        float hour=c.get(Calendar.HOUR_OF_DAY)+c.get(Calendar.MINUTE)/60f;
        // Anchors 06:00 sunrise, 12:00 daylight, 18:00 sunset, 00:00 night.
        float phase=hour/6f; int from=((int)phase+3)%4,to=(from+1)%4;
        float f=phase-(int)phase; f=f*f*(3f-2f*f);
        int[] out=new int[4]; for(int i=0;i<4;i++)out[i]=mix(PALETTES[from][i],PALETTES[to][i],f);
        return out;
      }
      void glow(Canvas c,float x,float y,float radius,int col,int alpha){
        int edge=col&0xffffff;
        paint.setShader(new RadialGradient(x,y,radius,new int[]{(alpha<<24)|edge,edge},null,Shader.TileMode.CLAMP));
        c.drawRect(0,0,getWidth(),getHeight(),paint);
        paint.setShader(null);
      }
      @Override protected void onDraw(Canvas c){
        super.onDraw(c);
        int w=getWidth(),h=getHeight();if(w==0||h==0)return;
        float sec=(SystemClock.elapsedRealtime()-born)/1000f, t=sec*(float)(Math.PI*2/90.0);
        int[] colors=time?timePalette():new int[]{
          0xff121831,0xff1e3854,0xff31808d,0xff805f9c
        };
        float radius=(float)Math.hypot(w,h)*.73f;
        paint.setShader(new LinearGradient(0,0,w,h,colors[0],mix(colors[0],colors[1],.78f),Shader.TileMode.CLAMP));
        c.drawRect(0,0,w,h,paint);paint.setShader(null);
        glow(c,w*(.50f+.29f*(float)Math.sin(t)),h*(.23f+.23f*(float)Math.cos(t*.83f)),radius,colors[2],170);
        glow(c,w*(.46f+.40f*(float)Math.cos(t*.72f)),h*(.66f+.22f*(float)Math.sin(t*.63f)),radius*.8f,colors[3],122);
        paint.setShader(new LinearGradient(0,h*.45f,0,h,0x00000000,0x80000000,Shader.TileMode.CLAMP));
        c.drawRect(0,0,w,h,paint);paint.setShader(null);
        // Video-decoder-free 12 FPS; pauses entirely with Activity.
        if(running&&isShown())postInvalidateDelayed(83);
      }
    }
}
