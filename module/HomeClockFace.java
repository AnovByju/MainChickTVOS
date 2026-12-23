package com.ansub.tvhome;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.*;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import java.text.SimpleDateFormat;
import java.util.*;

/** Left-aligned Standby-inspired date and refracted clock. */
final class HomeClockFace extends View {
  final Activity host;
  final GlassClock.DigitLine line=new GlassClock.DigitLine();
  final RectF box=line.bounds, sample=new RectF();
  final int[] pos=new int[2];
  final Paint datePaint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.SUBPIXEL_TEXT_FLAG);

  final Handler timer=new Handler(Looper.getMainLooper());
  String time="", date="", format="";
  long minute=Long.MIN_VALUE;
  int style=-1;
  final SharedPreferences.OnSharedPreferenceChangeListener styleListener=(sp,key)->{if(GlassClock.STYLE_PREF.equals(key)||GlassClock.HOME_SIZE_PREF.equals(key)||"clock".equals(key))refresh();};
  float unit=-1, dateBaseline;
  final Runnable tick=new Runnable(){
    public void run(){
      if(!isAttachedToWindow())return;
      refresh();
      timer.postDelayed(this,Math.max(500,60000-System.currentTimeMillis()%60000));
    }
  };
  HomeClockFace(Activity a){
    super(a);host=a;setFocusable(false);setClickable(false);
    setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_YES);
    datePaint.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
    datePaint.setColor(0xfff8fcff);
    datePaint.setTextAlign(Paint.Align.LEFT);
  }
  @Override protected void onAttachedToWindow(){super.onAttachedToWindow();host.getSharedPreferences("config",0).registerOnSharedPreferenceChangeListener(styleListener);timer.removeCallbacks(tick);timer.post(tick);}
  @Override protected void onDetachedFromWindow(){timer.removeCallbacks(tick);host.getSharedPreferences("config",0).unregisterOnSharedPreferenceChangeListener(styleListener);super.onDetachedFromWindow();}
  @Override protected void onWindowVisibilityChanged(int v){
    super.onWindowVisibilityChanged(v);timer.removeCallbacks(tick);
    if(v==VISIBLE&&isAttachedToWindow())timer.post(tick);
  }
  private void refresh(){
    if(updateText())invalidate();
    resizeClock();
  }
  private void resizeClock(){
    float u=host.getResources().getDisplayMetrics().widthPixels/1920f*GlassClock.getHomeSize(host)/100f;
    int width=Math.round(330*u),height=Math.round(144*u);
    ViewGroup.LayoutParams lp=getLayoutParams();
    if(lp!=null&&(lp.width!=width||lp.height!=height)){lp.width=width;lp.height=height;setLayoutParams(lp);}
    if(getParent() instanceof View){
      View parent=(View)getParent();ViewGroup.LayoutParams pp=parent.getLayoutParams();
      if(pp!=null&&pp.height!=height){pp.height=height;parent.setLayoutParams(pp);}
    }
  }
  private boolean updateText(){
    final long now=System.currentTimeMillis(), m=now/60000;
    final String pref=host.getSharedPreferences("config",0).getString("clock","24");
    final float u=host.getResources().getDisplayMetrics().widthPixels/1920f*GlassClock.getHomeSize(host)/100f;
    final int newStyle=GlassClock.getStyle(host);
    if(minute==m&&pref.equals(format)&&unit==u&&style==newStyle)return false;
    final Date instant=new Date(now);
    final String nextTime=new SimpleDateFormat("12".equals(pref)?"h:mm a":"HH:mm",Locale.getDefault()).format(instant);
    final String nextDate=new SimpleDateFormat("EEE MMM d",Locale.getDefault()).format(instant);
    if(!nextTime.equals(time)||u!=unit||style!=newStyle)line.update(nextTime,76*u,newStyle);
    if(u!=unit){
      datePaint.setTextSize(25*u);
      dateBaseline=24*u-datePaint.ascent()*.20f;
      datePaint.setShadowLayer(Math.max(1,3*u),0,Math.max(1,u),0xaa14263a);
    }
    time=nextTime;date=nextDate;format=pref;minute=m;unit=u;style=newStyle;
    setContentDescription(date+", "+time);
    return true;
  }
  @Override protected void onDraw(Canvas c){
    updateText(); // no path / formatter allocations between minute, size and preference changes
    final float u=unit;
    if(u<=0||getHeight()<=0||getWidth()<=0||box.isEmpty())return;
    final float left=3*u;

    c.drawText(date,left,dateBaseline,datePaint);
    final float maxTimeHeight=Math.max(1,getHeight()-42*u);
    final float z=Math.min(1,Math.min((getWidth()-6*u)/Math.max(1,box.width()),maxTimeHeight/Math.max(1,box.height())));
    if(z<=0)return;
    final float x=left-box.left*z;
    final float y=38*u+(maxTimeHeight-box.height()*z)/2f-box.top*z;
    c.save();c.translate(x,y);c.scale(z,z);
    Bitmap b=HomeGlass.clockBackdrop(host);RectF target=null;
    if(b!=null&&!b.isRecycled()){
      getLocationOnScreen(pos);View decor=host.getWindow().getDecorView();
      sample.set((-pos[0]-x)/z,(-pos[1]-y)/z,(decor.getWidth()-pos[0]-x)/z,(decor.getHeight()-pos[1]-y)/z);
      sample.offset(5*u,4*u);target=sample;
    }
    line.draw(c,Math.max(1,u*1.7f),b,target);
    c.restore();
    if(line.animating()&&isShown())postInvalidateOnAnimation();
  }
}
