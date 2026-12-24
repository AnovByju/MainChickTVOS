package com.ansub.tvhome;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.lang.reflect.Method;
import java.util.Arrays;

/** Glass menu for long-press actions. All actions remain the original launcher's Pick callback. */
public final class AppPopup {
    private AppPopup() {}

    public static void show(Activity host, View anchor, String[] actions, Object pick) {
        if(host==null || anchor==null || actions==null || actions.length==0 || pick==null || host.isFinishing()) return;
        try {
            Method at = Class.forName(host.getClass().getName()+"$Pick").getDeclaredMethod("at", int.class);
            at.setAccessible(true);
            boolean favorites=FavoritesActivity.KEY.equals(anchor.getTag());
            String[] menuActions=actions;
            if(favorites){menuActions=Arrays.copyOf(actions,actions.length+1);menuActions[actions.length]="Edit App Logo";}
            new Menu(host,anchor,menuActions,pick,at,actions.length,favorites).open();
        } catch(Exception error) {
            // Keep original functionality should the decorative menu be unavailable.
            android.util.Log.w("AppPopup","Glass app menu unavailable",error);
            try {
                Class<?> iface=Class.forName(host.getClass().getName()+"$Pick");
                Method old=host.getClass().getDeclaredMethod("dropdown",View.class,String[].class,iface);
                old.setAccessible(true);
                old.invoke(host,anchor,actions,pick);
            } catch(Exception fallback) {
                android.util.Log.e("AppPopup","Cannot open app menu",fallback);
                Toast.makeText(host,"App options unavailable",Toast.LENGTH_SHORT).show();
            }
        }
    }

    private static final class Menu {
        final Activity host;
        final View anchor;
        final String[] actions;
        final Object pick;
        final Method at;
        final int originalCount;
        final boolean favorites;
        final Dialog dialog;
        final FrameLayout shell;
        final LinearLayout pane;
        final TextView[] rows;
        final float unit;
        final long openedAt=SystemClock.uptimeMillis();
        ValueAnimator motion;
        double phase=-.48,velocity;
        float frost;
        boolean closing,dismissed;
        int chosen=-1;

        Menu(Activity a,View tile,String[] options,Object callback,Method invoke,int count,boolean extraLogo) {
            host=a;anchor=tile;actions=options;pick=callback;at=invoke;originalCount=count;favorites=extraLogo;
            unit=a.getResources().getDisplayMetrics().widthPixels/1920f;
            dialog=new Dialog(a);
            dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            shell=new FrameLayout(a);
            shell.setClipChildren(false);
            shell.setClipToPadding(false);
            shell.setOnClickListener(v->close(-1));
            pane=new LinearLayout(a);
            pane.setOrientation(LinearLayout.VERTICAL);
            pane.setClickable(true);
            pane.setFocusable(false);
            pane.setPadding(px(10),px(10),px(10),px(10));
            pane.setClipChildren(false);
            rows=new TextView[actions.length];
        }

        int px(float n){return Math.round(n*unit);}

