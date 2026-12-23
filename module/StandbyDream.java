package com.ansub.tvhome;

import android.app.Activity;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.*;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.service.dreams.DreamService;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Android ambient screensaver. Remote input still exits; no media commands or extra dim layer. */
public final class StandbyDream extends DreamService {
  private Scene scene;
  @Override public void onAttachedToWindow(){super.onAttachedToWindow();setInteractive(false);setFullscreen(true);setScreenBright(false);scene=new Scene(this);scene.prepareEntrance();setContentView(scene);}
  @Override public void onDreamingStarted(){super.onDreamingStarted();if(scene!=null){scene.start();scene.enter();}}
  @Override public void onDreamingStopped(){if(scene!=null){scene.exit(null);scene.stop(true);}super.onDreamingStopped();}
  @Override public void onDetachedFromWindow(){if(scene!=null){scene.animate().cancel();scene.stop();scene.release();scene=null;}super.onDetachedFromWindow();}
  public static void preview(Activity host){
    Dialog d=new Dialog(host,android.R.style.Theme_Material_NoActionBar_Fullscreen);
    Scene s=new Scene(host);s.prepareEntrance();d.setContentView(s);d.setOnKeyListener((dialog,key,e)->{if(e.getAction()==android.view.KeyEvent.ACTION_UP)s.exit(d::dismiss);return true;});s.setOnClickListener(v->s.exit(d::dismiss));d.setOnDismissListener(x->{s.animate().cancel();s.stop();s.release();});
    Window w=d.getWindow();if(w!=null){w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);w.setWindowAnimations(0);}
    s.start();d.show();if(w!=null){w.setLayout(-1,-1);w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);}s.enter();
  }

  private static final ExecutorService DECODER=Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r,"standby-wallpaper");t.setDaemon(true);return t;});
  private static final String[] LOCAL_NAMES={"Snowy Mountains","Glacier","Tropical Island","Morning Hills","Pacific Sunset","Milky Way","Golden Gate Bridge","New York Skyline"};
  private static final String[] LOCAL_CREDITS={"Norway fjord / Bjoertvedt / CC BY-SA 3.0","Vatnajokull / Nicolamquin / CC BY 3.0","Hondaafushi / Syd Sujuaan / CC0","Sunrise at Ooty / Siennapraisi / CC BY-SA 4.0","Ruby Beach sunset / C. Bubar / NPS public domain","Milky Way / binnyva / CC BY-SA 2.0","Umer Sayyam / CC0","Davidswiki / CC BY-SA 4.0"};
  private static final int[] DEFAULT_PALETTE={0xff172638,0xff26394e,0xff111827,0x885b6e88,0x66546b85};

  private static final class Picture {
    final String key,asset,credit;
    final File file;
    Picture(String key,String asset,File file,String credit){this.key=key;this.asset=asset;this.file=file;this.credit=credit;}
  }

  private static final class AlbumIcon extends View {
    private final Handler handler=new Handler(Looper.getMainLooper());
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
    private final Matrix matrix=new Matrix();
    private final Path noteBeam=new Path();
    private Bitmap artwork;
    private BitmapShader shader;
    private boolean playing,ticking;
    private long lastFrame;
    private final Runnable spin=new Runnable(){@Override public void run(){
      if(!canSpin()){ticking=false;lastFrame=0;return;}
      long now=SystemClock.uptimeMillis();
      setRotation((getRotation()+Math.min(160L,now-lastFrame)*.025f)%360f);lastFrame=now;
      handler.postDelayed(this,83L);
    }};
    AlbumIcon(Context c){
      super(c);setFocusable(false);setClickable(false);setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
      noteBeam.moveTo(-4,-15);noteBeam.lineTo(17,-20);noteBeam.lineTo(17,-14);noteBeam.lineTo(-4,-9);noteBeam.close();
    }
    void setArtwork(Bitmap b){
      if(artwork==b)return;artwork=b;updateShader();invalidate();
    }
    void setSpinning(boolean value){playing=value;updateSpin();}
    private boolean canSpin(){return playing&&isAttachedToWindow()&&isShown()&&getWindowVisibility()==View.VISIBLE;}
    private void updateSpin(){
      if(handler==null)return;
      boolean active=canSpin();
      if(active&&!ticking){ticking=true;lastFrame=SystemClock.uptimeMillis();handler.postDelayed(spin,83L);}
      else if(!active){ticking=false;lastFrame=0;handler.removeCallbacks(spin);}
    }
    @Override protected void onAttachedToWindow(){super.onAttachedToWindow();updateSpin();}
    @Override protected void onDetachedFromWindow(){handler.removeCallbacks(spin);ticking=false;lastFrame=0;super.onDetachedFromWindow();}
    @Override protected void onVisibilityChanged(View changedView,int visibility){super.onVisibilityChanged(changedView,visibility);updateSpin();}
    @Override protected void onWindowVisibilityChanged(int visibility){super.onWindowVisibilityChanged(visibility);updateSpin();}
    @Override protected void onSizeChanged(int w,int h,int oldw,int oldh){super.onSizeChanged(w,h,oldw,oldh);updateShader();}
    private void updateShader(){
      shader=null;if(artwork==null||artwork.isRecycled()||getWidth()==0||getHeight()==0)return;
      float side=Math.min(getWidth(),getHeight()),scale=Math.max(side/artwork.getWidth(),side/artwork.getHeight());
      shader=new BitmapShader(artwork,Shader.TileMode.CLAMP,Shader.TileMode.CLAMP);
      matrix.setScale(scale,scale);matrix.postTranslate((getWidth()-artwork.getWidth()*scale)/2f,(getHeight()-artwork.getHeight()*scale)/2f);
      shader.setLocalMatrix(matrix);
    }
    @Override protected void onDraw(Canvas canvas){
      super.onDraw(canvas);float size=Math.min(getWidth(),getHeight());
      paint.setStyle(Paint.Style.FILL);paint.setShader(shader);
      if(shader!=null){paint.setColor(Color.WHITE);canvas.drawCircle(getWidth()/2f,getHeight()/2f,size/2f,paint);}
      else{
        paint.setColor(0x66596c80);canvas.drawCircle(getWidth()/2f,getHeight()/2f,size/2f,paint);
        canvas.save();canvas.translate(getWidth()/2f,getHeight()/2f);canvas.scale(size/72f,size/72f);
        paint.setColor(0xfff6f6f6);canvas.drawOval(-13,8,-1,18,paint);canvas.drawOval(5,3,17,13,paint);canvas.drawRoundRect(-4,-15,0,13,2,2,paint);canvas.drawRoundRect(13,-20,17,8,2,2,paint);canvas.drawPath(noteBeam,paint);canvas.restore();
      }
      paint.setShader(null);
      // Rotation is a property animation, not a bitmap redraw. No hardware layer duplication.
    }
  }

  static final class Scene extends FrameLayout {
    private final Context app;
    private final SharedPreferences prefs;
    private final Handler handler=new Handler(Looper.getMainLooper());
    private final Paint p=new Paint(3);
    private final TextPaint textPaint=new TextPaint(3);
    private final GlassClock.DigitLine clockLine=new GlassClock.DigitLine();
    private final RectF photoRect=new RectF();
    private final AlbumIcon album;
    private float mediaX,mediaY,mediaTextX,mediaTextWidth;
    private int minuteOfHour,albumSide;
    private Bitmap photo,glass,mediaArt;
    private String selectedMode="",requestedKey="",loadedKey="",credit="";
    private int[] palette=DEFAULT_PALETTE;
    private boolean running,procedural,closing;
    private long start;
    private int aerialStart,macRequested=-1,loadVersion;
    private long currentMinute=-1;
    private String clockText="",dateText="";

    private final MediaSessionManager mediaManager;
    private final ComponentName mediaListener;
    private MediaController media;
    private boolean listening;
    private String mediaTitle="",mediaArtist="",mediaState="",mediaIdentity="";
    private final MediaSessionManager.OnActiveSessionsChangedListener sessions=items->chooseMedia(items);
    private final MediaController.Callback mediaCallbacks=new MediaController.Callback(){
      @Override public void onMetadataChanged(MediaMetadata m){refreshMedia();}
      @Override public void onPlaybackStateChanged(PlaybackState s){refreshMedia();}
      @Override public void onSessionDestroyed(){selectMedia();}
    };
    private final Runnable tick=new Runnable(){public void run(){
      if(!running)return;resolveWallpaper();refreshClock();
      if(!listening)selectMedia();invalidate();
      handler.postDelayed(this,Math.min(30000L,Math.max(500L,60000L-System.currentTimeMillis()%60000L)));
    }};

    Scene(Context c){
      super(c);app=c.getApplicationContext();prefs=app.getSharedPreferences("config",0);
      mediaManager=(MediaSessionManager)app.getSystemService(Context.MEDIA_SESSION_SERVICE);
      mediaListener=new ComponentName(app,MediaAccessService.class);
      setContentDescription("Ambient clock, wallpaper and current media");setBackgroundColor(0xff172638);setWillNotDraw(false);setClipChildren(false);setClipToPadding(false);
      album=new AlbumIcon(c);album.setVisibility(View.GONE);addView(album,new FrameLayout.LayoutParams(1,1));
    }
    void start(){
      if(running)return;running=true;start=SystemClock.elapsedRealtime();aerialStart=Math.max(0,homeStateInt(15,"photo"))%3;
      currentMinute=-1;resolveWallpaper();refreshClock();selectMedia();handler.removeCallbacks(tick);handler.postDelayed(tick,1000);
    }
    void prepareEntrance(){closing=false;setAlpha(.18f);setScaleX(.985f);setScaleY(.985f);}
    private boolean motionEnabled(){return Build.VERSION.SDK_INT<26||ValueAnimator.areAnimatorsEnabled();}
    void enter(){
      closing=false;animate().cancel();
      if(!motionEnabled()){setAlpha(1f);setScaleX(1f);setScaleY(1f);return;}
      animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(600L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
    }
    void exit(Runnable after){
      if(closing)return;closing=true;animate().cancel();
      if(!motionEnabled()||!isAttachedToWindow()){setAlpha(0f);if(after!=null)after.run();return;}
      animate().alpha(0f).scaleX(.985f).scaleY(.985f).setDuration(600L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(after).start();
    }
    void stop(){stop(false);}
    void stop(boolean preserveVisual){
      if(!running)return;running=false;loadVersion++;requestedKey="";handler.removeCallbacks(tick);macRequested=-1;
      if(listening&&mediaManager!=null){try{mediaManager.removeOnActiveSessionsChangedListener(sessions);}catch(Exception ignored){}listening=false;}
      setMedia(null);album.setSpinning(false);if(!preserveVisual)clearMedia();
    }
    void release(){
      // RenderThread can still own the previous frame. Drop references rather than recycling displayed bitmaps.
      photo=null;glass=null;mediaArt=null;album.setSpinning(false);album.setArtwork(null);loadedKey="";requestedKey="";selectedMode="";
    }

    /** Reads our launcher's own retained state for the current Aerial or Mac variant, if still available. */
    private int homeStateInt(int expectedMode,String name){
      try{
        Field f=LiveWallpaper.class.getDeclaredField("STATES");f.setAccessible(true);
        Object o=f.get(null);if(!(o instanceof Map))return -1;
        for(Object value:((Map<?,?>)o).values()){
          if(value==null)continue;Class<?> type=value.getClass();
          Field mode=type.getDeclaredField("mode");mode.setAccessible(true);
          if(mode.getInt(value)!=expectedMode)continue;
          Field v=type.getDeclaredField(name);v.setAccessible(true);return v.getInt(value);
        }
      }catch(Exception ignored){}
      return -1;
    }
    private int[] paletteFor(String name){
      try{
        Class<?> main=Class.forName(StandbyDream.class.getName().replace("StandbyDream","MainActivity"));
        Field names=main.getDeclaredField("WALLPAPER_NAMES"),colors=main.getDeclaredField("WALLPAPERS");
        names.setAccessible(true);colors.setAccessible(true);
        String[] ns=(String[])names.get(null);int[][] cs=(int[][])colors.get(null);
        int n=Arrays.asList(ns).indexOf(name);
        if(n>=0&&n<cs.length&&cs[n]!=null&&cs[n].length>=5)return cs[n].clone();
      }catch(Exception ignored){}
      return DEFAULT_PALETTE;
    }
    private static int timePhoto(){
      int h=Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
      return h>=5&&h<9?3:h>=9&&h<17?2:h>=17&&h<20?4:5;
    }
    private Picture local(int index){String asset="wallpapers/"+LiveWallpaper.STILL_FILES[index];return new Picture(asset,asset,null,LOCAL_CREDITS[index]);}
    private Picture file(File f,String attribution){return new Picture(f.getAbsolutePath()+":"+f.lastModified(),null,f,attribution);}

    private Picture resolve(String mode){
      if("Aerial Collection".equals(mode)){
        int index=(aerialStart+(int)((SystemClock.elapsedRealtime()-start)/180000L))%3;return local(index);
      }
      if("Time of Day".equals(mode))return local(timePhoto());
      if(MacDynamicWallpapers.NAME.equals(mode)){
        int group=MacDynamicWallpapers.group(app),desired=MacDynamicWallpapers.phase(group);
        if(desired<0)return null;
        int variant=desired;
        if(!MacDynamicWallpapers.ready(app,desired)){
          if(macRequested!=desired){
            macRequested=desired;
            MacDynamicWallpapers.ensure(app,desired,ok->{
              if(macRequested==desired)macRequested=-1;
              if(ok&&running&&MacDynamicWallpapers.active(app,group))resolveWallpaper();
            });
          }
          int current=homeStateInt(MacDynamicWallpapers.MODE,"shownPhase");
          if(current>=0&&MacDynamicWallpapers.ready(app,current)){
            boolean valid=false;
            if(MacWallpaperSchedule.valid(group))for(int n:MacWallpaperSchedule.VARIANTS[group])if(n==current)valid=true;
            if(valid)variant=current;else variant=MacDynamicWallpapers.fallback(app,group);
          }else variant=MacDynamicWallpapers.fallback(app,group);
          // Keep the last good image while the next scheduled variant downloads.
          if(photo!=null&&selectedMode.equals(mode))return null;
        }
        if(variant<0)return null;
        return file(MacDynamicWallpapers.file(app,variant),MacDynamicWallpapers.credit(variant));
      }
      if(OnlineWallpaperGallery.NAME.equals(mode)){
        File f=new File(app.getFilesDir(),"online-wallpaper.jpg");
        return f.isFile()?file(f,prefs.getString("onlineWallpaperCredit","")):null;
      }
      if("Custom".equals(mode)){
        File dir=app.getExternalFilesDir(null);
        if(dir!=null){File f=new File(dir,"wallpaper.jpg");if(f.isFile())return file(f,"");}
        return null;
      }
      for(int i=0;i<LOCAL_NAMES.length;i++)if(LOCAL_NAMES[i].equals(mode))return local(i);
      return null;
    }

    private void resolveWallpaper(){
      String mode=prefs.getString("wallpaper","Dusk");
      if(!mode.equals(selectedMode)){
        selectedMode=mode;procedural="Procedural".equals(mode);palette=paletteFor(mode);
        loadVersion++;photo=null;glass=null;requestedKey="";loadedKey="";credit="";macRequested=-1;
        if("Aerial Collection".equals(mode)){start=SystemClock.elapsedRealtime();aerialStart=Math.max(0,homeStateInt(15,"photo"))%3;}
        invalidate();
      }
      Picture source=resolve(mode);
      if(source==null||source.key.equals(loadedKey)||source.key.equals(requestedKey))return;
      requestedKey=source.key;final int ticket=++loadVersion;
      final int maxDisplay=Math.max(app.getResources().getDisplayMetrics().widthPixels,app.getResources().getDisplayMetrics().heightPixels);
      ActivityManager am=(ActivityManager)app.getSystemService(Context.ACTIVITY_SERVICE);
      final int cap=maxDisplay>=3200&&am!=null&&!am.isLowRamDevice()&&am.getMemoryClass()>=192?4096:2560;
      DECODER.execute(()->{
        Bitmap image=null,refraction=null;
        try{
          BitmapFactory.Options options=new BitmapFactory.Options();options.inJustDecodeBounds=true;
          decode(source,options);
          int sample=1;while(Math.max(options.outWidth,options.outHeight)/sample>cap)sample*=2;
          options.inSampleSize=sample;options.inJustDecodeBounds=false;options.inScaled=false;options.inPreferredConfig=Bitmap.Config.RGB_565;
          image=decode(source,options);
          if(image!=null)refraction=Bitmap.createScaledBitmap(image,120,68,true);
        }catch(Exception|OutOfMemoryError ignored){}
        final Bitmap next=image,fx=refraction;
        handler.post(()->{
          if(!running||ticket!=loadVersion){if(next!=null&&!next.isRecycled())next.recycle();if(fx!=null&&fx!=next&&!fx.isRecycled())fx.recycle();return;}
          requestedKey="";
          if(next!=null){photo=next;glass=fx;loadedKey=source.key;credit=source.credit;invalidate();}
        });
      });
    }
    private Bitmap decode(Picture source,BitmapFactory.Options options)throws Exception{
      if(source.file!=null)return BitmapFactory.decodeFile(source.file.getAbsolutePath(),options);
      try(InputStream in=app.getAssets().open(source.asset)){return BitmapFactory.decodeStream(in,null,options);}
    }

    private void selectMedia(){
      if(!running||mediaManager==null)return;
      try{
        if(!listening){mediaManager.addOnActiveSessionsChangedListener(sessions,mediaListener,handler);listening=true;}
        chooseMedia(mediaManager.getActiveSessions(mediaListener));
      }catch(SecurityException e){setMedia(null);clearMedia();}
      catch(RuntimeException ignored){}
    }
    private void chooseMedia(List<MediaController> items){
      if(!running)return;
      MediaController best=null;int rank=0;
      if(items!=null)for(MediaController controller:items){
        PlaybackState s=controller.getPlaybackState();MediaMetadata m=controller.getMetadata();
        if(s==null||m==null)continue;
        int state=s.getState(),score=state==PlaybackState.STATE_PLAYING?3:state==PlaybackState.STATE_BUFFERING?2:state==PlaybackState.STATE_PAUSED?1:0;
        if(score>rank){rank=score;best=controller;}
      }
      setMedia(best);refreshMedia();
    }
    private void setMedia(MediaController next){
      if(media!=null&&next!=null&&media.getSessionToken().equals(next.getSessionToken()))return;
      if(media!=null)try{media.unregisterCallback(mediaCallbacks);}catch(Exception ignored){}
      media=next;mediaIdentity="";mediaArt=null;
      if(media!=null&&running)try{media.registerCallback(mediaCallbacks,handler);}catch(Exception ignored){}
    }
    private void clearMedia(){mediaTitle="";mediaArtist="";mediaState="";mediaIdentity="";mediaArt=null;album.setArtwork(null);album.setSpinning(false);album.setVisibility(View.GONE);requestLayout();invalidate();}
    private static String str(CharSequence c){return c==null?"":c.toString();}
    private void refreshMedia(){
      if(!running||media==null){clearMedia();return;}
      MediaMetadata m=media.getMetadata();PlaybackState p=media.getPlaybackState();
      if(m==null||p==null){clearMedia();return;}
      int state=p.getState();
      if(state!=PlaybackState.STATE_PLAYING&&state!=PlaybackState.STATE_PAUSED&&state!=PlaybackState.STATE_BUFFERING){clearMedia();return;}
      String title=str(m.getText(MediaMetadata.METADATA_KEY_DISPLAY_TITLE));
      if(title.isEmpty())title=str(m.getText(MediaMetadata.METADATA_KEY_TITLE));
      if(title.isEmpty())title="Media";
      String artist=str(m.getText(MediaMetadata.METADATA_KEY_DISPLAY_SUBTITLE));
      if(artist.isEmpty())artist=str(m.getText(MediaMetadata.METADATA_KEY_ARTIST));
      if(artist.isEmpty())artist=str(m.getText(MediaMetadata.METADATA_KEY_ALBUM));
      if(artist.isEmpty())try{artist=app.getPackageManager().getApplicationLabel(app.getPackageManager().getApplicationInfo(media.getPackageName(),0)).toString();}catch(Exception ignored){}
      String identity=media.getPackageName()+":"+str(m.getText(MediaMetadata.METADATA_KEY_MEDIA_ID))+":"+title+":"+artist;
      if(!identity.equals(mediaIdentity)||mediaArt==null){
        mediaIdentity=identity;Bitmap raw=m.getBitmap(MediaMetadata.METADATA_KEY_DISPLAY_ICON);
        if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART);
        if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ART);
        mediaArt=null;if(raw!=null&&!raw.isRecycled())try{
          float scale=Math.min(1f,200f/Math.max(raw.getWidth(),raw.getHeight()));
          mediaArt=Bitmap.createScaledBitmap(raw,Math.max(1,Math.round(raw.getWidth()*scale)),Math.max(1,Math.round(raw.getHeight()*scale)),true);
        }catch(Exception|OutOfMemoryError ignored){}
      }
      mediaTitle=title;mediaArtist=artist;mediaState=state==PlaybackState.STATE_PAUSED?"PAUSED":state==PlaybackState.STATE_BUFFERING?"BUFFERING":"NOW PLAYING";album.setArtwork(mediaArt);album.setVisibility(View.VISIBLE);album.setSpinning(state==PlaybackState.STATE_PLAYING&&running);requestLayout();invalidate();
    }

    private void refreshClock(){
      long minute=System.currentTimeMillis()/60000L;if(minute==currentMinute && !clockText.isEmpty())return;
      currentMinute=minute;Date now=new Date();
      String format=prefs.getString("clock","24");
      clockText=new SimpleDateFormat("12".equals(format)?"h:mm":"HH:mm",Locale.getDefault()).format(now);
      dateText=new SimpleDateFormat("EEE MMM d",Locale.getDefault()).format(now);minuteOfHour=Calendar.getInstance().get(Calendar.MINUTE);requestLayout();
    }
    void cover(Bitmap b,int width,int height,RectF dest){float s=Math.max(width/(float)b.getWidth(),height/(float)b.getHeight());float w=b.getWidth()*s,h=b.getHeight()*s;dest.set((width-w)/2,(height-h)/2,(width+w)/2,(height+h)/2);}
    private void glow(Canvas c,int w,int h,float x,float y,float radius,int color){
      p.setShader(new RadialGradient(x,y,Math.max(1,radius),color,color&0xffffff,Shader.TileMode.CLAMP));c.drawRect(0,0,w,h,p);p.setShader(null);
    }
    private void drawGradient(Canvas c,int w,int h){
      p.setShader(null);p.setColor(Color.WHITE);p.setAlpha(255);
      if(procedural){
        float t=(SystemClock.elapsedRealtime()-start)/1000f*(float)(Math.PI*2/90.0);
        p.setShader(new LinearGradient(0,0,w,h,0xff121831,0xff1b314c,Shader.TileMode.CLAMP));c.drawRect(0,0,w,h,p);p.setShader(null);
        float radius=(float)Math.hypot(w,h)*.73f;
        glow(c,w,h,w*(.50f+.29f*(float)Math.sin(t)),h*(.23f+.23f*(float)Math.cos(t*.83f)),radius,0xaa31808d);
        glow(c,w,h,w*(.46f+.40f*(float)Math.cos(t*.72f)),h*(.66f+.22f*(float)Math.sin(t*.63f)),radius*.8f,0x7a805f9c);
      }else{
        p.setShader(new LinearGradient(0,0,0,h,new int[]{palette[0],palette[1],palette[2]},null,Shader.TileMode.CLAMP));c.drawRect(0,0,w,h,p);p.setShader(null);
        glow(c,w,h,w*.08f,h*-.12f,w*1250f/1920f,palette[3]);
        glow(c,w,h,w,h*1.1f,w*1000f/1920f,palette[4]);
      }
    }
    private String truncate(String text,float width,float size){
      textPaint.setTextSize(size);textPaint.setTypeface(p.getTypeface());
      return TextUtils.ellipsize(text,textPaint,Math.max(1,width),TextUtils.TruncateAt.END).toString();
    }
    @Override protected void onMeasure(int widthSpec,int heightSpec){
      super.onMeasure(widthSpec,heightSpec);
      albumSide=Math.max(1,Math.round(getMeasuredHeight()*.119f));
      int exact=View.MeasureSpec.makeMeasureSpec(albumSide,View.MeasureSpec.EXACTLY);
      album.measure(exact,exact);
    }
    @Override protected void onLayout(boolean changed,int l,int t,int r,int b){
      super.onLayout(changed,l,t,r,b);
      int w=r-l,h=b-t;
      if(mediaTitle.isEmpty()||h<=0||w<=0)return;
      float labelGap=h*.018f,side=albumSide;
      textPaint.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));textPaint.setTextSize(h*.031f);
      float desired=textPaint.measureText(mediaTitle);
      textPaint.setTypeface(Typeface.create("sans-serif",Typeface.NORMAL));textPaint.setTextSize(h*.022f);
      desired=Math.max(desired,textPaint.measureText(mediaArtist));
      textPaint.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));textPaint.setTextSize(h*.016f);
      desired=Math.max(desired,textPaint.measureText(mediaState));
      mediaTextWidth=Math.min(Math.max(h*.15f,desired),Math.max(h*.15f,Math.min(w*.68f,h*1.05f)-side-labelGap));
      float group=side+labelGap+mediaTextWidth,dx=(minuteOfHour%5-2)*w*.003f,dy=(minuteOfHour%7-3)*h*.003f;
      mediaX=(w-group)/2+dx;mediaY=h*.77f+dy;mediaTextX=mediaX+side+labelGap;
      album.layout(Math.round(mediaX),Math.round(mediaY),Math.round(mediaX)+albumSide,Math.round(mediaY)+albumSide);
    }
    private void drawMedia(Canvas c,int w,int h,float dx,float dy){
      if(mediaTitle.isEmpty())return;
      p.reset();p.setAntiAlias(true);p.setTextAlign(Paint.Align.LEFT);
      p.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));p.setTextSize(h*.016f);p.setColor(0xffe5eef6);
      p.setShadowLayer(h*.005f,0,h*.001f,0xb0213041);c.drawText(mediaState,mediaTextX,mediaY+h*.027f,p);
      p.setTextSize(h*.031f);p.setColor(0xfff9fcff);c.drawText(truncate(mediaTitle,mediaTextWidth,h*.031f),mediaTextX,mediaY+h*.069f,p);
      p.setTypeface(Typeface.create("sans-serif",Typeface.NORMAL));p.setTextSize(h*.022f);p.setColor(0xffe1e8ef);c.drawText(truncate(mediaArtist,mediaTextWidth,h*.022f),mediaTextX,mediaY+h*.106f,p);p.clearShadowLayer();
      // Album art lives in a separate child RenderNode. Spinning it does not redraw the full-screen wallpaper/clock.
    }
    @Override protected void onDraw(Canvas c){
      super.onDraw(c);int w=getWidth(),h=getHeight();if(w<=0||h<=0)return;
      p.reset();p.setAntiAlias(true);p.setFilterBitmap(true);
      if(photo!=null&&!photo.isRecycled()){cover(photo,w,h,photoRect);c.drawBitmap(photo,null,photoRect,p);}else drawGradient(c,w,h);
      // No full-screen contrast or tint layer: match the chosen Home wallpaper's actual image.
      refreshClock();
      int minute=minuteOfHour;float dx=(minute%5-2)*w*.003f,dy=(minute%7-3)*h*.003f;
      p.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));p.setTextAlign(Paint.Align.CENTER);p.setTextSize(h*.073f);p.setColor(0xfff8fcff);p.setShadowLayer(h*.009f,0,h*.002f,0xaa14263a);c.drawText(dateText,w*.5f+dx,h*.31f+dy,p);p.clearShadowLayer();
      clockLine.update(clockText,h*.39f,GlassClock.getStyle(getContext()));RectF bounds=clockLine.bounds;
      float scale=Math.min(1,(w*.74f)/Math.max(1,bounds.width()));float x=w*.5f+dx-(bounds.left+bounds.width()/2)*scale,y=h*.49f+dy-(bounds.top+bounds.height()/2)*scale;
      c.save();c.translate(x,y);c.scale(scale,scale);RectF sample=null;
      if(glass!=null&&!glass.isRecycled()){cover(glass,w,h,photoRect);sample=new RectF((photoRect.left-x)/scale,(photoRect.top-y)/scale,(photoRect.right-x)/scale,(photoRect.bottom-y)/scale);sample.offset(-h*.014f,h*.01f);}
      clockLine.draw(c,h*.0017f,glass,sample);c.restore();
      drawMedia(c,w,h,dx,dy);
      if(credit!=null&&!credit.isEmpty()){
        p.reset();p.setAntiAlias(true);p.setTypeface(Typeface.create("sans-serif",Typeface.NORMAL));p.setColor(0xbbffffff);p.setTextSize(h*.014f);p.setTextAlign(Paint.Align.RIGHT);p.setShadowLayer(h*.002f,0,h*.001f,0xcc172638);c.drawText(truncate(credit,w*.82f,h*.014f),w-h*.02f,h-h*.024f,p);p.clearShadowLayer();
      }
      if(running&&isShown()){if(clockLine.animating())postInvalidateOnAnimation();else if(procedural)postInvalidateDelayed(125);}
    }
  }
}
