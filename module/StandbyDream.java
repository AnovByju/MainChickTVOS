package com.ansub.tvhome;

import android.app.Activity;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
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
import android.view.KeyEvent;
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
import java.util.function.Consumer;

/** Android ambient screensaver with explicitly revealed media controls. */
public final class StandbyDream extends DreamService {
  private Scene scene;
  @Override public void onAttachedToWindow(){super.onAttachedToWindow();setInteractive(false);setFullscreen(true);setScreenBright(false);scene=new Scene(this);scene.setExitAction(this::wakeUp);scene.setMediaAvailabilityListener(this::setInteractive);scene.prepareEntrance();setContentView(scene);}
  @Override public boolean dispatchKeyEvent(KeyEvent event){if(isInteractive()&&scene!=null&&scene.handleKey(event))return true;return super.dispatchKeyEvent(event);}
  @Override public void onDreamingStarted(){super.onDreamingStarted();if(scene!=null){scene.start();scene.enter();}}
  @Override public void onDreamingStopped(){if(scene!=null){scene.exit(null);scene.stop(true);}super.onDreamingStopped();}
  @Override public void onDetachedFromWindow(){if(scene!=null){scene.animate().cancel();scene.stop();scene.release();scene=null;}super.onDetachedFromWindow();}
  public static void preview(Activity host){
    Dialog d=new Dialog(host,android.R.style.Theme_Material_NoActionBar_Fullscreen);
    Scene s=new Scene(host);s.bindHomeForeground(host);s.setExitAction(d::dismiss);s.prepareEntrance();d.setContentView(s);d.setOnKeyListener((dialog,key,e)->s.handleKey(e));d.setOnDismissListener(x->{s.cancelPreviewMotion();s.restoreHomeForeground();s.animate().cancel();s.stop();s.release();});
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
    private final RectF artRect=new RectF();
    private final Path noteBeam=new Path(),artClip=new Path();
    private final ArtworkFade artwork=new ArtworkFade(200);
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
    void setArtwork(String key,Bitmap b){if(artwork.update(key,b))invalidate();}
    void clearArtwork(){artwork.clear();invalidate();}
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
    private void note(Canvas canvas,float size,int alpha){
      if(alpha<=0)return;
      paint.setColor(0x66596c80);paint.setAlpha(Math.round(alpha*0x66/255f));canvas.drawCircle(getWidth()/2f,getHeight()/2f,size/2f,paint);
      canvas.save();canvas.translate(getWidth()/2f,getHeight()/2f);canvas.scale(size/72f,size/72f);
      paint.setColor(0xfff6f6f6);paint.setAlpha(alpha);canvas.drawOval(-13,8,-1,18,paint);canvas.drawOval(5,3,17,13,paint);canvas.drawRoundRect(-4,-15,0,13,2,2,paint);canvas.drawRoundRect(13,-20,17,8,2,2,paint);canvas.drawPath(noteBeam,paint);canvas.restore();
    }
    @Override protected void onDraw(Canvas canvas){
      super.onDraw(canvas);float size=Math.min(getWidth(),getHeight()),left=(getWidth()-size)/2f,top=(getHeight()-size)/2f;
      artRect.set(left,top,left+size,top+size);artClip.reset();artClip.addCircle(artRect.centerX(),artRect.centerY(),size/2f,Path.Direction.CW);
      float f=artwork.fraction();canvas.save();canvas.clipPath(artClip);paint.setStyle(Paint.Style.FILL);paint.setColor(Color.WHITE);
      artwork.draw(canvas,paint,artRect,f,alpha->note(canvas,size,alpha));canvas.restore();
      if(f<1f&&isShown()&&getWindowVisibility()==View.VISIBLE)postInvalidateOnAnimation();
      // The rotation remains a property transform, separate from the fading artwork.
    }
  }

