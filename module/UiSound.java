package com.ansub.tvhome;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetFileDescriptor;
import android.graphics.Rect;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.os.Build;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.ViewParent;
import android.widget.AdapterView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.WeakHashMap;

/** Original, quiet one-shot UI sounds, restricted to the launcher's own windows. */
public final class UiSound {
    private UiSound() {}
    private static final WeakHashMap<Activity, Player> PLAYERS=new WeakHashMap<>();

    public static void resume(Activity host) {
        if(host==null)return;
        Player p=PLAYERS.get(host);
        if(p==null){p=new Player(host.getApplicationContext());PLAYERS.put(host,p);}
        p.active=true;
        p.prepare();
        bind(host.getWindow(),p);
    }

    public static void attach(Dialog dialog) {
        if(dialog==null || dialog.getWindow()==null)return;
        try {
            Activity host=dialog.getOwnerActivity();
            Context c=dialog.getContext();
            while(host==null && c!=null){
                if(c instanceof Activity){host=(Activity)c;break;}
                if(!(c instanceof ContextWrapper))break;
                Context next=((ContextWrapper)c).getBaseContext();
                if(c==next)break;
                c=next;
            }
            Player p=PLAYERS.get(host);
            if(p!=null && p.active){
                Window.Callback callback=host.getWindow().getCallback();
                if(callback!=null && Proxy.isProxyClass(callback.getClass())){
                    InvocationHandler handler=Proxy.getInvocationHandler(callback);
                    if(handler instanceof Binding)((Binding)handler).confirmLongPress();
                }
                bind(dialog.getWindow(),p);
            }
        } catch(RuntimeException e){android.util.Log.d("UiSound","Dialog sound unavailable",e);}
    }

    /** Called only after the launcher successfully dispatches an app's launch intent. */
    public static void launch(Activity host){
        Player p=PLAYERS.get(host);if(p!=null)p.playLaunch();
    }

    public static void pause(Activity host){
        Player p=PLAYERS.get(host);if(p!=null)p.active=false;
    }

    public static void destroy(Activity host){
        Player p=PLAYERS.remove(host);if(p!=null)p.release();
    }

    private static void bind(Window window,Player p) {
        try {
            if(window==null)return;
            Window.Callback original=window.getCallback();
            if(original==null)return;
            if(Proxy.isProxyClass(original.getClass())&&Proxy.getInvocationHandler(original) instanceof Binding)return;
            Binding b=new Binding(window.getDecorView(),p,original);
            Window.Callback proxy=(Window.Callback)Proxy.newProxyInstance(Window.Callback.class.getClassLoader(),
                new Class<?>[]{Window.Callback.class},b);
            window.setCallback(proxy);
            b.installFocusListener();
        }catch(RuntimeException e){android.util.Log.d("UiSound","Window binding unavailable",e);}
    }