        void open() throws Exception {
            Window w=dialog.getWindow();
            if(w==null) throw new IllegalStateException("Window unavailable");
            int screenW=host.getResources().getDisplayMetrics().widthPixels;
            int screenH=host.getResources().getDisplayMetrics().heightPixels;
            View decor=host.getWindow().getDecorView();
            if(decor.getWidth()>0)screenW=decor.getWidth();
            if(decor.getHeight()>0)screenH=decor.getHeight();
            int width=Math.max(px(350),Math.round(anchor.getWidth()*anchor.getScaleX()));
            Paint measure=new Paint(Paint.ANTI_ALIAS_FLAG);measure.setTextSize(px(27));measure.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
            String[] labels=new String[actions.length];
            Method translator=null;
            try{translator=Class.forName(host.getClass().getName().replace("MainActivity","Strings")).getDeclaredMethod("t",String.class);translator.setAccessible(true);}catch(Exception ignored){}
            for(int i=0;i<actions.length;i++){
                labels[i]=actions[i];
                if(translator!=null)try{Object t=translator.invoke(null,actions[i]);if(t instanceof String)labels[i]=(String)t;}catch(Exception ignored){}
                width=Math.max(width,Math.round(measure.measureText(labels[i]))+px(72));
            }
            width=Math.min(screenW-px(40),width);
            int gap=px(3), rowHeight=Math.min(px(66),Math.max(px(34),(screenH-px(62)-gap*(actions.length-1))/actions.length));
            int height=px(20)+rowHeight*actions.length+gap*(actions.length-1);
            int[] pos=new int[2];anchor.getLocationOnScreen(pos);
            int anchorW=Math.round(anchor.getWidth()*anchor.getScaleX()),anchorH=Math.round(anchor.getHeight()*anchor.getScaleY());
            int min=px(20),offset=px(16);
            int left=Math.max(min,Math.min(screenW-width-min,pos[0]+(anchorW-width)/2));
            boolean above=pos[1]+anchorH+offset+height>screenH-min;
            int top=above?pos[1]-height-offset:pos[1]+anchorH+offset;
            top=Math.max(min,Math.min(screenH-height-min,top));
            FrameLayout.LayoutParams pp=new FrameLayout.LayoutParams(width,height);
            pp.leftMargin=left;pp.topMargin=top;
            shell.addView(pane,pp);
            HomeGlass.applyPane(host,pane,32);
            pane.setPivotX(Math.max(0,Math.min(width,pos[0]+anchorW*.5f-left)));
            pane.setPivotY(above?height:0);
            for(int i=0;i<actions.length;i++){
                final int index=i;
                TextView row=new TextView(host);
                row.setText(labels[i]);
                row.setContentDescription(labels[i]);
                row.setId(View.generateViewId());
                row.setTextSize(TypedValue.COMPLEX_UNIT_PX,px(27));
                row.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(px(20),0,px(20),0);
                row.setSingleLine(true);row.setEllipsize(TextUtils.TruncateAt.END);
                row.setFocusable(true);row.setFocusableInTouchMode(true);row.setClickable(true);
                row.setOnClickListener(v->close(index));
                row.setOnFocusChangeListener((v,focused)->style(row,actions[index],focused));
                style(row,actions[i],false);
                LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,rowHeight);
                if(i>0)rp.topMargin=gap;
                pane.addView(row,rp);rows[i]=row;
            }
            for(int i=0;i<rows.length;i++) {
                TextView row=rows[i];
                row.setNextFocusUpId(rows[Math.max(0,i-1)].getId());
                row.setNextFocusDownId(rows[Math.min(rows.length-1,i+1)].getId());
                row.setNextFocusLeftId(row.getId());row.setNextFocusRightId(row.getId());
            }
            dialog.setContentView(shell);
            dialog.setOnKeyListener((d,key,event)->{
                if(key==KeyEvent.KEYCODE_BACK || key==KeyEvent.KEYCODE_ESCAPE){
                    if(event.getAction()==KeyEvent.ACTION_UP)close(-1);
                    return true;
                }
                // Ignore the same physical OK press that opened the menu.
                if((key==KeyEvent.KEYCODE_DPAD_CENTER||key==KeyEvent.KEYCODE_ENTER||key==KeyEvent.KEYCODE_NUMPAD_ENTER)&&event.getDownTime()<=openedAt) return true;
                return closing;
            });
            dialog.setOnDismissListener(d->{
                dismissed=true;
                if(motion!=null){motion.cancel();motion=null;}
                if(chosen<0 && anchor.isAttachedToWindow())anchor.post(()->{if(!host.isFinishing()&&host.hasWindowFocus())anchor.requestFocus();});
            });
            w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
            w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
            w.setWindowAnimations(0);
            w.setGravity(Gravity.TOP|Gravity.LEFT);
            w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
            presentMotion();
            try{
                dialog.show();UiSound.attach(dialog);
                w.setLayout(-1,-1);
                rows[0].requestFocus();
                animate(true,null);
            }catch(RuntimeException error){dialog.dismiss();throw error;}
        }

        void style(TextView row,String label,boolean focused){
            boolean remove="Uninstall".equals(label);
            row.setTextColor(remove&&!focused?0xffffa6a5:0xfff9faff);
            GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                focused?new int[]{0x6cffffff,0x46ffffff}:new int[]{0x00ffffff,0x00ffffff});
            bg.setCornerRadius(px(20));
            if(focused)bg.setStroke(Math.max(1,px(2)),0xeaf8ffff);
            row.setBackground(bg);
        }

        void presentMotion(){
            float scale=(float)(.94+.06*GlassControlCenter.clamp(phase,-.48,1.1));
            pane.setScaleX(scale);pane.setScaleY(scale);
            pane.setAlpha((float)(.80+.20*GlassControlCenter.clamp(phase,0,1)));
            shell.setBackgroundColor(Color.argb(Math.round(33*frost),0,0,0));
        }

        void animate(boolean opening,Runnable after){
            if(motion!=null){motion.cancel();motion=null;}
            if(Build.VERSION.SDK_INT>=26&&!ValueAnimator.areAnimatorsEnabled()){
                phase=opening?1:-.48;velocity=0;frost=opening?1:0;presentMotion();
                if(!opening){dialog.dismiss();if(after!=null)after.run();}
                return;
            }
            final double from=phase,v=velocity;
            final float before=frost;
            motion=ValueAnimator.ofFloat(0,1);
            motion.setDuration(opening?180:140);
            motion.setInterpolator(new LinearInterpolator());
            motion.addUpdateListener(anim->{
                if(dismissed)return;
                float u=anim.getAnimatedFraction();
                double[] sv=GlassControlCenter.spring(from,v,opening,u*.300);
                phase=sv[0];velocity=sv[1];float raw=u*u*(3-2*u);
                frost=before+((opening?1:0)-before)*raw;
                presentMotion();
            });
            motion.addListener(new AnimatorListenerAdapter(){
                boolean cancelled;
                @Override public void onAnimationCancel(Animator a){cancelled=true;}
                @Override public void onAnimationEnd(Animator a){
                    if(cancelled||dismissed)return;
                    phase=opening?1:-.48;velocity=0;frost=opening?1:0;presentMotion();
                    if(!opening){pane.setVisibility(View.INVISIBLE);dialog.dismiss();if(after!=null)after.run();}
                }
            });
            motion.start();
        }

        void close(int index){
            if(closing||dismissed)return;
            closing=true;chosen=index;
            animate(false,index<0?null:()->{
                if(host.isFinishing())return;
                try{if(favorites&&index==originalCount)FavoritesActivity.showLogoEditor(host);else if(index<originalCount)at.invoke(pick,index);}
                catch(Exception e){android.util.Log.e("AppPopup","App option failed",e);Toast.makeText(host,"App action unavailable",Toast.LENGTH_SHORT).show();}
            });
        }
    }
}