  /** Thin V4 optical rim; separate stationary render node, so light direction never spins with the art. */
  private static final class AlbumRim extends View {
    private final Paint rim=new Paint(Paint.ANTI_ALIAS_FLAG);
    private LinearGradient vertical,horizontal;
    private float unit;
    AlbumRim(Context c){super(c);setFocusable(false);setClickable(false);setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);}
    @Override protected void onSizeChanged(int w,int h,int oldw,int oldh){
      super.onSizeChanged(w,h,oldw,oldh);
      if(w<=0||h<=0)return;
      unit=Math.max(.5f,Math.min(w,h)/128f);
      vertical=new LinearGradient(0,0,0,h,new int[]{0x84ffffff,0x23ffffff,0x1affffff,0x7dffffff},new float[]{0,.27f,.72f,1},Shader.TileMode.CLAMP);
      horizontal=new LinearGradient(0,0,w,0,new int[]{0x73000000,0,0,0x64000000},new float[]{0,.065f,.935f,1},Shader.TileMode.CLAMP);
    }
    @Override protected void onDraw(Canvas c){
      super.onDraw(c);if(vertical==null||horizontal==null)return;
      float cx=getWidth()/2f,cy=getHeight()/2f,r=Math.min(cx,cy)-Math.max(1f,unit*.9f);
      rim.setStyle(Paint.Style.STROKE);rim.setColor(Color.WHITE);rim.setStrokeWidth(Math.max(1f,1.8f*unit));rim.setShader(vertical);c.drawCircle(cx,cy,r,rim);
      rim.setStrokeWidth(Math.max(1f,1.2f*unit));rim.setShader(horizontal);c.drawCircle(cx,cy,r,rim);rim.setShader(null);
    }
  }

  private static final class MediaAction extends View {
    final int kind;
    private final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path glyph=new Path();
    private boolean playing;
    MediaAction(Context c,int kind){
      super(c);this.kind=kind;setId(View.generateViewId());setClickable(true);setFocusable(true);setFocusableInTouchMode(true);
      setContentDescription(kind==0?"Previous":kind==1?"Play":kind==2?"Next":"Open App");
      setOnFocusChangeListener((v,f)->invalidate());
    }
    void setPlaying(boolean value){if(playing==value)return;playing=value;setContentDescription(value?"Pause":"Play");invalidate();}
    private void triangle(Canvas c,float x,float y,float width,float height,boolean left){
      glyph.reset();if(left){glyph.moveTo(x+width,y);glyph.lineTo(x,y+height/2);glyph.lineTo(x+width,y+height);}else{glyph.moveTo(x,y);glyph.lineTo(x+width,y+height/2);glyph.lineTo(x,y+height);}glyph.close();c.drawPath(glyph,paint);
    }
    @Override protected void onDraw(Canvas c){
      super.onDraw(c);float w=getWidth(),h=getHeight();if(w<=0||h<=0)return;float unit=h/64f,r=h*.5f;
      paint.reset();paint.setAntiAlias(true);paint.setStyle(Paint.Style.FILL);paint.setColor(isFocused()?0x78ffffff:0x37435466);
      c.drawRoundRect(1,1,w-1,h-1,r,r,paint);
      paint.setStyle(Paint.Style.STROKE);paint.setStrokeWidth(Math.max(1f,(isFocused()?2f:1.2f)*unit));paint.setColor(isFocused()?0xf7ffffff:0xa4ecf7ff);c.drawRoundRect(1.5f,1.5f,w-1.5f,h-1.5f,r,r,paint);
      paint.setStyle(Paint.Style.FILL);paint.setColor(0xffffffff);
      if(kind==3){paint.setTextSize(h*.31f);paint.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));paint.setTextAlign(Paint.Align.CENTER);c.drawText("Open App",w*.5f,h*.61f,paint);return;}
      float cx=w/2f,cy=h/2f,s=h*.34f;
      if(kind==1){if(playing){float q=s*.25f;c.drawRoundRect(cx-s*.43f,cy-s*.53f,cx-s*.43f+q,cy+s*.53f,2*unit,2*unit,paint);c.drawRoundRect(cx+s*.43f-q,cy-s*.53f,cx+s*.43f,cy+s*.53f,2*unit,2*unit,paint);}else triangle(c,cx-s*.40f,cy-s*.56f,s,1.12f*s,false);}
      else if(kind==0){c.drawRoundRect(cx-s*.55f,cy-s*.53f,cx-s*.40f,cy+s*.53f,unit,unit,paint);triangle(c,cx-s*.35f,cy-s*.53f,s*.90f,s*1.06f,true);}
      else{triangle(c,cx-s*.55f,cy-s*.53f,s*.9f,s*1.06f,false);c.drawRoundRect(cx+s*.40f,cy-s*.53f,cx+s*.55f,cy+s*.53f,unit,unit,paint);}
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
    private final AlbumRim albumRim;
    private final View mediaHit;
    private final MediaAction[] actions=new MediaAction[4];
    private Runnable exitAction;
    private Consumer<Boolean> availability;
    private boolean controlsVisible; private final Runnable hideMediaControls=()->setControlsVisible(false);
    private float mediaX,mediaY,mediaTextX,mediaTextWidth;
    private int minuteOfHour,albumSide;
    private Bitmap photo,glass;
    private String selectedMode="",requestedKey="",loadedKey="",credit="";
    private int[] palette=DEFAULT_PALETTE;
    private boolean running,procedural,closing,backgroundBlack,fadingBlack;
    private View homeForeground;
    private float homeAlpha=1f,previewProgress=0f;
    private ValueAnimator previewMotion;
    private static final long BLACK_AFTER_MS=360000L,BLACK_FADE_MS=600L;
    private long standbyStarted,blackFadeStarted,blackAfterMs=BLACK_AFTER_MS;
    private final Runnable blacken=()->beginBlack();
    private long start;
    private int aerialStart,macRequested=-1,loadVersion;
    private long currentMinute=-1;
    private String clockText="",dateText="",clockFormat="";

    private final MediaSessionManager mediaManager;
    private final ComponentName mediaListener;
    private MediaController media;
    private boolean listening;
    private String mediaTitle="",mediaArtist="",mediaState="";
    private final MediaSessionManager.OnActiveSessionsChangedListener sessions=items->chooseMedia(items);
    private final MediaController.Callback mediaCallbacks=new MediaController.Callback(){
      @Override public void onMetadataChanged(MediaMetadata m){refreshMedia();}
      @Override public void onPlaybackStateChanged(PlaybackState s){refreshMedia();}
      @Override public void onSessionDestroyed(){selectMedia();}
    };
    private final Runnable tick=new Runnable(){public void run(){
      if(!running)return;if(!backgroundBlack&&!fadingBlack&&SystemClock.elapsedRealtime()-standbyStarted>=blackAfterMs)beginBlack();if(!backgroundBlack&&!fadingBlack)resolveWallpaper();refreshClock();
      if(!listening)selectMedia();invalidate();
      handler.postDelayed(this,Math.min(30000L,Math.max(500L,60000L-System.currentTimeMillis()%60000L)));
    }};

    Scene(Context c){
      super(c);app=c.getApplicationContext();prefs=app.getSharedPreferences("config",0);
      mediaManager=(MediaSessionManager)app.getSystemService(Context.MEDIA_SESSION_SERVICE);
      mediaListener=new ComponentName(app,MediaAccessService.class);
      setContentDescription("Ambient clock, wallpaper and current media");setBackgroundColor(0xff172638);setWillNotDraw(false);setClipChildren(false);setClipToPadding(false);
      album=new AlbumIcon(c);album.setVisibility(View.GONE);addView(album,new FrameLayout.LayoutParams(1,1));
      albumRim=new AlbumRim(c);albumRim.setVisibility(View.GONE);addView(albumRim,new FrameLayout.LayoutParams(1,1));
      mediaHit=new View(c);mediaHit.setId(View.generateViewId());mediaHit.setClickable(true);mediaHit.setFocusableInTouchMode(true);mediaHit.setFocusable(true);mediaHit.setVisibility(View.GONE);
      mediaHit.setContentDescription("Current media; press OK to show controls");mediaHit.setOnClickListener(v->setControlsVisible(!controlsVisible));
      mediaHit.setOnFocusChangeListener((v,f)->albumRim.setAlpha(f?1f:.83f));addView(mediaHit,new FrameLayout.LayoutParams(1,1));
      for(int i=0;i<actions.length;i++){final int kind=i;MediaAction button=new MediaAction(c,i);button.setVisibility(View.GONE);button.setFocusable(false);button.setOnClickListener(v->mediaCommand(kind));actions[i]=button;addView(button,new FrameLayout.LayoutParams(1,1));}
      for(int i=0;i<actions.length;i++){actions[i].setNextFocusUpId(mediaHit.getId());actions[i].setNextFocusLeftId(actions[Math.max(0,i-1)].getId());actions[i].setNextFocusRightId(actions[Math.min(actions.length-1,i+1)].getId());actions[i].setNextFocusDownId(actions[i].getId());}
      setFocusable(false);setOnClickListener(v->{if(controlsVisible)setControlsVisible(false);else requestExit();});
    }
    void setExitAction(Runnable action){exitAction=action;}
    void setMediaAvailabilityListener(Consumer<Boolean> listener){availability=listener;}
    private void requestExit(){
      if(exitAction==null)return;
      if(getContext() instanceof Activity)exit(exitAction);else exitAction.run();
    }
    private boolean systemKey(int key){
      return key==KeyEvent.KEYCODE_HOME||key==KeyEvent.KEYCODE_POWER||key==KeyEvent.KEYCODE_SLEEP||key==KeyEvent.KEYCODE_WAKEUP||
        key==KeyEvent.KEYCODE_VOLUME_UP||key==KeyEvent.KEYCODE_VOLUME_DOWN||key==KeyEvent.KEYCODE_VOLUME_MUTE||key==KeyEvent.KEYCODE_MUTE;
    }
    private boolean mediaNavigation(int key){
      return key==KeyEvent.KEYCODE_DPAD_UP||key==KeyEvent.KEYCODE_DPAD_DOWN||key==KeyEvent.KEYCODE_DPAD_LEFT||key==KeyEvent.KEYCODE_DPAD_RIGHT||
        key==KeyEvent.KEYCODE_DPAD_CENTER||key==KeyEvent.KEYCODE_ENTER||key==KeyEvent.KEYCODE_NUMPAD_ENTER||key==KeyEvent.KEYCODE_BUTTON_A;
    }
    boolean handleKey(KeyEvent e){
      int key=e.getKeyCode();
      if(systemKey(key))return false;
      if(closing)return true;
      if(homeForeground!=null&&previewProgress<1f&&key!=KeyEvent.KEYCODE_BACK&&key!=KeyEvent.KEYCODE_ESCAPE)return true;
      if(key==KeyEvent.KEYCODE_BACK||key==KeyEvent.KEYCODE_ESCAPE){if(e.getAction()==KeyEvent.ACTION_UP)requestExit();return true;}
      if(mediaHit.getVisibility()==View.VISIBLE&&mediaNavigation(key)){if(controlsVisible&&e.getAction()==KeyEvent.ACTION_DOWN)armMediaHide();
        if(e.getAction()==KeyEvent.ACTION_DOWN&&findFocus()==null)mediaHit.requestFocus();
        return false; // Let standard Android focus/OK dispatch operate.
      }
      if(e.getAction()==KeyEvent.ACTION_UP)requestExit();
      return true;
    }
    private void mediaAvailable(boolean available){
      if(availability!=null)availability.accept(available);
      if(!available){setControlsVisible(false);mediaHit.setVisibility(View.GONE);return;}
      boolean first=mediaHit.getVisibility()!=View.VISIBLE;
      mediaHit.setVisibility(View.VISIBLE);
      mediaHit.setContentDescription("Current media: "+mediaTitle+". Press OK to "+(controlsVisible?"hide":"show")+" controls");
      if(first&&!controlsVisible)mediaHit.requestFocus();
    }
    private void armMediaHide(){handler.removeCallbacks(hideMediaControls);if(controlsVisible)handler.postDelayed(hideMediaControls,5000L);}
    private void setControlsVisible(boolean show){
      show=show&&running&&media!=null&&!mediaTitle.isEmpty();handler.removeCallbacks(hideMediaControls);
      if(controlsVisible==show){if(show)armMediaHide();return;}controlsVisible=show;if(show)armMediaHide();
      for(MediaAction button:actions){button.setVisibility(show?View.VISIBLE:View.GONE);button.setFocusable(show);button.setFocusableInTouchMode(show);}
      mediaHit.setNextFocusDownId(show?actions[1].getId():mediaHit.getId());
      mediaHit.setContentDescription("Current media: "+mediaTitle+". Press OK to "+(show?"hide":"show")+" controls");
      if(show){actions[1].requestFocus();}else if(mediaHit.getVisibility()==View.VISIBLE)mediaHit.requestFocus();
      requestLayout();
    }
    private void mediaCommand(int kind){
      if(!controlsVisible||media==null)return;armMediaHide();
      MediaController current=media;
      if(kind==3){
        Runnable launch=()->{
          try{PendingIntent intent=current.getSessionActivity();if(intent!=null){intent.send();return;}}
          catch(PendingIntent.CanceledException|RuntimeException ignored){}
          try{Intent intent=app.getPackageManager().getLeanbackLaunchIntentForPackage(current.getPackageName());if(intent==null)intent=app.getPackageManager().getLaunchIntentForPackage(current.getPackageName());if(intent!=null){intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);getContext().startActivity(intent);return;}}
          catch(RuntimeException ignored){}
          android.util.Log.w("StandbyDream","Media app launch unavailable");
        };
        if(getContext() instanceof Activity)exit(()->{if(exitAction!=null)exitAction.run();launch.run();});
        else{if(exitAction!=null)exitAction.run();launch.run();}
        return;
      }
      try{
        MediaController.TransportControls transport=current.getTransportControls();PlaybackState state=current.getPlaybackState();
        if(kind==0)transport.skipToPrevious();else if(kind==2)transport.skipToNext();
        else if(state!=null&&state.getState()==PlaybackState.STATE_PLAYING)transport.pause();else transport.play();
      }catch(RuntimeException ignored){}
    }
    void start(){
      if(running)return;running=true;standbyStarted=SystemClock.elapsedRealtime();start=standbyStarted;backgroundBlack=false;fadingBlack=false;blackFadeStarted=0;handler.removeCallbacks(blacken);blackAfterMs=android.provider.Settings.System.getInt(app.getContentResolver(),android.provider.Settings.System.SCREEN_OFF_TIMEOUT,360000)==60000 && android.provider.Settings.Secure.getInt(app.getContentResolver(),"sleep_timeout",900000)==180000 ? 60000L : BLACK_AFTER_MS;handler.postDelayed(blacken,blackAfterMs);aerialStart=Math.max(0,homeStateInt(15,"photo"))%3;
      currentMinute=-1;resolveWallpaper();refreshClock();selectMedia();handler.removeCallbacks(tick);handler.postDelayed(tick,1000);
    }
    private void beginBlack(){
      if(!running||backgroundBlack||fadingBlack)return;
      // Cancel/ignore pending wallpaper work. Only the foreground clock and media survive.
      loadVersion++;requestedKey="";macRequested=-1;credit="";
      handler.removeCallbacks(blacken);
      if(!motionEnabled()){finishBlack();invalidate();return;}
      fadingBlack=true;blackFadeStarted=SystemClock.elapsedRealtime();invalidate();
    }
    private void finishBlack(){
      fadingBlack=false;backgroundBlack=true;
      // RenderThread may still reference the previous frame; let GC reclaim these safely.
      photo=null;glass=null;loadedKey="";requestedKey="";credit="";
    }
    // Home's root holds the widgets/icons; its window wallpaper and live layer are siblings.
    // Only our launcher Activity is touched; the OS-owned DreamService never captures or fades other apps.
    void bindHomeForeground(Activity host){
      try{Object root=HomeGlass.field(host,"root");if(root instanceof View){homeForeground=(View)root;homeAlpha=homeForeground.getAlpha();}}
      catch(Exception ignored){}
    }
    void restoreHomeForeground(){if(homeForeground!=null){homeForeground.setAlpha(homeAlpha);homeForeground=null;}}
    void cancelPreviewMotion(){if(previewMotion!=null){previewMotion.removeAllListeners();previewMotion.removeAllUpdateListeners();previewMotion.cancel();previewMotion=null;}}
    private float smooth(float x){x=Math.max(0f,Math.min(1f,x));return x*x*(3f-2f*x);}
    private void applyPreview(float progress){
      previewProgress=Math.max(0f,Math.min(1f,progress));
      // 0–300 ms: fade Home content only, maintaining the separate wallpaper.
      // 300–600 ms: fade Standby scene over the still-visible Home wallpaper.
      // A single reversible timeline gives the exact opposite sequence on return.
      homeForeground.setAlpha(homeAlpha*(1f-smooth(previewProgress*2f)));
      setAlpha(smooth(previewProgress*2f-1f));
    }
    private void animatePreview(float target,Runnable after){
      cancelPreviewMotion();
      if(!motionEnabled()){applyPreview(target);if(after!=null)after.run();return;}
      previewMotion=ValueAnimator.ofFloat(previewProgress,target);
      previewMotion.setDuration(Math.max(1L,Math.round(600f*Math.abs(target-previewProgress))));
      previewMotion.setInterpolator(new android.view.animation.LinearInterpolator());
      previewMotion.addUpdateListener(a->applyPreview((Float)a.getAnimatedValue()));
      previewMotion.addListener(new android.animation.AnimatorListenerAdapter(){
        @Override public void onAnimationEnd(android.animation.Animator animator){previewMotion=null;if(after!=null)after.run();}
      });
      previewMotion.start();
    }
    void prepareEntrance(){
      closing=false;
      if(homeForeground!=null){setScaleX(1f);setScaleY(1f);applyPreview(0f);}
      else {setAlpha(.18f);setScaleX(.985f);setScaleY(.985f);}
    }
    private boolean motionEnabled(){return Build.VERSION.SDK_INT<26||ValueAnimator.areAnimatorsEnabled();}
    void enter(){
      closing=false;animate().cancel();
      if(homeForeground!=null){animatePreview(1f,null);return;}
      if(!motionEnabled()){setAlpha(1f);setScaleX(1f);setScaleY(1f);return;}
      animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(600L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
    }
    void exit(Runnable after){
      if(closing)return;closing=true;animate().cancel();
      if(homeForeground!=null){animatePreview(0f,after);return;}
      if(!motionEnabled()||!isAttachedToWindow()){setAlpha(0f);if(after!=null)after.run();return;}
      animate().alpha(0f).scaleX(.985f).scaleY(.985f).setDuration(600L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(after).start();
    }
    void stop(){stop(false);}
    void stop(boolean preserveVisual){
      if(!running)return;running=false;handler.removeCallbacks(hideMediaControls);loadVersion++;requestedKey="";handler.removeCallbacks(tick);handler.removeCallbacks(blacken);macRequested=-1;
      if(listening&&mediaManager!=null){try{mediaManager.removeOnActiveSessionsChangedListener(sessions);}catch(Exception ignored){}listening=false;}
      setMedia(null);album.setSpinning(false);if(availability!=null)availability.accept(false);if(!preserveVisual)clearMedia();
    }
    void release(){
      // RenderThread can still own the previous frame. Drop references rather than recycling displayed bitmaps.
      photo=null;glass=null;album.setSpinning(false);album.clearArtwork();loadedKey="";requestedKey="";selectedMode="";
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
      if(!running||backgroundBlack||fadingBlack)return;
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
      media=next;
      if(media!=null&&running)try{media.registerCallback(mediaCallbacks,handler);}catch(Exception ignored){}
    }
    private void clearMedia(){mediaTitle="";mediaArtist="";mediaState="";album.clearArtwork();album.setSpinning(false);album.setVisibility(View.GONE);albumRim.setVisibility(View.GONE);mediaAvailable(false);requestLayout();invalidate();}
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
      Bitmap raw=m.getBitmap(MediaMetadata.METADATA_KEY_DISPLAY_ICON);
      if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART);
      if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ART);
      album.setArtwork(identity,raw);
      mediaTitle=title;mediaArtist=artist;mediaState=state==PlaybackState.STATE_PAUSED?"PAUSED":state==PlaybackState.STATE_BUFFERING?"BUFFERING":"NOW PLAYING";album.setVisibility(View.VISIBLE);albumRim.setVisibility(View.VISIBLE);album.setSpinning(state==PlaybackState.STATE_PLAYING&&running);actions[1].setPlaying(state==PlaybackState.STATE_PLAYING);long supported=p.getActions();actions[0].setAlpha((supported&PlaybackState.ACTION_SKIP_TO_PREVIOUS)!=0?1f:.55f);actions[2].setAlpha((supported&PlaybackState.ACTION_SKIP_TO_NEXT)!=0?1f:.55f);mediaAvailable(true);requestLayout();invalidate();
    }

    private void refreshClock(){
      String format=prefs.getString("clock","24");long minute=System.currentTimeMillis()/60000L;if(minute==currentMinute && !clockText.isEmpty()&&format.equals(clockFormat))return;clockFormat=format;
      currentMinute=minute;Date now=new Date();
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
      album.measure(exact,exact);albumRim.measure(exact,exact);
      int h=getMeasuredHeight(),d=Math.max(1,Math.round(h*.064f)),openWidth=Math.max(d,Math.round(h*.17f));
      for(MediaAction button:actions)button.measure(View.MeasureSpec.makeMeasureSpec(button.kind==3?openWidth:d,View.MeasureSpec.EXACTLY),View.MeasureSpec.makeMeasureSpec(d,View.MeasureSpec.EXACTLY));
      mediaHit.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1,Math.round(getMeasuredWidth()*.68f)),View.MeasureSpec.AT_MOST),exact);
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
      albumRim.layout(album.getLeft(),album.getTop(),album.getRight(),album.getBottom());
      int hitLeft=Math.round(mediaX-h*.008f),hitTop=Math.round(mediaY-h*.008f),hitWidth=Math.round(group+h*.016f),hitHeight=Math.round(side+h*.016f);
      mediaHit.measure(View.MeasureSpec.makeMeasureSpec(hitWidth,View.MeasureSpec.EXACTLY),View.MeasureSpec.makeMeasureSpec(hitHeight,View.MeasureSpec.EXACTLY));mediaHit.layout(hitLeft,hitTop,hitLeft+hitWidth,hitTop+hitHeight);
      int gap=Math.round(h*.011f),diameter=actions[0].getMeasuredWidth(),total=gap*(actions.length-1);
      for(MediaAction action:actions)total+=action.getMeasuredWidth();
      int bx=Math.round((w-total)/2f+dx),by=Math.min(h-diameter-Math.round(h*.025f),Math.round(mediaY+side+h*.012f));
      for(MediaAction action:actions){int bw=action.getMeasuredWidth();action.layout(bx,by,bx+bw,by+diameter);bx+=bw+gap;}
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
      if(backgroundBlack)c.drawColor(Color.BLACK);
      else{
        if(photo!=null&&!photo.isRecycled()){cover(photo,w,h,photoRect);c.drawBitmap(photo,null,photoRect,p);}else drawGradient(c,w,h);
        if(fadingBlack){
          float f=Math.max(0f,Math.min(1f,(SystemClock.elapsedRealtime()-blackFadeStarted)/(float)BLACK_FADE_MS));
          float ease=f*f*(3f-2f*f);
          // Cover only the wallpaper, before drawing the bright neutral clock/media.
          p.setShader(null);p.setColor(Color.argb(Math.round(255f*ease),0,0,0));c.drawRect(0,0,w,h,p);
          if(f>=1f)finishBlack();
        }
      }
      // No full-screen contrast or tint layer: match the chosen Home wallpaper's actual image.
      refreshClock();
      int minute=minuteOfHour;float dx=(minute%5-2)*w*.003f,dy=(minute%7-3)*h*.003f;
      // Standby keeps its original white glass/date; the color setting is Home-only.
      p.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));p.setTextAlign(Paint.Align.CENTER);p.setTextSize(h*.073f);p.setColor(0xfff8fcff);p.setShadowLayer(h*.009f,0,h*.002f,0xaa14263a);c.drawText(dateText,w*.5f+dx,h*.31f+dy,p);p.clearShadowLayer();
      clockLine.setColor(0);
      clockLine.update(clockText,h*.39f,GlassClock.getStyle(getContext()));RectF bounds=clockLine.bounds;
      float scale=Math.min(1,(w*.74f)/Math.max(1,clockLine.visible.width()));float x=w*.5f+dx-clockLine.visible.centerX()*scale,y=h*.49f+dy-(bounds.top+bounds.height()/2)*scale;
      c.save();c.translate(x,y);c.scale(scale,scale);RectF sample=null;
      if(glass!=null&&!glass.isRecycled()){cover(glass,w,h,photoRect);sample=new RectF((photoRect.left-x)/scale,(photoRect.top-y)/scale,(photoRect.right-x)/scale,(photoRect.bottom-y)/scale);sample.offset(-h*.014f,h*.01f);}
      clockLine.draw(c,h*.0017f,glass,sample);c.restore();
      drawMedia(c,w,h,dx,dy);
      // Attribution remains in the wallpaper gallery/catalog; no persistent credit overlay in Standby.
      if(running&&isShown()){if(clockLine.animating())postInvalidateOnAnimation();else if(fadingBlack)postInvalidateDelayed(83L);else if(procedural&&!backgroundBlack)postInvalidateDelayed(125);}
    }
  }
}
