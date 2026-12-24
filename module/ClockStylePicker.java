package com.ansub.tvhome;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.view.animation.DecelerateInterpolator;
import android.widget.*;

/** Shared clock style collection and independent live Home clock size. */
final class ClockStylePicker {
  static void show(Activity host){
    if(host==null||host.isFinishing())return;
    Dialog dialog=new Dialog(host);dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);dialog.setCancelable(false);
    FrameLayout root=new FrameLayout(host);root.setBackgroundColor(0x18000000);
    FrameLayout panel=new FrameLayout(host);panel.setClickable(true);panel.setClipChildren(true);
    float u=host.getResources().getDisplayMetrics().widthPixels/1920f;
    FrameLayout.LayoutParams panelParams=new FrameLayout.LayoutParams(px(1120,u),px(788,u),Gravity.RIGHT|Gravity.CENTER_VERTICAL);panelParams.rightMargin=px(52,u);root.addView(panel,panelParams);HomeGlass.applyPane(host,panel,42);
    TextView heading=label(host,"Standby & Home appearance",38,u);place(panel,heading,36,18,1048,58,u);
    boolean[] closing={false};
    Runnable close=()->{if(closing[0])return;closing[0]=true;panel.animate().cancel();panel.animate().alpha(0).scaleX(.97f).scaleY(.97f).setDuration(140).withEndAction(dialog::dismiss).start();};
    root.setOnClickListener(v->close.run());
    Sample[] rows=new Sample[GlassClock.STYLE_LABELS.length];
    for(int i=0;i<rows.length;i++){
      final int style=i;Sample row=new Sample(host,style,u);row.setId(View.generateViewId());rows[i]=row;
      place(panel,row,34+(i%3)*352,88+(i/3)*154,334,145,u);
      row.setOnClickListener(v->{GlassClock.setStyle(host,style);for(Sample sample:rows)if(sample!=null)sample.invalidate();});
    }
    TextView colorTitle=label(host,"Home clock color",26,u);place(panel,colorTitle,35,562,265,58,u);
    final TextView[] colors=new TextView[GlassClock.COLOR_LABELS.length];
    Runnable syncColors=()->{int current=GlassClock.getColor(host);for(int i=0;i<colors.length;i++){colors[i].setSelected(i==current);buttonStyle(colors[i],u);}for(Sample sample:rows)sample.invalidate();};
    for(int i=0;i<colors.length;i++){
      final int choice=i;colors[i]=button(host,GlassClock.COLOR_LABELS[i],u,()->{GlassClock.setColor(host,choice);syncColors.run();});
      place(panel,colors[i],312+i*260,562,244,58,u);
    }
    syncColors.run();
    TextView title=label(host,"Home clock size",26,u);place(panel,title,35,634,265,58,u);
    SizeSlider slider=new SizeSlider(host,u);slider.setId(View.generateViewId());place(panel,slider,312,634,764,58,u);
    TextView formatTitle=label(host,"Time format",26,u);place(panel,formatTitle,35,706,265,58,u);
    final TextView[] modes=new TextView[2];
    Runnable syncFormat=()->{String f=host.getSharedPreferences("config",0).getString("clock","24");modes[0].setSelected("12".equals(f));modes[1].setSelected(!"12".equals(f));buttonStyle(modes[0],u);buttonStyle(modes[1],u);};
    modes[0]=button(host,"12-hour",u,()->{host.getSharedPreferences("config",0).edit().putString("clock","12").apply();syncFormat.run();});
    modes[1]=button(host,"24-hour",u,()->{host.getSharedPreferences("config",0).edit().putString("clock","24").apply();syncFormat.run();});
    place(panel,modes[0],312,706,374,58,u);place(panel,modes[1],702,706,374,58,u);syncFormat.run();
    modes[0].setNextFocusRightId(modes[1].getId());modes[1].setNextFocusLeftId(modes[0].getId());
    for(TextView mode:modes)mode.setNextFocusUpId(slider.getId());
    slider.setNextFocusUpId(colors[1].getId());slider.setNextFocusDownId(modes[0].getId());
    slider.setNextFocusLeftId(slider.getId());slider.setNextFocusRightId(slider.getId());
    for(int i=0;i<colors.length;i++){
      if(i>0)colors[i].setNextFocusLeftId(colors[i-1].getId());
      if(i<colors.length-1)colors[i].setNextFocusRightId(colors[i+1].getId());
      colors[i].setNextFocusUpId(rows[6+i].getId());colors[i].setNextFocusDownId(slider.getId());
    }
    for(int i=0;i<rows.length;i++){
      if(i%3>0)rows[i].setNextFocusLeftId(rows[i-1].getId());if(i%3<2&&i+1<rows.length)rows[i].setNextFocusRightId(rows[i+1].getId());
      if(i>=3)rows[i].setNextFocusUpId(rows[i-3].getId());if(i+3<rows.length)rows[i].setNextFocusDownId(rows[i+3].getId());else rows[i].setNextFocusDownId(colors[i%3].getId());
    }
    dialog.setContentView(root);dialog.setOnKeyListener((d,k,e)->{if(k==KeyEvent.KEYCODE_BACK){if(e.getAction()==KeyEvent.ACTION_UP)close.run();return true;}return closing[0];});
    Window w=dialog.getWindow();if(w==null)return;w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    panel.setAlpha(0);panel.setScaleX(.96f);panel.setScaleY(.96f);dialog.show();UiSound.attach(dialog);w.setLayout(-1,-1);rows[GlassClock.getStyle(host)].requestFocus();panel.animate().alpha(1).scaleX(1).scaleY(1).setDuration(180).setInterpolator(new DecelerateInterpolator()).start();
  }
  private static int px(float n,float scale){return Math.max(1,Math.round(n*scale));}
  private static TextView label(Context c,String text,int size,float u){TextView v=new TextView(c);v.setText(text);v.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(size,u));v.setTextColor(Color.WHITE);v.setGravity(Gravity.CENTER_VERTICAL);v.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));v.setIncludeFontPadding(false);return v;}
  private static void place(FrameLayout parent,View v,int x,int y,int w,int h,float u){FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(px(w,u),px(h,u));p.leftMargin=px(x,u);p.topMargin=px(y,u);parent.addView(v,p);}
  private static TextView button(Context c,String text,float u,Runnable action){TextView v=label(c,text,25,u);v.setGravity(Gravity.CENTER);v.setId(View.generateViewId());v.setFocusable(true);v.setFocusableInTouchMode(true);v.setClickable(true);v.setContentDescription(text);v.setOnClickListener(x->action.run());v.setOnFocusChangeListener((x,f)->buttonStyle(v,u));buttonStyle(v,u);return v;}
  private static void buttonStyle(TextView v,float u){GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{v.isFocused()?0x5affffff:v.isSelected()?0x4940a475:0x32ffffff,0x24ffffff});bg.setCornerRadius(px(28,u));bg.setStroke(px(v.isFocused()?3:1,u),v.isFocused()?Color.WHITE:v.isSelected()?0xff8de3b0:0x66ffffff);v.setBackground(bg);V4Edge.apply(v,28);}
  /** One focusable target: Left/Right adjust by 10%, Up/Down navigate out. */
  private static final class SizeSlider extends View{
    final float u;final Paint p=new Paint(3);
    SizeSlider(Context c,float scale){super(c);u=scale;setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setOnFocusChangeListener((v,f)->invalidate());sync();}
    void sync(){setContentDescription("Home clock size, "+GlassClock.getHomeSize(getContext())+" percent. Left or right to adjust.");invalidate();}
    void change(int value){int before=GlassClock.getHomeSize(getContext());GlassClock.setHomeSize(getContext(),value);if(before!=GlassClock.getHomeSize(getContext()))sync();}
    @Override public boolean onKeyDown(int key,KeyEvent e){if(key==KeyEvent.KEYCODE_DPAD_LEFT||key==KeyEvent.KEYCODE_DPAD_RIGHT){change(GlassClock.getHomeSize(getContext())+(key==KeyEvent.KEYCODE_DPAD_LEFT?-10:10));return true;}return super.onKeyDown(key,e);}
    @Override public boolean onKeyUp(int key,KeyEvent e){if(key==KeyEvent.KEYCODE_DPAD_LEFT||key==KeyEvent.KEYCODE_DPAD_RIGHT)return true;return super.onKeyUp(key,e);}
    @Override public boolean onTouchEvent(android.view.MotionEvent e){switch(e.getActionMasked()){case MotionEvent.ACTION_DOWN:requestFocus();case MotionEvent.ACTION_MOVE:case MotionEvent.ACTION_UP:float f=Math.max(0,Math.min(1,(e.getX()-30*u)/Math.max(1,getWidth()-160*u)));change(70+Math.round(f*8)*10);if(e.getActionMasked()==MotionEvent.ACTION_UP)performClick();return true;default:return super.onTouchEvent(e);}}
    @Override public boolean performClick(){super.performClick();return true;}
    @Override protected void onDraw(Canvas c){float w=getWidth(),h=getHeight(),x=30*u,end=w-130*u,y=h/2;RectF box=new RectF(2*u,2*u,w-2*u,h-2*u);p.setStyle(Paint.Style.FILL);p.setColor(isFocused()?0x58ffffff:0x32ffffff);c.drawRoundRect(box,h/2,h/2,p);p.setStyle(Paint.Style.STROKE);p.setColor(isFocused()?Color.WHITE:0x66ffffff);p.setStrokeWidth((isFocused()?3:1)*u);c.drawRoundRect(box,h/2,h/2,p);p.setStyle(Paint.Style.FILL);V4Edge.drawRim(c,box,h/2,u);
      float f=(GlassClock.getHomeSize(getContext())-70)/80f,knob=x+(end-x)*f;p.setColor(0x4dffffff);c.drawRoundRect(new RectF(x,y-3*u,end,y+3*u),3*u,3*u,p);p.setColor(Color.WHITE);c.drawRoundRect(new RectF(x,y-3*u,knob,y+3*u),3*u,3*u,p);c.drawCircle(knob,y,9*u,p);
      p.setTypeface(Typeface.create("sans-serif-medium",0));p.setTextSize(25*u);p.setTextAlign(Paint.Align.CENTER);c.drawText(GlassClock.getHomeSize(getContext())+"%",w-63*u,y-(p.ascent()+p.descent())/2,p);
    }
  }
  private static final class Sample extends View{
    final int style;final float u;final Paint p=new Paint(3);final GlassClock.DigitLine digits=new GlassClock.DigitLine();
    Sample(Context c,int s,float scale){super(c);style=s;u=scale;setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription(GlassClock.STYLE_LABELS[s]);setOnFocusChangeListener((v,f)->invalidate());}
    protected void onDraw(Canvas c){float w=getWidth(),h=getHeight(),rad=25*u;RectF b=new RectF(2*u,2*u,w-2*u,h-2*u);boolean selected=GlassClock.getStyle(getContext())==style;
      p.setColor(Color.WHITE);p.setStyle(Paint.Style.FILL);p.setShader(new LinearGradient(0,0,0,h,new int[]{isFocused()?0x58ffffff:0x32ffffff,0x1dffffff,0x30ffffff},null,Shader.TileMode.CLAMP));c.drawRoundRect(b,rad,rad,p);p.setShader(null);p.setColor(isFocused()?0xfffafafa:selected?0xff86d9a8:0x6dffffff);p.setStrokeWidth((isFocused()?3:1.4f)*u);p.setStyle(Paint.Style.STROKE);c.drawRoundRect(b,rad,rad,p);p.setStyle(Paint.Style.FILL);V4Edge.drawRim(c,b,rad,u);
      digits.setColor(GlassClock.getColor(getContext()));digits.update("12:45",65*u,style);float k=Math.min(1,(w-26*u)/Math.max(1,digits.bounds.width()));c.save();c.translate((w-digits.bounds.width()*k)/2-digits.bounds.left*k,h*.40f-digits.bounds.centerY()*k);c.scale(k,k);digits.draw(c,1.2f*u,null,null);c.restore();
      p.setColor(0xfffafafa);p.setTypeface(Typeface.create("sans-serif-medium",0));p.setTextAlign(Paint.Align.CENTER);p.setTextSize(22*u);c.drawText(GlassClock.STYLE_LABELS[style],w/2,h*.82f,p);
      if(selected){p.setColor(0xff8de3b0);p.setTextAlign(Paint.Align.RIGHT);p.setTextSize(22*u);c.drawText("✓",w-15*u,26*u,p);}
    }
  }
}
