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
  public static void resume(Activity a){state(a).resume();}
  public static void pause(Activity a){State s=STATES.get(a);if(s!=null)s.pause();}
  public static void destroy(Activity a){State s=STATES.remove(a);if(s!=null)s.destroy();}
  private static final class State {
    final Activity a;final Handler handler=new Handler(Looper.getMainLooper());final MediaSessionManager mgr;final AudioManager audio;
    final ComponentName listener;Card card;CoverButton icon,closeIcon;Dialog popup;FrameLayout root;View firstApp,control; boolean closing;FrameLayout popupShell;ValueAnimator motion;double phase=-.48,velocity;float frost;MediaController controller;boolean listening,resumed;Bitmap artwork;String artIdentity="";
    final MediaSessionManager.OnActiveSessionsChangedListener sessions=items->choose(items);
    final MediaController.Callback observer=new MediaController.Callback(){
      @Override public void onMetadataChanged(MediaMetadata m){refresh();}
      @Override public void onPlaybackStateChanged(PlaybackState p){refresh();}
      @Override public void onSessionDestroyed(){selectSessions();}
    };
    final Runnable tick=new Runnable(){public void run(){if(!resumed)return;if(controller==null){if(card!=null)selectSessions();return;}if(artwork==null||artwork.isRecycled()){refresh();return;}if(card==null||card.getVisibility()!=View.VISIBLE)return;card.updatePosition();PlaybackState p=controller.getPlaybackState();if(p!=null&&p.getState()==PlaybackState.STATE_PLAYING)handler.postDelayed(this,1000);}};
    State(Activity host){a=host;mgr=(MediaSessionManager)a.getSystemService(Context.MEDIA_SESSION_SERVICE);audio=(AudioManager)a.getSystemService(Context.AUDIO_SERVICE);listener=new ComponentName(a,MediaAccessService.class);}
    int px(float n){return Math.round(n*a.getResources().getDisplayMetrics().widthPixels/1920f);}
    void attach(FrameLayout root,View app,View cc){
      this.root=root;firstApp=app;control=cc;if(cc==null||!(cc.getParent() instanceof View))return;
      View wrap=(View)cc.getParent();if(!(wrap.getLayoutParams() instanceof FrameLayout.LayoutParams))return;
      FrameLayout.LayoutParams base=(FrameLayout.LayoutParams)wrap.getLayoutParams();
      if(icon==null) {icon=new CoverButton(a,this);icon.setOnClickListener(v->open());}
      FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(base.width,base.height);
      lp.leftMargin=base.leftMargin-base.width-px(16);lp.topMargin=base.topMargin;
      if(icon.getParent()!=root){if(icon.getParent() instanceof ViewGroup)((ViewGroup)icon.getParent()).removeView(icon);root.addView(icon,lp);}else icon.setLayoutParams(lp);
      HomeGlass.applyPane(a,icon,36);
      if(cc.getId()==View.NO_ID)cc.setId(View.generateViewId());
      cc.setNextFocusLeftId(icon.getId());icon.setNextFocusRightId(cc.getId());
      if(firstApp!=null){if(firstApp.getId()==View.NO_ID)firstApp.setId(View.generateViewId());icon.setNextFocusDownId(firstApp.getId());firstApp.setNextFocusUpId(icon.getId());}
      refresh();
    }
    void open(){
      if(popup!=null||icon==null||a.isFinishing())return;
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
      d.setOnDismissListener(di->{if(popup!=d)return;handler.removeCallbacks(tick);if(motion!=null){motion.cancel();motion=null;}popup=null;popupShell=null;card=null;if(icon!=null&&closeIcon!=null){icon.setAngle(closeIcon.getAngle());}closeIcon=null;closing=false;if(icon!=null)icon.syncSpin();if(resumed)refresh();if(icon!=null&&resumed)icon.post(()->{if(a.hasWindowFocus())icon.requestFocus();});});
      Window w=d.getWindow();w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
      w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
      card.setPivotX(Math.max(0,Math.min(width,pos[0]+icon.getWidth()/2f-left)));card.setPivotY(0);presentMotion();
      d.show();UiSound.attach(d);w.setLayout(-1,-1);w.setGravity(Gravity.TOP|Gravity.LEFT);refresh();
      animatePopup(true,null);
      (controller==null?closeIcon:card.toggle).requestFocus();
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
    void pause(){resumed=false;if(popup!=null)popup.dismiss();handler.removeCallbacks(tick);if(listening&&mgr!=null){try{mgr.removeOnActiveSessionsChangedListener(sessions);}catch(Exception ignored){}listening=false;}setController(null);artwork=null;artIdentity="";updateIcons();}
    void destroy(){pause();if(icon!=null&&icon.getParent() instanceof ViewGroup)((ViewGroup)icon.getParent()).removeView(icon);icon=null;card=null;firstApp=null;control=null;root=null;}
    void selectSessions(){if(!resumed||mgr==null)return;try{if(!listening){mgr.addOnActiveSessionsChangedListener(sessions,listener,handler);listening=true;}choose(mgr.getActiveSessions(listener));}catch(SecurityException e){setController(null);refresh();}catch(RuntimeException e){android.util.Log.w("NowPlaying","Media session unavailable",e);}}
    void choose(List<MediaController> items){if(!resumed)return;MediaController best=null;int rank=-1;if(items!=null)for(MediaController c:items){PlaybackState p=c.getPlaybackState();MediaMetadata m=c.getMetadata();if(p==null||m==null)continue;int s=p.getState();int score=s==PlaybackState.STATE_PLAYING?4:s==PlaybackState.STATE_BUFFERING||s==PlaybackState.STATE_CONNECTING?3:s==PlaybackState.STATE_PAUSED?2:0;if(score>rank&&score>0){best=c;rank=score;}}setController(best);refresh();}
    void setController(MediaController next){if(controller!=null&&next!=null&&controller.getSessionToken().equals(next.getSessionToken()))return;if(controller!=null)try{controller.unregisterCallback(observer);}catch(Exception ignored){}controller=next;artwork=null;artIdentity="";if(next!=null&&resumed)try{next.registerCallback(observer,handler);}catch(Exception ignored){}}
    void refresh(){handler.removeCallbacks(tick);if(!resumed||controller==null){artwork=null;updateIcons();if(card!=null)card.empty();return;}
      MediaMetadata m=controller.getMetadata();PlaybackState p=controller.getPlaybackState();if(m==null||p==null){artwork=null;updateIcons();if(card!=null)card.empty();return;}
      String title=str(m.getText(MediaMetadata.METADATA_KEY_DISPLAY_TITLE));if(title.isEmpty())title=str(m.getText(MediaMetadata.METADATA_KEY_TITLE));if(title.isEmpty())title="Now playing";
      String artist=str(m.getText(MediaMetadata.METADATA_KEY_DISPLAY_SUBTITLE));if(artist.isEmpty())artist=str(m.getText(MediaMetadata.METADATA_KEY_ARTIST));if(artist.isEmpty())artist=str(m.getText(MediaMetadata.METADATA_KEY_ALBUM));if(artist.isEmpty())try{artist=a.getPackageManager().getApplicationLabel(a.getPackageManager().getApplicationInfo(controller.getPackageName(),0)).toString();}catch(Exception ignored){artist="Media";}
      String key=controller.getPackageName()+":"+str(m.getText(MediaMetadata.METADATA_KEY_MEDIA_ID))+":"+title+":"+artist;
      if(!key.equals(artIdentity)||artwork==null||artwork.isRecycled()){artIdentity=key;Bitmap raw=m.getBitmap(MediaMetadata.METADATA_KEY_DISPLAY_ICON);if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART);if(raw==null)raw=m.getBitmap(MediaMetadata.METADATA_KEY_ART);artwork=null;if(raw!=null&&!raw.isRecycled())try{float z=Math.min(1,160f/Math.max(raw.getWidth(),raw.getHeight()));artwork=Bitmap.createScaledBitmap(raw,Math.max(1,Math.round(raw.getWidth()*z)),Math.max(1,Math.round(raw.getHeight()*z)),true);}catch(Exception ignored){}}
      updateIcons();if(card!=null){card.setData(title,artist,artwork,p);card.updatePosition();}if((card!=null&&p.getState()==PlaybackState.STATE_PLAYING)||(artwork==null&&(p.getState()==PlaybackState.STATE_PLAYING||p.getState()==PlaybackState.STATE_PAUSED)))handler.postDelayed(tick,1000);
    }
    void updateIcons(){PlaybackState p=resumed&&controller!=null?controller.getPlaybackState():null;boolean playing=p!=null&&p.getState()==PlaybackState.STATE_PLAYING;if(icon!=null)icon.setPlaying(playing);if(closeIcon!=null)closeIcon.setPlaying(playing);}
    static String str(CharSequence x){return x==null?"":x.toString();}
    void command(int type){if(controller==null)return;try{MediaController.TransportControls c=controller.getTransportControls();PlaybackState p=controller.getPlaybackState();if(type==0)c.skipToPrevious();else if(type==2)c.skipToNext();else if(p!=null&&p.getState()==PlaybackState.STATE_PLAYING)c.pause();else c.play();}catch(RuntimeException e){android.util.Log.w("NowPlaying","Media control failed",e);}}
  }
  /** Artwork rotates as a transform on its own render node. Glass background never redraws per frame. */
  private static final class CoverButton extends FrameLayout{
    final State state;Disc disc;boolean playing,spinning;Bitmap shown;long lastSpin;
    final Runnable rotationTick=new Runnable(){public void run(){if(!spinning)return;if(!canSpin()){stopSpin();return;}long now=SystemClock.uptimeMillis();float angle=(disc.getRotation()+Math.min(160,Math.max(0,now-lastSpin))*.025f)%360f;lastSpin=now;disc.setRotation(angle);postDelayed(this,83);}};
    CoverButton(Context c,State s){super(c);state=s;setId(View.generateViewId());setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription("Now Playing");setTag("now-playing");setClipChildren(false);disc=new Disc(c);disc.setFocusable(false);disc.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);addView(disc,new FrameLayout.LayoutParams(-1,-1));setOnFocusChangeListener((v,f)->invalidate());}
    float getAngle(){return disc.getRotation()%360f;}
    void setAngle(float a){stopSpin();disc.setRotation(a);syncSpin();}
    boolean canSpin(){return disc!=null&&playing&&state.resumed&&isAttachedToWindow()&&isShown()&&getWindowVisibility()==View.VISIBLE&&(this!=state.icon||state.closeIcon==null);}
    void stopSpin(){spinning=false;removeCallbacks(rotationTick);lastSpin=0;}
    void syncSpin(){if(disc==null)return;if(!canSpin()){stopSpin();return;}if(spinning)return;spinning=true;lastSpin=SystemClock.uptimeMillis();postDelayed(rotationTick,83);}
    void setPlaying(boolean value){playing=value;if(shown!=state.artwork){shown=state.artwork;disc.invalidate();}syncSpin();}
    @Override protected void onAttachedToWindow(){super.onAttachedToWindow();syncSpin();}
    @Override protected void onDetachedFromWindow(){stopSpin();super.onDetachedFromWindow();}
    @Override protected void onWindowVisibilityChanged(int visibility){super.onWindowVisibilityChanged(visibility);syncSpin();}
    @Override protected void onVisibilityChanged(View changed,int visibility){super.onVisibilityChanged(changed,visibility);syncSpin();}
    private final class Disc extends View{
      final Paint p=new Paint(3);final Path clip=new Path(),beam=new Path();final RectF b=new RectF();final Rect src=new Rect();
      Disc(Context c){super(c);setFocusable(false);}
      @Override protected void onDraw(Canvas c){
        float size=Math.min(getWidth(),getHeight()),inset=size*.14f;b.set(inset,inset,getWidth()-inset,getHeight()-inset);
        Bitmap a=state.artwork;if(a!=null&&!a.isRecycled()){c.save();clip.reset();clip.addCircle(b.centerX(),b.centerY(),Math.min(b.width(),b.height())/2,Path.Direction.CW);c.clipPath(clip);int side=Math.min(a.getWidth(),a.getHeight()),x=(a.getWidth()-side)/2,y=(a.getHeight()-side)/2;src.set(x,y,x+side,y+side);p.setColor(Color.WHITE);p.setFilterBitmap(true);c.drawBitmap(a,src,b,p);c.restore();}
        else{c.save();c.translate(getWidth()/2f,getHeight()/2f);c.scale(size/72,size/72);p.setColor(0xfff6f6f6);p.setStyle(Paint.Style.FILL);c.drawOval(-13,8,-1,18,p);c.drawOval(5,3,17,13,p);c.drawRoundRect(-4,-15,0,13,2,2,p);c.drawRoundRect(13,-20,17,8,2,2,p);beam.reset();beam.moveTo(-4,-15);beam.lineTo(17,-20);beam.lineTo(17,-14);beam.lineTo(-4,-9);beam.close();c.drawPath(beam,p);c.restore();}
      }
    }
  }
  private static final class Card extends FrameLayout {
    final State state;final ImageView art;final TextView heading,title,artist,openApp;final Button prev,toggle,next;final Button[] buttons;final Progress progress;
    float unit;Card(Activity a,State s){super(a);state=s;setClipChildren(false);setClipToPadding(false);setFocusable(false);setVisibility(GONE);art=new ImageView(a);art.setScaleType(ImageView.ScaleType.CENTER_CROP);art.setClipToOutline(true);GradientDrawable artBg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff788ba9,0xff34384b});artBg.setCornerRadius(18);art.setBackground(artBg);addView(art);heading=label(a,"NOW PLAYING",18,0xffc7d6e8);title=label(a,"",29,0xfff8fbff);title.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));artist=label(a,"",21,0xffd8e1eb);addView(heading);addView(title);addView(artist);prev=new Button(a,0);toggle=new Button(a,1);next=new Button(a,2);buttons=new Button[]{prev,toggle,next};for(Button b:buttons){addView(b);b.setOnClickListener(v->state.command(b.kind));}prev.setNextFocusRightId(toggle.getId());toggle.setNextFocusLeftId(prev.getId());toggle.setNextFocusRightId(next.getId());next.setNextFocusLeftId(toggle.getId());openApp=label(a,"Open App ↗",20,0xfff8fbff);openApp.setId(View.generateViewId());openApp.setGravity(Gravity.CENTER);openApp.setFocusable(true);openApp.setFocusableInTouchMode(true);openApp.setClickable(true);openApp.setOnClickListener(v->state.openMediaApp());openApp.setOnFocusChangeListener((v,f)->styleOpen());addView(openApp);next.setNextFocusRightId(openApp.getId());openApp.setNextFocusLeftId(next.getId());progress=new Progress(a);addView(progress);}
    void styleOpen(){GradientDrawable bg=new GradientDrawable();bg.setColor(openApp.isFocused()?0x68ffffff:0x28ffffff);bg.setCornerRadius(30*unit);bg.setStroke(Math.max(1,Math.round(unit*(openApp.isFocused()?2:1))),openApp.isFocused()?0xfff5fbff:0x52ffffff);openApp.setBackground(bg);}
    static TextView label(Context a,String text,int size,int color){TextView t=new TextView(a);t.setText(text);t.setTextColor(color);t.setSingleLine(true);t.setEllipsize(TextUtils.TruncateAt.END);t.setIncludeFontPadding(false);t.setGravity(Gravity.CENTER_VERTICAL);return t;}
    void place(View v,int x,int y,int w,int h){FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(Math.round(w*unit),Math.round(h*unit));lp.leftMargin=Math.round(x*unit);lp.topMargin=Math.round(y*unit);v.setLayoutParams(lp);}
    void layoutControls(int height,float u){unit=u;boolean compact=height<180;int as=compact?92:136;int ay=compact?22:26;int tx=as+46;place(art,24,ay,as,as);((GradientDrawable)art.getBackground()).setCornerRadius(18*u);heading.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,18*u);title.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,(compact?24:29)*u);artist.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,(compact?18:21)*u);place(heading,tx,20,650-tx-24,26);place(title,tx,47,650-tx-24,compact?30:38);place(artist,tx,compact?76:86,650-tx-24,28);int y=compact?103:125,button=compact?50:64;int start=tx+12;for(int i=0;i<3;i++)place(buttons[i],start+i*(button+12),y,button,button);place(openApp,470,y+4,152,button-8);openApp.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,20*u);styleOpen();place(progress,24,height-24,602,7);progress.setVisibility(compact?GONE:VISIBLE);}
    void empty(){title.setText("Not playing");artist.setText("Start media in any supported app");art.setImageBitmap(null);for(Button b:buttons){b.setEnabled(false);b.setFocusable(false);b.setAlpha(.35f);}openApp.setEnabled(false);openApp.setFocusable(false);openApp.setAlpha(.35f);progress.fraction=0;progress.invalidate();if(closeIconAvailable())state.closeIcon.requestFocus();}
    boolean closeIconAvailable(){return state.closeIcon!=null;}
    void setData(String t,String a,Bitmap b,PlaybackState p){for(Button button:buttons){button.setEnabled(true);button.setFocusable(true);}openApp.setEnabled(true);openApp.setFocusable(true);openApp.setAlpha(1);toggle.setAlpha(1);title.setText(t);artist.setText(a);art.setImageBitmap(b);toggle.playing=p.getState()==PlaybackState.STATE_PLAYING;toggle.setContentDescription(toggle.playing?"Pause":"Play");toggle.invalidate();long actions=p.getActions();prev.setAlpha((actions&PlaybackState.ACTION_SKIP_TO_PREVIOUS)!=0?.98f:.55f);next.setAlpha((actions&PlaybackState.ACTION_SKIP_TO_NEXT)!=0?.98f:.55f);}
    void updatePosition(){MediaController c=state.controller;if(c==null)return;PlaybackState p=c.getPlaybackState();MediaMetadata m=c.getMetadata();if(p==null||m==null)return;long duration=m.getLong(MediaMetadata.METADATA_KEY_DURATION),position=p.getPosition();if(p.getState()==PlaybackState.STATE_PLAYING)position+=(long)((SystemClock.elapsedRealtime()-p.getLastPositionUpdateTime())*p.getPlaybackSpeed());progress.fraction=duration>0?Math.max(0,Math.min(1,position/(float)duration)):0;progress.invalidate();}
  }
  static final class Progress extends View {final Paint p=new Paint(3);float fraction;Progress(Context c){super(c);setFocusable(false);}protected void onDraw(Canvas c){float w=getWidth(),h=getHeight();p.setColor(0x55ffffff);c.drawRoundRect(0,0,w,h,h/2,h/2,p);p.setColor(0xffecf6ff);c.drawRoundRect(0,0,w*fraction,h,h/2,h/2,p);}}
  static final class Button extends View{final int kind;boolean playing;final Paint p=new Paint(3);Button(Context c,int k){super(c);kind=k;setId(View.generateViewId());setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription(k==0?"Previous track":k==2?"Next track":"Play");setOnFocusChangeListener((v,f)->invalidate());}
    @Override protected void onDraw(Canvas c){float w=getWidth(),h=getHeight(),r=Math.min(w,h)*.46f;c.save();c.translate(w/2,h/2);p.setStyle(Paint.Style.FILL);p.setColor(isFocused()?0x75ffffff:kind==1?0x39ffffff:0x14ffffff);c.drawCircle(0,0,r,p);if(isFocused()){p.setStyle(Paint.Style.STROKE);p.setColor(0xfff5fbff);p.setStrokeWidth(Math.max(1,w*.035f));c.drawCircle(0,0,r,p);}p.setStyle(Paint.Style.FILL);p.setColor(0xfff7fbff);c.scale(w/50,h/50);if(kind==1){if(playing){c.drawRoundRect(-9,-13,-3,13,2,2,p);c.drawRoundRect(3,-13,9,13,2,2,p);}else{Path a=new Path();a.moveTo(-9,-14);a.lineTo(13,0);a.lineTo(-9,14);a.close();c.drawPath(a,p);}}else{float d=kind==0?-1:1;c.scale(d,1);Path a=new Path();a.moveTo(-10,-10);a.lineTo(5,0);a.lineTo(-10,10);a.close();c.drawPath(a,p);Path b=new Path();b.moveTo(1,-10);b.lineTo(16,0);b.lineTo(1,10);b.close();c.drawPath(b,p);}c.restore();}
  }
}