    private static final class Player {
        final Context app;
        final AudioManager audio;
        SoundPool pool;
        int focusId,clickId,launchId;
        volatile boolean focusReady,clickReady,launchReady;
        boolean active,failed;
        long lastSound,lastClick,lastLaunch;
        Player(Context app){this.app=app;audio=(AudioManager)app.getSystemService(Context.AUDIO_SERVICE);}
        void prepare(){
            if(pool!=null||failed)return;
            try {
                AudioAttributes attrs=new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).setFlags(AudioAttributes.FLAG_LOW_LATENCY).build();
                pool=new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(attrs).build();
                pool.setOnLoadCompleteListener((sp,id,status)->{
                    if(sp!=pool||status!=0)return;
                    if(id==focusId)focusReady=true;
                    if(id==clickId)clickReady=true;
                    if(id==launchId)launchReady=true;
                    if(focusReady&&clickReady&&launchReady)android.util.Log.i("UiSound","UI sounds loaded");
                });
                try(AssetFileDescriptor f=app.getAssets().openFd("ui-sounds/focus.wav")){focusId=pool.load(f,1);}
                try(AssetFileDescriptor f=app.getAssets().openFd("ui-sounds/click.wav")){clickId=pool.load(f,1);}
                try(AssetFileDescriptor f=app.getAssets().openFd("ui-sounds/launch.wav")){launchId=pool.load(f,1);}catch(Exception e){android.util.Log.w("UiSound","Launch sound unavailable",e);}
            }catch(Exception e){failed=true;release();android.util.Log.w("UiSound","UI sound assets unavailable",e);}
        }
        boolean allowed(){
            if(!active||pool==null||audio==null)return false;
            try {
                if(audio.getStreamVolume(AudioManager.STREAM_MUSIC)<=0||audio.getStreamVolume(AudioManager.STREAM_SYSTEM)<=0)return false;
                if(Build.VERSION.SDK_INT>=23&&(audio.isStreamMute(AudioManager.STREAM_MUSIC)||audio.isStreamMute(AudioManager.STREAM_SYSTEM)))return false;
                return true;
            }catch(RuntimeException e){return false;}
        }
        boolean clickAvailable(){return allowed()&&clickReady;}
        boolean play(boolean click){
            if(!allowed()||(click?!clickReady:!focusReady))return false;
            long now=SystemClock.uptimeMillis();
            if(click?now-lastClick<45:now-lastSound<32)return false;
            try{
                // No requestAudioFocus or stream-volume changes; music keeps playing normally.
                float level=click?.23f:.16f;
                int id=pool.play(click?clickId:focusId,level,level,click?2:1,0,1f);
                if(id==0)return false;
                lastSound=now;if(click)lastClick=now;
                return true;
            }catch(RuntimeException e){return false;}
        }
        void playLaunch(){
            // Mark even if muted, so the dispatch wrapper never emits a second generic click.
            long now=SystemClock.uptimeMillis();if(now-lastLaunch<95)return;
            lastLaunch=now;
            if(!allowed()||!launchReady)return;
            try{
                if(pool.play(launchId,.23f,.23f,3,0,1f)!=0)lastSound=now;
            }catch(RuntimeException ignored){}
        }
        void release(){
            active=false;focusReady=false;clickReady=false;launchReady=false;
            if(pool!=null){pool.release();pool=null;}
        }
    }

    private static final class Binding implements InvocationHandler {
        final View decor;
        final Player player;
        final Window.Callback original;
        long directionalAt,selectionSequence;
        boolean navigationPending;
        AdapterView<?> navigationAdapter;
        int navigationPosition=AdapterView.INVALID_POSITION;
        View pressed,touchTarget;
        AdapterView<?> pressedAdapter;
        int pressedPosition=AdapterView.INVALID_POSITION,pressedKey=-1;
        long pressedAt;
        boolean repeatLong,pressedHomeApp,touchHomeApp;
        float downX,downY;
        long downAt;
        boolean touchMoved;
        Binding(View decor,Player player,Window.Callback original){this.decor=decor;this.player=player;this.original=original;}

        void clearNavigation(){navigationPending=false;navigationAdapter=null;}
        boolean freshNavigation(){
            if(!navigationPending)return false;
            if(SystemClock.uptimeMillis()-directionalAt>125){clearNavigation();return false;}
            return decor.hasWindowFocus()&&decor.isShown();
        }
        void navigated(){
            if(!freshNavigation())return;
            clearNavigation();
            player.play(false);
        }
        void installFocusListener(){
            ViewTreeObserver watcher=decor.getViewTreeObserver();
            if(!watcher.isAlive())return;
            watcher.addOnGlobalFocusChangeListener((oldView,newView)->{
                if(oldView==null||newView==null||oldView==newView||!newView.isShown()||!newView.isEnabled())return;
                navigated();
            });
        }
        static boolean arrow(int code){
            return code==KeyEvent.KEYCODE_DPAD_UP||code==KeyEvent.KEYCODE_DPAD_DOWN||
                code==KeyEvent.KEYCODE_DPAD_LEFT||code==KeyEvent.KEYCODE_DPAD_RIGHT||
                code==KeyEvent.KEYCODE_TAB;
        }
        static boolean ok(int code){
            return code==KeyEvent.KEYCODE_DPAD_CENTER||code==KeyEvent.KEYCODE_ENTER||
                code==KeyEvent.KEYCODE_NUMPAD_ENTER||code==KeyEvent.KEYCODE_BUTTON_A||
                code==KeyEvent.KEYCODE_BUTTON_SELECT;
        }
        static boolean actionable(View v){
            if(v==null||!v.isShown()||!v.isEnabled())return false;
            if(v instanceof AdapterView)return ((AdapterView<?>)v).getOnItemClickListener()!=null;
            return v.isClickable()||v.isLongClickable()||v.hasOnClickListeners();
        }
        AdapterView<?> selectedAdapter(){
            View view=decor.findFocus();
            while(view!=null){
                if(view instanceof AdapterView)return (AdapterView<?>)view;
                ViewParent parent=view.getParent();
                view=parent instanceof View?(View)parent:null;
            }
            return null;
        }
        void watchAdapter(AdapterView<?> adapter){
            AdapterView.OnItemSelectedListener previous=adapter.getOnItemSelectedListener();
            if(previous instanceof SelectionListener && ((SelectionListener)previous).binding==this)return;
            adapter.setOnItemSelectedListener(new SelectionListener(this,previous));
        }
        void beginNavigation(){
            directionalAt=SystemClock.uptimeMillis();++selectionSequence;
            navigationPending=true;
            navigationAdapter=selectedAdapter();
            navigationPosition=navigationAdapter==null?AdapterView.INVALID_POSITION:navigationAdapter.getSelectedItemPosition();
            if(navigationAdapter!=null)watchAdapter(navigationAdapter);
        }
        void checkSelection(){
            AdapterView<?> adapter=navigationAdapter;
            if(adapter==null||!freshNavigation()||adapter!=selectedAdapter()||!adapter.isShown())return;
            int position=adapter.getSelectedItemPosition();
            if(position!=navigationPosition&&position!=AdapterView.INVALID_POSITION)navigated();
        }
        static final class SelectionListener implements AdapterView.OnItemSelectedListener {
            final Binding binding;
            final AdapterView.OnItemSelectedListener original;
            SelectionListener(Binding binding,AdapterView.OnItemSelectedListener original){this.binding=binding;this.original=original;}
            @Override public void onItemSelected(AdapterView<?> parent,View view,int position,long id){
                if(parent==binding.navigationAdapter)binding.checkSelection();
                if(original!=null)original.onItemSelected(parent,view,position,id);
            }
            @Override public void onNothingSelected(AdapterView<?> parent){
                if(original!=null)original.onNothingSelected(parent);
            }
        }

        boolean isHomeApp(View v){
            // Our MainActivity gives app tiles the package tag from its rowApps list.
            // Do not classify settings, dialogs, network, inputs or an add tile as a launch.
            if(!(original instanceof Activity)||v==null)return false;
            try {
                Field field=original.getClass().getDeclaredField("rowApps");
                field.setAccessible(true);Object value=field.get(original);
                if(!(value instanceof java.util.List))return false;
                java.util.List<?> apps=(java.util.List<?>)value;
                for(View item=v;item!=null;){
                    Object tag=item.getTag();
                    if(tag instanceof String&&apps.contains(tag))return true;
                    if(item==decor)break;
                    ViewParent parent=item.getParent();item=parent instanceof View?(View)parent:null;
                }
            }catch(Exception ignored){}
            return false;
        }
        void resetPressed(){
            pressed=null;pressedAdapter=null;pressedPosition=AdapterView.INVALID_POSITION;pressedKey=-1;repeatLong=false;pressedHomeApp=false;
        }
        void startKey(KeyEvent event){
            if(event.getRepeatCount()!=0){
                if(pressedKey==event.getKeyCode() && (event.isLongPress()||event.getRepeatCount()>0))repeatLong=true;
                return;
            }
            resetPressed();
            View focused=decor.findFocus();
            AdapterView<?> adapter=selectedAdapter();
            if(adapter!=null&&actionable(adapter)&&adapter.getSelectedItemPosition()!=AdapterView.INVALID_POSITION){
                pressedAdapter=adapter;pressedPosition=adapter.getSelectedItemPosition();pressed=adapter;
            }else if(actionable(focused))pressed=focused;
            if(pressed!=null){
                pressedKey=event.getKeyCode();pressedAt=event.getDownTime();pressedHomeApp=isHomeApp(pressed);
                if(player.clickAvailable())pressed.setSoundEffectsEnabled(false);
            }
        }
        void confirmLongPress(){
            // An actual popup opened from a held button, rather than a speculative initial tick.
            long now=SystemClock.uptimeMillis();
            boolean key=pressed!=null&&pressed.isLongClickable()&&(repeatLong||now-pressedAt>=ViewConfiguration.getLongPressTimeout());
            boolean touch=touchTarget!=null&&touchTarget.isLongClickable()&&!touchMoved&&now-downAt>=ViewConfiguration.getLongPressTimeout();
            if(key||touch){resetPressed();touchTarget=null;player.play(true);}
        }
        boolean keyUpCandidate(KeyEvent event){
            boolean matched=pressed!=null&&pressedKey==event.getKeyCode()&&pressedAt==event.getDownTime()&&!event.isCanceled();
            if(matched){
                if(pressedAdapter!=null)matched=selectedAdapter()==pressedAdapter &&
                    pressedPosition==pressedAdapter.getSelectedItemPosition()&&actionable(pressedAdapter);
                else matched=decor.findFocus()==pressed && actionable(pressed);
                // Long-press actions own the gesture; do not add a second click on release.
                if(matched && pressed.isLongClickable() && (repeatLong||event.getEventTime()-pressedAt>=ViewConfiguration.getLongPressTimeout()))matched=false;
            }
            if(matched&&pressedHomeApp)matched=false;
            resetPressed();
            return matched;
        }
        View target(View v,int x,int y){
            if(v==null||!v.isShown()||!v.isEnabled())return null;
            Rect bounds=new Rect();if(!v.getGlobalVisibleRect(bounds)||!bounds.contains(x,y))return null;
            if(v instanceof ViewGroup){
                ViewGroup g=(ViewGroup)v;
                for(int i=g.getChildCount()-1;i>=0;i--){View found=target(g.getChildAt(i),x,y);if(found!=null)return found;}
            }
            return actionable(v)?v:null;
        }
        boolean touch(MotionEvent e){
            int action=e.getActionMasked();
            if(action==MotionEvent.ACTION_DOWN){
                clearNavigation();resetPressed();
                downX=e.getRawX();downY=e.getRawY();downAt=e.getEventTime();touchMoved=false;
                touchTarget=target(decor,Math.round(downX),Math.round(downY));touchHomeApp=isHomeApp(touchTarget);
                if(touchTarget!=null&&player.clickAvailable())touchTarget.setSoundEffectsEnabled(false);
            }else if(action==MotionEvent.ACTION_MOVE){
                int slop=ViewConfiguration.get(decor.getContext()).getScaledTouchSlop();
                if(Math.abs(e.getRawX()-downX)>slop||Math.abs(e.getRawY()-downY)>slop)touchMoved=true;
            }else if(action==MotionEvent.ACTION_UP){
                boolean candidate=!touchMoved&&e.getEventTime()-downAt<ViewConfiguration.getLongPressTimeout()&&actionable(touchTarget)&&
                    touchTarget==target(decor,Math.round(e.getRawX()),Math.round(e.getRawY()));
                if(candidate&&touchHomeApp)candidate=false;
                touchTarget=null;
                return candidate;
            }else if(action==MotionEvent.ACTION_CANCEL||action==MotionEvent.ACTION_POINTER_DOWN){touchTarget=null;touchMoved=true;}
            return false;
        }
        @Override public Object invoke(Object proxy,Method method,Object[] args)throws Throwable {
            boolean clickCandidate=false,directionDown=false;
            if(args!=null&&args.length==1){
                try{
                    if("dispatchKeyEvent".equals(method.getName())&&args[0] instanceof KeyEvent){
                        KeyEvent e=(KeyEvent)args[0];int code=e.getKeyCode();
                        if(e.getAction()==KeyEvent.ACTION_DOWN&&arrow(code)){
                            resetPressed();beginNavigation();directionDown=true;
                        }else if(ok(code)){
                            clearNavigation();
                            if(e.getAction()==KeyEvent.ACTION_DOWN)startKey(e);
                            else if(e.getAction()==KeyEvent.ACTION_UP)clickCandidate=keyUpCandidate(e);
                        }else if(!arrow(code)&&e.getAction()==KeyEvent.ACTION_DOWN){clearNavigation();resetPressed();}
                    }else if("dispatchTouchEvent".equals(method.getName())&&args[0] instanceof MotionEvent)clickCandidate=touch((MotionEvent)args[0]);
                }catch(RuntimeException ignored){}
            }
            // The matching, uncanceled release already validated its original actionable target.
            // Start the sound before dispatch, rather than waiting for expensive app/UI work.
            if(clickCandidate)try{player.play(true);}catch(RuntimeException ignored){}
            Object result;
            try{result=method.invoke(original,args);}
            catch(InvocationTargetException e){throw e.getCause();}
            try{if(directionDown)checkSelection();}catch(RuntimeException ignored){}
            return result;
        }
    }
}