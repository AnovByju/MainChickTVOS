package com.ansub.tvhome;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Intent;
import android.animation.ValueAnimator;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.ColorDrawable;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.*;
import android.widget.*;
import java.util.*;

public final class NowPlaying {
  private static final WeakHashMap<Activity,State> STATES=new WeakHashMap<>();
  private NowPlaying(){}
  private static State state(Activity a){State s=STATES.get(a);if(s==null){s=new State(a);STATES.put(a,s);}return s;}
  public static void attach(Activity host,View root,View firstApp,View control){
    if(!(root instanceof FrameLayout))return;
    State s=state(host);s.attach((FrameLayout)root,firstApp,control);
  }
  public static void openFromControlCenter(Activity a){
    State s=STATES.get(a);
    if(s!=null&&s.controller!=null&&s.icon!=null&&s.icon.isShown())s.open();
    else Toast.makeText(a,"No active media session",Toast.LENGTH_SHORT).show();
  }
  public static void resume(Activity a){state(a).resume();}
  public static void pause(Activity a){State s=STATES.get(a);if(s!=null)s.pause();}
  public static void destroy(Activity a){State s=STATES.remove(a);if(s!=null)s.destroy();}
  // Keep the Home shortcut for a real paused track; stopped/empty sessions do not qualify.
  static int playbackRank(int state,boolean metadata){
    if(!metadata)return 0;
    switch(state){
      case PlaybackState.STATE_PLAYING:return 4;
      case PlaybackState.STATE_BUFFERING:case PlaybackState.STATE_CONNECTING:
      case PlaybackState.STATE_FAST_FORWARDING:case PlaybackState.STATE_REWINDING:
      case PlaybackState.STATE_SKIPPING_TO_NEXT:case PlaybackState.STATE_SKIPPING_TO_PREVIOUS:
      case PlaybackState.STATE_SKIPPING_TO_QUEUE_ITEM:return 3;
      case PlaybackState.STATE_PAUSED:return 2;
      default:return 0;
    }
  }
  private static final class State {
    final Activity a;final Handler handler=new Handler(Looper.getMainLooper());final MediaSessionManager mgr;final AudioManager audio;
    final ComponentName listener;Card card;CoverButton icon,closeIcon;Dialog popup;FrameLayout root;View firstApp,control; boolean closing;FrameLayout popupShell;ValueAnimator motion;double phase=-.48,velocity;float frost;MediaController controller;boolean listening,resumed;final ArtworkFade artwork=new ArtworkFade(160);
    final MediaSessionManager.OnActiveSessionsChangedListener sessions=items->choose(items);
    // Observe ALL active sessions, including those currently stopped/empty. A session
    // can start or resume playback without Android changing the active-session list.
    final LinkedHashMap<MediaSession.Token,Watch> watches=new LinkedHashMap<>();
    int originalControlLeft=View.NO_ID,originalAppUp=View.NO_ID;
    private final class Watch extends MediaController.Callback {
      final MediaController media;final MediaSession.Token token;
      Watch(MediaController m){media=m;token=m.getSessionToken();}
      boolean current(){return resumed&&watches.get(token)==this;}
      @Override public void onMetadataChanged(MediaMetadata m){if(current())chooseBest();}
      @Override public void onPlaybackStateChanged(PlaybackState p){if(current())chooseBest();}
      @Override public void onSessionDestroyed(){if(current()){watches.remove(token);unwatch(this);chooseBest();}}
    }
    void unwatch(Watch w){try{w.media.unregisterCallback(w);}catch(RuntimeException ignored){}}
    void clearWatches(){for(Watch w:watches.values())unwatch(w);watches.clear();}
    final Runnable tick=new Runnable(){public void run(){if(!resumed)return;if(controller==null){if(card!=null)selectSessions();return;}if(artwork.current()==null){refresh();return;}if(card==null||card.getVisibility()!=View.VISIBLE)return;card.updatePosition();PlaybackState p=controller.getPlaybackState();if(p!=null&&p.getState()==PlaybackState.STATE_PLAYING)handler.postDelayed(this,1000);}};
    State(Activity host){a=host;mgr=(MediaSessionManager)a.getSystemService(Context.MEDIA_SESSION_SERVICE);audio=(AudioManager)a.getSystemService(Context.AUDIO_SERVICE);listener=new ComponentName(a,MediaAccessService.class);}
    int px(float n){return Math.round(n*a.getResources().getDisplayMetrics().widthPixels/1920f);}
    void attach(FrameLayout root,View app,View cc){
      if(control!=cc){
        if(control!=null)control.setNextFocusLeftId(originalControlLeft);
        originalControlLeft=cc==null?View.NO_ID:cc.getNextFocusLeftId();
      }
      if(firstApp!=app){
        if(firstApp!=null)firstApp.setNextFocusUpId(originalAppUp);
        originalAppUp=app==null?View.NO_ID:app.getNextFocusUpId();
      }
      this.root=root;firstApp=app;control=cc;if(cc==null||!(cc.getParent() instanceof View)){setIconAvailable(false);return;}
      View wrap=(View)cc.getParent();if(!(wrap.getLayoutParams() instanceof FrameLayout.LayoutParams))return;
      FrameLayout.LayoutParams base=(FrameLayout.LayoutParams)wrap.getLayoutParams();
      if(icon==null) {icon=new CoverButton(a,this);icon.setVisibility(View.GONE);icon.setFocusable(false);icon.setOnClickListener(v->open());}
      FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(base.width,base.height);
      lp.leftMargin=base.leftMargin-base.width-px(16);lp.topMargin=base.topMargin;
      if(icon.getParent()!=root){if(icon.getParent() instanceof ViewGroup)((ViewGroup)icon.getParent()).removeView(icon);root.addView(icon,lp);}else icon.setLayoutParams(lp);
      HomeGlass.applyPane(a,icon,36);
      if(cc.getId()==View.NO_ID)cc.setId(View.generateViewId());
      icon.setNextFocusRightId(cc.getId());
      if(firstApp!=null){if(firstApp.getId()==View.NO_ID)firstApp.setId(View.generateViewId());icon.setNextFocusDownId(firstApp.getId());}
      else icon.setNextFocusDownId(View.NO_ID);
      refresh();
    }
    void setIconAvailable(boolean available){
      if(icon==null)return;
      available=available&&control!=null&&control.getVisibility()==View.VISIBLE;
      boolean hadFocus=icon.hasFocus();
      // The Control Center is already the rightmost absolute-positioned tile;
      // leaving it anchored avoids a jump, and GONE removes the empty media tile.
      icon.setVisibility(available?View.VISIBLE:View.GONE);
      icon.setFocusable(available);icon.setClickable(available);
      if(control!=null)control.setNextFocusLeftId(available?icon.getId():originalControlLeft);
      if(firstApp!=null)firstApp.setNextFocusUpId(available?icon.getId():control!=null?control.getId():originalAppUp);
      if(!available&&hadFocus&&resumed&&popup==null){View fallback=control!=null&&control.isShown()?control:firstApp;if(fallback!=null&&fallback.isShown())fallback.requestFocus();}
    }
    void restoreHomeFocus(){if(!resumed||!a.hasWindowFocus())return;View target=icon!=null&&icon.isShown()?icon:control!=null&&control.isShown()?control:firstApp;if(target!=null&&target.isShown())target.requestFocus();}
    void open(){
      if(popup!=null||icon==null||!icon.isShown()||controller==null||a.isFinishing())return;
      Dialog d=new Dialog(a);popup=d;closing=false;d.requestWindowFeature(Window.FEATURE_NO_TITLE);
      FrameLayout shell=new FrameLayout(a);popupShell=shell;phase=-.48;velocity=0;frost=0;shell.setClipChildren(false);shell.setOnClickListener(v->close());
      int[] pos=new int[2];icon.getLocationOnScreen(pos);int screen=a.getResources().getDisplayMetrics().widthPixels;
      int width=px(650),height=px(238),left=Math.max(px(32),Math.min(screen-width-px(48),pos[0]+icon.getWidth()-width));
      card=new Card(a,this);card.setVisibility(View.VISIBLE);card.setClickable(true);card.setOnClickListener(v->{});
      FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(width,height);p.leftMargin=left;p.topMargin=pos[1]+icon.getHeight()+px(20);
      shell.addView(card,p);card.layoutControls(238,width/650f);HomeGlass.applyPane(a,card,32);
      closeIcon=new CoverButton(a,this);closeIcon.setAngle(icon.getAngle());icon.syncSpin();closeIcon.setContentDescription("Close Now Playing");closeIcon.setOnClickListener(v->close());
      FrameLayout.LayoutParams cp=new FrameLayout.LayoutParams(icon.getWidth(),icon.getHeight());cp.leftMargin=pos[0];cp.topMargin=pos[1];shell.addView(closeIcon,cp);HomeGlass.applyPane(a,closeIcon,36);
      closeIcon.setNextFocusDownId(card.toggle.getId());for(Button b:card.buttons)b.setNextFocusUpId(closeIcon.getId());card.openApp.setNextFocusUpId(closeIcon.getId());
      d.setContentView(shell);d.setCancelable(false);
      d.setOnKeyListener((di,key,e)->{if(key==KeyEvent.KEYCODE_BACK){if(e.getAction()==KeyEvent.ACTION_UP)close();return true;}return closing;});
      d.setOnDismissListener(di->{if(popup!=d)return;handler.removeCallbacks(tick);if(motion!=null){motion.cancel();motion=null;}popup=null;popupShell=null;card=null;if(icon!=null&&closeIcon!=null){icon.setAngle(closeIcon.getAngle());}closeIcon=null;closing=false;if(icon!=null)icon.syncSpin();if(resumed)refresh();if(icon!=null&&resumed)icon.post(()->restoreHomeFocus());});
      Window w=d.getWindow();w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
      w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
      card.setPivotX(Math.max(0,Math.min(width,pos[0]+icon.getWidth()/2f-left)));card.setPivotY(0);presentMotion();
      d.show();UiSound.attach(d);w.setLayout(-1,-1);w.setGravity(Gravity.TOP|Gravity.LEFT);refresh();
      if(popup==d&&!closing){animatePopup(true,null);(controller==null?closeIcon:card.toggle).requestFocus();}
    }
    void presentMotion(){if(card==null||popupShell==null)return;float scale=(float)(.94+.06*GlassControlCenter.clamp(phase,-.48,1.1));card.setScaleX(scale);card.setScaleY(scale);card.setAlpha((float)(.80+.20*GlassControlCenter.clamp(phase,0,1)));popupShell.setBackgroundColor(Color.argb(Math.round(33*frost),0,0,0));}
    void animatePopup(boolean opening,Runnable after){
      if(motion!=null){motion.cancel();motion=null;}Dialog d=popup;final double from=phase,v=velocity;final float ff=frost;
      if(android.os.Build.VERSION.SDK_INT>=26&&!ValueAnimator.areAnimatorsEnabled()){phase=opening?1:-.48;velocity=0;frost=opening?1:0;presentMotion();if(!opening){d.dismiss();if(after!=null)after.run();}return;}
      motion=ValueAnimator.ofFloat(0,1);motion.setDuration(opening?180:140);motion.setInterpolator(new android.view.animation.LinearInterpolator());
      motion.addUpdateListener(an->{if(popup!=d)return;float u=an.getAnimatedFraction();double[] sv=GlassControlCenter.spring(from,v,opening,u*.300);phase=sv[0];velocity=sv[1];float raw=u*u*(3-2*u);frost=ff+((opening?1:0)-ff)*raw;presentMotion();});
      motion.addListener(new AnimatorListenerAdapter(){boolean cancelled;@Override public void onAnimationCancel(Animator an){cancelled=true;}@Override public void onAnimationEnd(Animator an){if(cancelled||popup!=d)return;phase=opening?1:-.48;velocity=0;frost=opening?1:0;presentMotion();if(!opening){card.setVisibility(View.INVISIBLE);d.dismiss();if(after!=null)after.run();}}});motion.start();
    }
    void close(){close(null);}
    void close(Runnable after){if(popup==null||closing)return;closing=true;animatePopup(false,after);}
    void openMediaApp(){if(controller==null)return;final MediaController current=controller;close(()->{
      try{PendingIntent pi=current.getSessionActivity();if(pi!=null){pi.send();return;}}catch(PendingIntent.CanceledException|RuntimeException ignored){}
      try{Intent i=a.getPackageManager().getLeanbackLaunchIntentForPackage(current.getPackageName());if(i==null)i=a.getPackageManager().getLaunchIntentForPackage(current.getPackageName());if(i!=null){a.startActivity(i);return;}}catch(RuntimeException ignored){}
      Toast.makeText(a,"Unable to open the media app",Toast.LENGTH_SHORT).show();
    });}
    void resume(){if(resumed)return;resumed=true;selectSessions();}
    void pause(){resumed=false;if(popup!=null)popup.dismiss();handler.removeCallbacks(tick);if(listening&&mgr!=null){try{mgr.removeOnActiveSessionsChangedListener(sessions);}catch(Exception ignored){}listening=false;}clearWatches();setController(null);artwork.clear();setIconAvailable(false);updateIcons();}
    void destroy(){pause();if(control!=null)control.setNextFocusLeftId(originalControlLeft);if(firstApp!=null)firstApp.setNextFocusUpId(originalAppUp);if(icon!=null&&icon.getParent() instanceof ViewGroup)((ViewGroup)icon.getParent()).removeView(icon);icon=null;card=null;firstApp=null;control=null;root=null;}
    void selectSessions(){if(!resumed)return;if(mgr==null){clearWatches();setController(null);refresh();return;}try{if(!listening){mgr.addOnActiveSessionsChangedListener(sessions,listener,handler);listening=true;}choose(mgr.getActiveSessions(listener));}catch(SecurityException e){clearWatches();setController(null);refresh();}catch(RuntimeException e){android.util.Log.w("NowPlaying","Media session unavailable",e);clearWatches();setController(null);refresh();}}
    void choose(List<MediaController> items){
      if(!resumed)return;
      LinkedHashMap<MediaSession.Token,Watch> next=new LinkedHashMap<>();
      if(items!=null)for(MediaController c:items){if(c==null)continue;try{
        MediaSession.Token token=c.getSessionToken();if(next.containsKey(token))continue;
        Watch w=watches.get(token);if(w==null){w=new Watch(c);try{c.registerCallback(w,handler);}catch(RuntimeException ignored){}}
        next.put(token,w);
      }catch(RuntimeException ignored){}}
      for(Watch w:watches.values())if(!next.containsKey(w.token))unwatch(w);
      watches.clear();watches.putAll(next);chooseBest();
    }
    void chooseBest(){
      if(!resumed)return;MediaController best=null;int rank=0;
      for(Watch w:watches.values())try{
        PlaybackState p=w.media.getPlaybackState();
        int score=p==null?0:playbackRank(p.getState(),w.media.getMetadata()!=null);
        // Favor the currently shown track among equal-priority sessions; don't steal focus.
        boolean current=controller!=null&&w.token.equals(controller.getSessionToken());
        if(score>rank||(score>0&&score==rank&&current)){best=w.media;rank=score;}
      }catch(RuntimeException ignored){}
      setController(best);refresh();
    }
    void setController(MediaController next){if(controller==next||(controller!=null&&next!=null&&controller.getSessionToken().equals(next.getSessionToken())))return;controller=next;}
    void noMedia(){artwork.clear();setIconAvailable(false);updateIcons();if(card!=null){card.empty();close();}}
    void refresh(){handler.removeCallbacks(tick);if(!resumed||controller==null){noMedia();return;}
      MediaMetadata m;PlaybackState p;try{m=controller.getMetadata();p=controller.getPlaybackState();}catch(RuntimeException e){noMedia();return;}
      if(p==null||playbackRank(p.getState(),m!=null)==0){noMedia();return;}
      setIconAvailable(true);
      String title=str(m.getText(MediaMetadata.METADATA_KEY_DISPLAY_TITLE));if(title.isEmpty())title=str(m.getText(MediaMetadata.METADATA_KEY_TITLE));if(title.isEmpty())title="Now playing";
      String artist=str(m.getText(MediaMetadata.METADATA_KEY_DISPLAY_SUBTITLE));if(artist.isEmpty())artist=str(m.getText(MediaMetadata.METADATA_KEY_ARTIST));if(artist.isEmpty())artist=str(m.getText(MediaMetadata.METADATA_KEY_ALBUM));if(artist.isEmpty())try{artist=a.getPackageManager().getApplicationLabel(a.getPackageManager().getApplicationInfo(controller.getPackageName(),0)).toString();}catch(Exception ignored){artist="Media";}
      String key=controller.getPackageName()+":"+str(m.getText(MediaMetadata.METADATA_KEY_MEDIA_ID))+":"+title+":"+artist;
      Bitmap raw=m.getBitmap(MediaMetadata.METADATA_KEY_DISPLAY_ICON);if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART);if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ART);
      artwork.update(key,raw);
      updateIcons();if(card!=null){card.setData(title,artist,p);card.updatePosition();}if((card!=null&&p.getState()==PlaybackState.STATE_PLAYING)||(artwork.current()==null&&(p.getState()==PlaybackState.STATE_PLAYING||p.getState()==PlaybackState.STATE_PAUSED)))handler.postDelayed(tick,1000);
    }
    void updateIcons(){PlaybackState p=null;try{if(resumed&&controller!=null)p=controller.getPlaybackState();}catch(RuntimeException ignored){}boolean playing=p!=null&&p.getState()==PlaybackState.STATE_PLAYING;if(icon!=null)icon.setPlaying(playing);if(closeIcon!=null)closeIcon.setPlaying(playing);}
    static String str(CharSequence x){return x==null?"":x.toString();}
    void command(int type){if(controller==null)return;try{MediaController.TransportControls c=controller.getTransportControls();PlaybackState p=controller.getPlaybackState();if(type==0)c.skipToPrevious();else if(type==2)c.skipToNext();else if(p!=null&&p.getState()==PlaybackState.STATE_PLAYING)c.pause();else c.play();}catch(RuntimeException e){android.util.Log.w("NowPlaying","Media control failed",e);}}
  }
  /** Artwork rotates as a transform on its own render node. Glass background never redraws per frame. */
  private static final class CoverButton extends FrameLayout{
    final State state;Disc disc;boolean playing,spinning;int shownVersion=-1;long lastSpin;
    final Runnable rotationTick=new Runnable(){public void run(){if(!spinning)return;if(!canSpin()){stopSpin();return;}long now=SystemClock.uptimeMillis();float angle=(disc.getRotation()+Math.min(160,Math.max(0,now-lastSpin))*.025f)%360f;lastSpin=now;disc.setRotation(angle);postDelayed(this,83);}};
    CoverButton(Context c,State s){super(c);state=s;setId(View.generateViewId());setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription("Now Playing");setTag("now-playing");setClipChildren(false);disc=new Disc(c);disc.setFocusable(false);disc.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);addView(disc,new FrameLayout.LayoutParams(-1,-1));setOnFocusChangeListener((v,f)->invalidate());}
    float getAngle(){return disc.getRotation()%360f;}
    void setAngle(float a){stopSpin();disc.setRotation(a);syncSpin();}
    boolean canSpin(){return disc!=null&&playing&&state.resumed&&isAttachedToWindow()&&isShown()&&getWindowVisibility()==View.VISIBLE&&(this!=state.icon||state.closeIcon==null);}
    void stopSpin(){spinning=false;removeCallbacks(rotationTick);lastSpin=0;}
    void syncSpin(){if(disc==null)return;if(!canSpin()){stopSpin();return;}if(spinning)return;spinning=true;lastSpin=SystemClock.uptimeMillis();postDelayed(rotationTick,83);}
    void setPlaying(boolean value){playing=value;if(shownVersion!=state.artwork.version()){shownVersion=state.artwork.version();disc.invalidate();}syncSpin();}
    @Override protected void onAttachedToWindow(){super.onAttachedToWindow();syncSpin();}
    @Override protected void onDetachedFromWindow(){stopSpin();super.onDetachedFromWindow();}
    @Override protected void onWindowVisibilityChanged(int visibility){super.onWindowVisibilityChanged(visibility);syncSpin();}
    @Override protected void onVisibilityChanged(View changed,int visibility){super.onVisibilityChanged(changed,visibility);syncSpin();}
    private final class Disc extends View{
      final Paint p=new Paint(3);final Path clip=new Path(),beam=new Path();final RectF b=new RectF();
      Disc(Context c){super(c);setFocusable(false);beam.moveTo(-4,-15);beam.lineTo(17,-20);beam.lineTo(17,-14);beam.lineTo(-4,-9);beam.close();}
      void note(Canvas c,float size,int alpha){
        if(alpha<=0)return;c.save();c.translate(getWidth()/2f,getHeight()/2f);c.scale(size/72,size/72);
        p.setColor(0xfff6f6f6);p.setAlpha(alpha);p.setStyle(Paint.Style.FILL);c.drawOval(-13,8,-1,18,p);c.drawOval(5,3,17,13,p);c.drawRoundRect(-4,-15,0,13,2,2,p);c.drawRoundRect(13,-20,17,8,2,2,p);c.drawPath(beam,p);c.restore();
      }
      @Override protected void onDraw(Canvas c){
        float size=Math.min(getWidth(),getHeight()),inset=size*.14f;b.set(inset,inset,getWidth()-inset,getHeight()-inset);
        float f=state.artwork.fraction();c.save();clip.reset();clip.addCircle(b.centerX(),b.centerY(),Math.min(b.width(),b.height())/2,Path.Direction.CW);c.clipPath(clip);
        p.setColor(Color.WHITE);p.setFilterBitmap(true);state.artwork.draw(c,p,b,f,alpha->note(c,size,alpha));c.restore();
        if(f<1f&&isShown()&&getWindowVisibility()==View.VISIBLE)postInvalidateOnAnimation();
      }
    }
  }
  private static final class ArtTile extends View {
    final ArtworkFade fade;final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);final RectF dst=new RectF();
    ArtTile(Context c,ArtworkFade fade){super(c);this.fade=fade;setFocusable(false);}
    @Override protected void onDraw(Canvas c){dst.set(0,0,getWidth(),getHeight());float f=fade.fraction();fade.draw(c,p,dst,f,null);if(f<1f&&isShown()&&getWindowVisibility()==View.VISIBLE)postInvalidateOnAnimation();}
  }
  private static final class Card extends FrameLayout {
    final State state;final ArtTile art;final TextView heading,title,artist,openApp;final Button prev,toggle,next;final Button[] buttons;final Progress progress;
    float unit;Card(Activity a,State s){super(a);state=s;setClipChildren(false);setClipToPadding(false);setFocusable(false);setVisibility(GONE);art=new ArtTile(a,s.artwork);art.setClipToOutline(true);GradientDrawable artBg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff788ba9,0xff34384b});artBg.setCornerRadius(18);art.setBackground(artBg);addView(art);heading=label(a,"NOW PLAYING",18,0xffc7d6e8);title=label(a,"",29,0xfff8fbff);title.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));artist=label(a,"",21,0xffd8e1eb);addView(heading);addView(title);addView(artist);prev=new Button(a,0);toggle=new Button(a,1);next=new Button(a,2);buttons=new Button[]{prev,toggle,next};for(Button b:buttons){addView(b);b.setOnClickListener(v->state.command(b.kind));}prev.setNextFocusRightId(toggle.getId());toggle.setNextFocusLeftId(prev.getId());toggle.setNextFocusRightId(next.getId());next.setNextFocusLeftId(toggle.getId());openApp=label(a,"Open App ↗",20,0xfff8fbff);openApp.setId(View.generateViewId());openApp.setGravity(Gravity.CENTER);openApp.setFocusable(true);openApp.setFocusableInTouchMode(true);openApp.setClickable(true);openApp.setOnClickListener(v->state.openMediaApp());openApp.setOnFocusChangeListener((v,f)->styleOpen());addView(openApp);next.setNextFocusRightId(openApp.getId());openApp.setNextFocusLeftId(next.getId());progress=new Progress(a);addView(progress);}
    void styleOpen(){GradientDrawable bg=new GradientDrawable();bg.setColor(openApp.isFocused()?0x68ffffff:0x28ffffff);bg.setCornerRadius(30*unit);bg.setStroke(Math.max(1,Math.round(unit*(openApp.isFocused()?2:1))),openApp.isFocused()?0xfff5fbff:0x52ffffff);openApp.setBackground(bg);}
    static TextView label(Context a,String text,int size,int color){TextView t=new TextView(a);t.setText(text);t.setTextColor(color);t.setSingleLine(true);t.setEllipsize(TextUtils.TruncateAt.END);t.setIncludeFontPadding(false);t.setGravity(Gravity.CENTER_VERTICAL);return t;}
    void place(View v,int x,int y,int w,int h){FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(Math.round(w*unit),Math.round(h*unit));lp.leftMargin=Math.round(x*unit);lp.topMargin=Math.round(y*unit);v.setLayoutParams(lp);}
    void layoutControls(int height,float u){unit=u;boolean compact=height<180;int as=compact?92:136;int ay=compact?22:26;int tx=as+46;place(art,24,ay,as,as);((GradientDrawable)art.getBackground()).setCornerRadius(18*u);heading.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,18*u);title.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,(compact?24:29)*u);artist.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,(compact?18:21)*u);place(heading,tx,20,650-tx-24,26);place(title,tx,47,650-tx-24,compact?30:38);place(artist,tx,compact?76:86,650-tx-24,28);int y=compact?103:125,button=compact?50:64;int start=tx+12;for(int i=0;i<3;i++)place(buttons[i],start+i*(button+12),y,button,button);place(openApp,470,y+4,152,button-8);openApp.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,20*u);styleOpen();place(progress,24,height-24,602,7);progress.setVisibility(compact?GONE:VISIBLE);}
    void empty(){title.setText("Not playing");artist.setText("Start media in any supported app");art.invalidate();for(Button b:buttons){b.setEnabled(false);b.setFocusable(false);b.setAlpha(.35f);}openApp.setEnabled(false);openApp.setFocusable(false);openApp.setAlpha(.35f);progress.fraction=0;progress.invalidate();if(closeIconAvailable())state.closeIcon.requestFocus();}
    boolean closeIconAvailable(){return state.closeIcon!=null;}
    void setData(String t,String a,PlaybackState p){for(Button button:buttons){button.setEnabled(true);button.setFocusable(true);}openApp.setEnabled(true);openApp.setFocusable(true);openApp.setAlpha(1);toggle.setAlpha(1);title.setText(t);artist.setText(a);art.invalidate();toggle.playing=p.getState()==PlaybackState.STATE_PLAYING;toggle.setContentDescription(toggle.playing?"Pause":"Play");toggle.invalidate();long actions=p.getActions();prev.setAlpha((actions&PlaybackState.ACTION_SKIP_TO_PREVIOUS)!=0?.98f:.55f);next.setAlpha((actions&PlaybackState.ACTION_SKIP_TO_NEXT)!=0?.98f:.55f);}
    void updatePosition(){MediaController c=state.controller;if(c==null)return;PlaybackState p=c.getPlaybackState();MediaMetadata m=c.getMetadata();if(p==null||m==null)return;long duration=m.getLong(MediaMetadata.METADATA_KEY_DURATION),position=p.getPosition();if(p.getState()==PlaybackState.STATE_PLAYING)position+=(long)((SystemClock.elapsedRealtime()-p.getLastPositionUpdateTime())*p.getPlaybackSpeed());progress.fraction=duration>0?Math.max(0,Math.min(1,position/(float)duration)):0;progress.invalidate();}
  }
  static final class Progress extends View {final Paint p=new Paint(3);float fraction;Progress(Context c){super(c);setFocusable(false);}protected void onDraw(Canvas c){float w=getWidth(),h=getHeight();p.setColor(0x55ffffff);c.drawRoundRect(0,0,w,h,h/2,h/2,p);p.setColor(0xffecf6ff);c.drawRoundRect(0,0,w*fraction,h,h/2,h/2,p);}}
  static final class Button extends View{final int kind;boolean playing;final Paint p=new Paint(3);Button(Context c,int k){super(c);kind=k;setId(View.generateViewId());setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription(k==0?"Previous track":k==2?"Next track":"Play");setOnFocusChangeListener((v,f)->invalidate());}
    @Override protected void onDraw(Canvas c){float w=getWidth(),h=getHeight(),r=Math.min(w,h)*.46f;c.save();c.translate(w/2,h/2);p.setStyle(Paint.Style.FILL);p.setColor(isFocused()?0x75ffffff:kind==1?0x39ffffff:0x14ffffff);c.drawCircle(0,0,r,p);if(isFocused()){p.setStyle(Paint.Style.STROKE);p.setColor(0xfff5fbff);p.setStrokeWidth(Math.max(1,w*.035f));c.drawCircle(0,0,r,p);}p.setStyle(Paint.Style.FILL);p.setColor(0xfff7fbff);c.scale(w/50,h/50);if(kind==1){if(playing){c.drawRoundRect(-9,-13,-3,13,2,2,p);c.drawRoundRect(3,-13,9,13,2,2,p);}else{Path a=new Path();a.moveTo(-9,-14);a.lineTo(13,0);a.lineTo(-9,14);a.close();c.drawPath(a,p);}}else{float d=kind==0?-1:1;c.scale(d,1);Path a=new Path();a.moveTo(-10,-10);a.lineTo(5,0);a.lineTo(-10,10);a.close();c.drawPath(a,p);Path b=new Path();b.moveTo(1,-10);b.lineTo(16,0);b.lineTo(1,10);b.close();c.drawPath(b,p);}c.restore();}
  }
}
