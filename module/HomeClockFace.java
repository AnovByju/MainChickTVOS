package com.ansub.tvhome;
import android.app.Activity;
import android.graphics.*;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.*;

final class HomeClockFace extends View {
  final Activity host; final Path path=new Path();final RectF box=new RectF();final int[] pos=new int[2];final Handler timer=new Handler(Looper.getMainLooper());
  final Runnable tick=new Runnable(){public void run(){invalidate();timer.postDelayed(this,Math.max(500,60000-System.currentTimeMillis()%60000));}};
  HomeClockFace(Activity a){super(a);host=a;setFocusable(false);setClickable(false);setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_YES);}
  @Override protected void onAttachedToWindow(){super.onAttachedToWindow();timer.post(tick);}
  @Override protected void onDetachedFromWindow(){timer.removeCallbacks(tick);super.onDetachedFromWindow();}
  @Override protected void onDraw(Canvas c){float u=host.getResources().getDisplayMetrics().widthPixels/1920f;String pref=host.getSharedPreferences("config",0).getString("clock","24");String time=new SimpleDateFormat("12".equals(pref)?"h:mm a":"HH:mm",Locale.getDefault()).format(new Date());if(!time.contentEquals(getContentDescription()==null?"":getContentDescription()))setContentDescription(time);GlassClock.glyphPath(time,76*u,path,box);float z=Math.min(1,(getWidth()-6*u)/Math.max(1,box.width()));if(z<=0)return;float x=3*u-box.left*z,y=getHeight()/2f-(box.top+box.height()/2)*z;c.save();c.translate(x,y);c.scale(z,z);Bitmap b=HomeGlass.clockBackdrop(host);RectF sample=null;if(b!=null&&!b.isRecycled()){getLocationOnScreen(pos);View d=host.getWindow().getDecorView();sample=new RectF((-pos[0]-x)/z,(-pos[1]-y)/z,(d.getWidth()-pos[0]-x)/z,(d.getHeight()-pos[1]-y)/z);sample.offset(5*u,4*u);}GlassClock.drawGlass(c,path,box,Math.max(1,u*1.7f),b,sample);c.restore();}
}
