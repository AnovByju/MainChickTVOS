package com.ansub.tvhome;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.WeakHashMap;

/** A single lightweight transform on the currently focused app/video card. */
final class FocusBounce {
  static final long PERIOD_MS=1150;
  static final float HEIGHT_FRACTION=.024f;
  private static final WeakHashMap<Activity,FocusBounce> HOSTS=new WeakHashMap<>();
  static boolean enabled(Context c){return c.getSharedPreferences("selection_motion",0).getBoolean("bounce",true);}
  static void setEnabled(Activity a,boolean enabled){
    a.getSharedPreferences("selection_motion",0).edit().putBoolean("bounce",enabled).apply();
    FocusBounce b=HOSTS.get(a);if(b!=null)b.sync();
  }
  static void install(Activity a,Collection<View> tiles){
    destroy(a);FocusBounce b=new FocusBounce(a,tiles);HOSTS.put(a,b);b.sync();
  }
  static void resume(Activity a){FocusBounce b=HOSTS.get(a);if(b!=null){b.paused=false;b.sync();}}
  static void pause(Activity a){FocusBounce b=HOSTS.get(a);if(b!=null){b.paused=true;b.stop();}}
  static void destroy(Activity a){FocusBounce b=HOSTS.remove(a);if(b!=null)b.dispose();}

  private final Activity host;
  private final View root;
  private final ArrayList<View> cards;
  private final ViewTreeObserver.OnGlobalFocusChangeListener focus=(old,next)->sync();
  private final ViewTreeObserver.OnWindowFocusChangeListener window=hasFocus->{if(hasFocus)sync();else stop();};
  private final View.OnAttachStateChangeListener attach=new View.OnAttachStateChangeListener(){
    public void onViewAttachedToWindow(View v){sync();}
    public void onViewDetachedFromWindow(View v){stop();}
  };
  private View target;
  private ValueAnimator motion;
  private float baseY;
  private boolean paused,disposed;
  private FocusBounce(Activity host,Collection<View> tiles){
    this.host=host;root=host.getWindow().getDecorView();cards=new ArrayList<>(tiles);
    root.getViewTreeObserver().addOnGlobalFocusChangeListener(focus);
    root.getViewTreeObserver().addOnWindowFocusChangeListener(window);
    root.addOnAttachStateChangeListener(attach);
  }
  static float offset(float phase,float height){
    float wave=(float)Math.sin(Math.PI*phase);
    return -height*HEIGHT_FRACTION*wave*wave;
  }
  private void sync(){
    View next=host.getCurrentFocus();
    if(disposed||paused||!host.hasWindowFocus()||!enabled(host)||next==null||!cards.contains(next)||!next.isShown()||!next.isAttachedToWindow()||!ValueAnimator.areAnimatorsEnabled()){
      stop();return;
    }
    if(next==target&&motion!=null)return;
    stop();target=next;baseY=next.getTranslationY();
    motion=ValueAnimator.ofFloat(0f,1f);
    motion.setDuration(PERIOD_MS);motion.setInterpolator(new LinearInterpolator());motion.setRepeatCount(ValueAnimator.INFINITE);
    motion.addUpdateListener(a->{
      if(target!=next||!next.isFocused()||!next.isAttachedToWindow()||!next.isShown()||!host.hasWindowFocus()){stop();return;}
      next.setTranslationY(baseY+offset((float)a.getAnimatedValue(),next.getHeight()));
    });
    motion.start();
  }
  private void stop(){
    if(motion!=null){motion.removeAllUpdateListeners();motion.cancel();motion=null;}
    if(target!=null){target.setTranslationY(baseY);target=null;}
  }
  private void dispose(){
    disposed=true;stop();ViewTreeObserver observer=root.getViewTreeObserver();
    if(observer.isAlive()){observer.removeOnGlobalFocusChangeListener(focus);observer.removeOnWindowFocusChangeListener(window);}
    root.removeOnAttachStateChangeListener(attach);cards.clear();
  }
}