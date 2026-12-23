package com.ansub.tvhome;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.view.animation.DecelerateInterpolator;
import android.widget.*;

/** Shared clock style chooser. Open from Standby's long-press action. */
final class ClockStylePicker {
  static void show(Activity host){
    if(host==null||host.isFinishing())return;
    Dialog dialog=new Dialog(host);dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);dialog.setCancelable(false);
    FrameLayout root=new FrameLayout(host);root.setBackgroundColor(0x29000000);
    FrameLayout panel=new FrameLayout(host);panel.setClickable(true);panel.setClipChildren(true);
    float u=host.getResources().getDisplayMetrics().widthPixels/1920f;
    root.addView(panel,new FrameLayout.LayoutParams(px(920,u),px(422,u),Gravity.CENTER));HomeGlass.applyPane(host,panel,42);
    TextView heading=label(host,"Clock font",38,u);place(panel,heading,35,22,850,58,u);
    TextView description=label(host,"Home and Standby use the same style",22,u);description.setTextColor(0xffd4dbe2);place(panel,description,37,81,840,42,u);
    boolean[] closing={false};
    Runnable close=()->{if(closing[0])return;closing[0]=true;panel.animate().cancel();panel.animate().alpha(0).scaleX(.97f).scaleY(.97f).setDuration(140).withEndAction(dialog::dismiss).start();};
    root.setOnClickListener(v->close.run());
    final int selected=GlassClock.getStyle(host);Sample[] rows=new Sample[3];
    for(int i=0;i<rows.length;i++){
      final int style=i;Sample row=new Sample(host,style,selected==style,u);row.setId(View.generateViewId());rows[i]=row;
      place(panel,row,34+i*286,135,270,245,u);row.setOnClickListener(v->{GlassClock.setStyle(host,style);close.run();});
    }
    for(int i=0;i<rows.length;i++){if(i>0)rows[i].setNextFocusLeftId(rows[i-1].getId());if(i+1<rows.length)rows[i].setNextFocusRightId(rows[i+1].getId());}
    dialog.setContentView(root);dialog.setOnKeyListener((d,k,e)->{if(k==KeyEvent.KEYCODE_BACK){if(e.getAction()==KeyEvent.ACTION_UP)close.run();return true;}return closing[0];});
    Window w=dialog.getWindow();if(w==null)return;w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    panel.setAlpha(0);panel.setScaleX(.96f);panel.setScaleY(.96f);dialog.show();UiSound.attach(dialog);w.setLayout(-1,-1);rows[selected].requestFocus();panel.animate().alpha(1).scaleX(1).scaleY(1).setDuration(180).setInterpolator(new DecelerateInterpolator()).start();
  }
  private static int px(float n,float scale){return Math.max(1,Math.round(n*scale));}
  private static TextView label(Context c,String text,int size,float u){TextView v=new TextView(c);v.setText(text);v.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(size,u));v.setTextColor(Color.WHITE);v.setGravity(Gravity.CENTER_VERTICAL);v.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));v.setIncludeFontPadding(false);return v;}
  private static void place(FrameLayout parent,View v,int x,int y,int w,int h,float u){FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(px(w,u),px(h,u));p.leftMargin=px(x,u);p.topMargin=px(y,u);parent.addView(v,p);}
  private static final class Sample extends View {
    final int style;final boolean selected;final float u;final Paint p=new Paint(3);final GlassClock.DigitLine digits=new GlassClock.DigitLine();
    Sample(Context c,int s,boolean selected,float scale){super(c);style=s;this.selected=selected;u=scale;setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription(GlassClock.STYLE_LABELS[s]+(selected?", selected":""));setOnFocusChangeListener((v,f)->invalidate());}
    protected void onDraw(Canvas c){float w=getWidth(),h=getHeight(),rad=28*u;RectF b=new RectF(2*u,2*u,w-2*u,h-2*u);
      p.setStyle(Paint.Style.FILL);p.setShader(new LinearGradient(0,0,0,h,new int[]{isFocused()?0x58ffffff:0x32ffffff,0x1dffffff,0x30ffffff},null,Shader.TileMode.CLAMP));c.drawRoundRect(b,rad,rad,p);p.setShader(null);p.setColor(isFocused()?0xfffafafa:0x6dffffff);p.setStrokeWidth((isFocused()?3:1.4f)*u);p.setStyle(Paint.Style.STROKE);c.drawRoundRect(b,rad,rad,p);p.setStyle(Paint.Style.FILL);
      digits.update("12:45",65*u,style);float k=Math.min(1,(w-24*u)/Math.max(1,digits.bounds.width()));c.save();c.translate((w-digits.bounds.width()*k)/2-digits.bounds.left*k,h*.45f-digits.bounds.centerY()*k);c.scale(k,k);digits.draw(c,1.2f*u,null,null);c.restore();
      p.setColor(0xfffafafa);p.setTypeface(Typeface.create("sans-serif-medium",0));p.setTextAlign(Paint.Align.CENTER);p.setTextSize(27*u);c.drawText(GlassClock.STYLE_LABELS[style],w/2,h*.78f,p);
      p.setTextSize(18*u);p.setColor(selected?0xff8de3b0:0xffd2d7df);c.drawText(selected?"✓ Selected":"Choose",w/2,h*.9f,p);
    }
  }
}
