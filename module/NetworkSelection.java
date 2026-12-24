package com.ansub.tvhome;

import android.Manifest;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.app.Activity;
import android.app.Dialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.List;
import java.util.Set;

/** Read-only system network/paired-device picker. Connections are made in native Settings. */
final class NetworkSelection {
  private static final String BT_CONNECT="android.permission.BLUETOOTH_CONNECT";
  private static final int REQUEST_WIFI=4201, REQUEST_BT=4202;
  private NetworkSelection(){}

  static void show(Activity host, boolean wifi, Runnable nativeSettings, View returnFocus) {
    if(host==null||host.isFinishing()||host.isDestroyed())return;
    new Panel(host,wifi,false,nativeSettings,returnFocus).show();
  }
  static void showDisplay(Activity host,Runnable nativeSettings,View returnFocus){
    if(host==null||host.isFinishing()||host.isDestroyed())return;
    new Panel(host,false,true,nativeSettings,returnFocus).show();
  }

  private enum Need { NONE, WIFI_LOCATION, WIFI_LOCATION_ON, BLUETOOTH_CONNECT }
  private static final class Entry {
    final String name, detail;
    final boolean current;
    Entry(String name,String detail,boolean current){this.name=name;this.detail=detail;this.current=current;}
  }
  private static final class Snapshot {
    String status="Unavailable", section="", note="";
    Need permission=Need.NONE;
    final List<Entry> items=new ArrayList<>();
  }
  private static boolean granted(Context c,String permission){
    return Build.VERSION.SDK_INT<23||c.checkSelfPermission(permission)==PackageManager.PERMISSION_GRANTED;
  }
  private static boolean locationEnabled(Context c){
    LocationManager manager=(LocationManager)c.getSystemService(Context.LOCATION_SERVICE);
    if(manager==null)return false;
    if(Build.VERSION.SDK_INT>=28)return manager.isLocationEnabled();
    try{return manager.isProviderEnabled(LocationManager.GPS_PROVIDER)||manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER);}
    catch(RuntimeException ignored){return false;}
  }
  private static String validSsid(String text){
    if(text==null)return "";
    if(text.length()>1&&text.startsWith("\"")&&text.endsWith("\""))text=text.substring(1,text.length()-1);
    return text.isEmpty()||"<unknown ssid>".equalsIgnoreCase(text)||"0x".equals(text)?"":text;
  }
  private static String signal(int level){
    return level>=-55?"Excellent signal":level>=-67?"Good signal":level>=-78?"Fair signal":"Weak signal";
  }
  private static Snapshot readWifi(Context context){
    Snapshot out=new Snapshot();
    out.section="Networks from Android's last scan";
    out.note="Choose a network to continue in Android Wi-Fi settings.";
    try {
      WifiManager manager=(WifiManager)context.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
      ConnectivityManager cm=(ConnectivityManager)context.getSystemService(Context.CONNECTIVITY_SERVICE);
      NetworkCapabilities caps=cm==null?null:cm.getNetworkCapabilities(cm.getActiveNetwork());
      boolean active=caps!=null&&caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI);
      boolean ethernet=caps!=null&&caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET);
      if(manager==null){out.status="Wi-Fi unavailable";return out;}
      if(!manager.isWifiEnabled()){
        out.status=ethernet?"Wi-Fi off · Ethernet connected":"Wi-Fi off";
        out.note="Turn Wi-Fi on in Android settings.";return out;
      }
      out.status=active?"Wi-Fi connected":ethernet?"Wi-Fi on · Ethernet in use":"Wi-Fi on";
      if(!granted(context,Manifest.permission.ACCESS_FINE_LOCATION)){
        out.permission=Need.WIFI_LOCATION;out.note="Android needs location access to list Wi-Fi networks. Names stay on this TV.";return out;
      }
      if(!locationEnabled(context)){out.permission=Need.WIFI_LOCATION_ON;out.note="Android requires Location on to list Wi-Fi networks. You can still use Wi-Fi settings.";return out;}
      WifiInfo info=manager.getConnectionInfo();
      String current=info==null?"":validSsid(info.getSSID());
      if(!current.isEmpty()&&(active||info.getSupplicantState()==android.net.wifi.SupplicantState.COMPLETED)){
        out.status=ethernet?"Wi-Fi associated · Ethernet in use":"Connected to "+current;
        out.items.add(new Entry(current,"Current Wi-Fi network",true));
      }else current="";
      List<ScanResult> raw=manager.getScanResults();
      if(raw==null)raw=new ArrayList<>();
      LinkedHashMap<String,ScanResult> best=new LinkedHashMap<>();
      long latest=0;
      for(ScanResult scan:raw){
        if(scan==null)continue;
        String name=validSsid(scan.SSID);
        if(name.isEmpty()||name.equals(current))continue;
        ScanResult old=best.get(name);
        if(old==null||scan.level>old.level)best.put(name,scan);
        latest=Math.max(latest,scan.timestamp);
      }
      List<ScanResult> available=new ArrayList<>(best.values());
      available.sort(Comparator.comparingInt((ScanResult scan)->scan.level).reversed());
      for(ScanResult scan:available){
        String security=scan.capabilities==null?"":scan.capabilities;
        String type=security.contains("WPA")||security.contains("WEP")||security.contains("SAE")||security.contains("EAP")||security.contains("OWE")?"Secured":"Security not reported";
        out.items.add(new Entry(validSsid(scan.SSID),type+" · "+signal(scan.level),false));
        if(out.items.size()>=24)break;
      }
      if(available.isEmpty())out.note="No other networks in the OS scan cache. Open Wi-Fi settings to scan or connect.";
      else {
        long age=latest<=0?-1:Math.max(0,(SystemClock.elapsedRealtime()-latest/1000L)/1000L);
        if(age>=60)out.section="Last Wi-Fi scan · "+(age/60)+" min ago";
      }
    }catch(RuntimeException ignored){
      out.note="Network details aren't available to this launcher. Continue in Android Wi-Fi settings.";
    }
    return out;
  }
  private static Snapshot readBluetooth(Context context){
    Snapshot out=new Snapshot();
    out.section="Paired devices";
    out.note="Select a paired device or pair a new one in Android Bluetooth settings.";
    try{
      BluetoothManager manager=(BluetoothManager)context.getSystemService(Context.BLUETOOTH_SERVICE);
      BluetoothAdapter adapter=manager==null?null:manager.getAdapter();
      if(adapter==null){out.status="Bluetooth unavailable";return out;}
      if(Build.VERSION.SDK_INT>=31&&!granted(context,BT_CONNECT)){
        out.status="Bluetooth details need permission";out.permission=Need.BLUETOOTH_CONNECT;
        out.note="Allow Nearby devices to show paired devices. Device names stay on this TV.";return out;
      }
      if(!adapter.isEnabled()){out.status="Bluetooth off";out.note="Turn Bluetooth on in Android settings.";return out;}
      out.status="Bluetooth on";
      // Public AudioManager output inspection gives connected audio endpoints,
      // not the currently routed output. Compare addresses only in memory.
      Set<String> audioAddresses=new HashSet<>();
      if(Build.VERSION.SDK_INT>=28)try {
        AudioManager audio=(AudioManager)context.getSystemService(Context.AUDIO_SERVICE);
        if(audio!=null)for(AudioDeviceInfo output:audio.getDevices(AudioManager.GET_DEVICES_OUTPUTS)){
          int type=output.getType();
          if(type!=AudioDeviceInfo.TYPE_BLUETOOTH_A2DP&&type!=AudioDeviceInfo.TYPE_BLUETOOTH_SCO)continue;
          String address=output.getAddress();
          if(address!=null&&!address.isEmpty()&&!"02:00:00:00:00:00".equals(address)&&!"00:00:00:00:00:00".equals(address))
            audioAddresses.add(address.toUpperCase(Locale.ROOT));
        }
      }catch(RuntimeException ignored){}
      if(!audioAddresses.isEmpty())out.status="Bluetooth on · Audio connected";
      Set<BluetoothDevice> bonded=adapter.getBondedDevices();
      if(bonded!=null)for(BluetoothDevice device:bonded){
        String name=device.getName();
        // Never show the hardware ID or MAC address as fallback.
        if(name==null||name.trim().isEmpty())name="Unnamed paired device";
        String address=device.getAddress();
        boolean audioConnected=address!=null&&audioAddresses.contains(address.toUpperCase(Locale.ROOT));
        out.items.add(new Entry(name,audioConnected?"Connected audio device · Settings":"Paired · manage in Settings",audioConnected));
      }
      out.items.sort((a,b)->a.current==b.current?a.name.compareToIgnoreCase(b.name):a.current?-1:1);
      if(out.items.isEmpty())out.note="No paired devices. Use Android settings to find and pair a new device.";
    }catch(RuntimeException ignored){
      out.note="Bluetooth details aren't available to this launcher. Continue in Android Bluetooth settings.";
    }
    return out;
  }

  private static Snapshot readDisplay(Context context){
    Snapshot out=new Snapshot();
    out.status="Picture presets";
    out.note="Choose a picture preset in TV settings.";
    if(GlassControlCenter.nativeBacklightOnly())return out;
    try{
      int value=Settings.System.getInt(context.getContentResolver(),Settings.System.SCREEN_BRIGHTNESS,-1);
      boolean automatic=Settings.System.getInt(context.getContentResolver(),Settings.System.SCREEN_BRIGHTNESS_MODE,
        Settings.System.SCREEN_BRIGHTNESS_MODE_MANUAL)==Settings.System.SCREEN_BRIGHTNESS_MODE_AUTOMATIC;
      if(value>=0&&value<=255)out.status="Android brightness: "+Math.round(value*100f/255)+"%"+(automatic?" (Auto)":"");
      else if(automatic)out.status="Automatic brightness";
    }catch(RuntimeException ignored){}
    return out;
  }
  /** A compact V4 glass pane using only the existing tiny cached wallpaper.
   * Sampling follows the final layout rectangle, never the spring transform. */
  private static final class PopupGlass extends Drawable {
    final Activity host;final View root,view;final float radius;Bitmap wallpaper;
    final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
    final RectF box=new RectF(),destination=new RectF();final Path clip=new Path();
    int lastX=Integer.MIN_VALUE,lastY=Integer.MIN_VALUE,lastW=-1,lastH=-1,lastScreenW=-1,lastScreenH=-1;
    Shader veil,sheen;int alpha=255;boolean released;
    PopupGlass(Activity host,View root,View view,float radius){
      this.host=host;this.root=root;this.view=view;this.radius=radius;
      wallpaper=copyCachedWallpaper();
      if(wallpaper==null)wallpaper=renderTinyWallpaper();
    }
    private Bitmap copyCachedWallpaper(){
      // Match the exact activity backdrop used by ClockStylePicker instead
      // of relying on a global/running-only lookup that can be null.
      Bitmap source=HomeGlass.clockBackdrop(host);
      if(source==null||source.isRecycled())source=HomeGlass.volumeBackdrop();
      if(source!=null&&!source.isRecycled())try{return source.copy(Bitmap.Config.ARGB_8888,false);}catch(RuntimeException|OutOfMemoryError ignored){}
      return null;
    }
    private Bitmap renderTinyWallpaper(){
      Bitmap frame=null;
      try{
        // Same 240x135 wallpaper-only fallback as HomeGlass.State.request().
        frame=LiveWallpaper.captureBackdrop(host,240,135);
        if(frame==null){
          View decor=host.getWindow().getDecorView();Drawable background=decor.getBackground();
          if(background==null||decor.getWidth()<2||decor.getHeight()<2)return null;
          frame=Bitmap.createBitmap(240,135,Bitmap.Config.ARGB_8888);
          Canvas canvas=new Canvas(frame);canvas.drawColor(0xff211b20);
          Rect previous=new Rect(background.getBounds());
          try{canvas.scale(240f/decor.getWidth(),135f/decor.getHeight());background.setBounds(0,0,decor.getWidth(),decor.getHeight());background.draw(canvas);}
          finally{background.setBounds(previous);}
        }
        return FastGlassBlur.apply(frame,2);
      }catch(RuntimeException|OutOfMemoryError ignored){if(frame!=null&&!frame.isRecycled())frame.recycle();return null;}
    }
    private void prepare(Rect bounds){
      // Root is fullscreen, view coordinates are untransformed. Never use
      // getLocationOnScreen(view), whose result moves/scales during the spring.
      int x=view.getLeft(),y=view.getTop(),sw=Math.max(1,root.getWidth()),sh=Math.max(1,root.getHeight());
      if(x==lastX&&y==lastY&&bounds.width()==lastW&&bounds.height()==lastH&&sw==lastScreenW&&sh==lastScreenH&&veil!=null)return;
      lastX=x;lastY=y;lastW=bounds.width();lastH=bounds.height();lastScreenW=sw;lastScreenH=sh;
      box.set(bounds);float r=Math.min(radius,Math.min(box.width(),box.height())/2f);
      clip.reset();clip.addRoundRect(box,r,r,Path.Direction.CW);
      destination.set(box.left-x,box.top-y,box.left+sw-x,box.top+sh-y);
      float peak=0;
      boolean blur=wallpaper!=null&&!wallpaper.isRecycled();
      if(blur)for(int j=0;j<3;j++)for(int i=0;i<3;i++){
        int bx=Math.max(0,Math.min(wallpaper.getWidth()-1,Math.round((x+(i+.5f)*bounds.width()/3f)*wallpaper.getWidth()/sw)));
        int by=Math.max(0,Math.min(wallpaper.getHeight()-1,Math.round((y+(j+.5f)*bounds.height()/3f)*wallpaper.getHeight()/sh)));
        int c=wallpaper.getPixel(bx,by);
        peak=Math.max(peak,(.2126f*Color.red(c)+.7152f*Color.green(c)+.0722f*Color.blue(c))/255f);
      }
      // Identical PANE tint, contrast and subtle sheen to the standby edit
      // (HomeGlass.applyPane). Preserve the blurred wallpaper in its true
      // colors rather than stacking the old Control Center cards beneath it.
      int contrast=Math.round(Math.max(0,Math.min(1,(peak-.28f)/.65f))*84);
      int tint=blur?Math.min(217,103+contrast):175;
      veil=new LinearGradient(0,box.top,0,box.bottom,
        new int[]{Color.argb(tint+7,49,46,45),Color.argb(tint,35,34,34),Color.argb(tint+6,41,39,39)},
        new float[]{0,.55f,1},Shader.TileMode.CLAMP);
      sheen=new LinearGradient(0,box.top,0,box.bottom,new int[]{0x09ffffff,0,0,0x08ffffff},new float[]{0,.22f,.78f,1},Shader.TileMode.CLAMP);
    }
    @Override public void draw(Canvas canvas){
      Rect bounds=getBounds();if(released||bounds.width()<2||bounds.height()<2)return;
      if(wallpaper==null){Bitmap cached=copyCachedWallpaper();if(cached!=null){wallpaper=cached;veil=null;}}
      prepare(bounds);canvas.save();canvas.clipPath(clip); // An opaque backing prevents the old control tiles from showing through transparent wallpaper pixels.
      paint.setShader(null);paint.setColor(0xff211b20);paint.setAlpha(255);canvas.drawRect(box,paint);
      if(wallpaper!=null&&!wallpaper.isRecycled()){
        paint.setShader(null);paint.setColor(Color.WHITE);paint.setAlpha(alpha);
        canvas.drawBitmap(wallpaper,null,destination,paint);
      }else{
        paint.setShader(null);paint.setColor(0xff262224);canvas.drawRect(box,paint);
      }
      paint.setColor(Color.WHITE);paint.setAlpha(alpha);paint.setShader(veil);canvas.drawRect(box,paint);
      paint.setShader(sheen);canvas.drawRect(box,paint);
      paint.setShader(null);canvas.restore();
    }
    void release(){released=true;if(wallpaper!=null&&!wallpaper.isRecycled())wallpaper.recycle();wallpaper=null;}
    @Override public void setAlpha(int value){alpha=value;invalidateSelf();}
    @Override public void setColorFilter(ColorFilter filter){}
    @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
  }
  private static final class Panel {
    final Activity host;final boolean wifi,display;final Runnable nativeSettings;final View returnFocus;
    final float unit;final Dialog dialog;final FrameLayout root,panel;final PopupGlass material;
    final TextView status,section,note,settings,done;
    final LinearLayout rows;
    final ScrollView scroll;
    final ArrayList<View> focusRows=new ArrayList<>();
    boolean closing,disposed;int generation;
    long openedAt,okDownTime;int okKey=-1;View okTarget;
    ValueAnimator motion;double phase=-.48,velocity;float frost;
    float anchorX,anchorY,anchorWidth,anchorHeight;boolean anchorValid;
    Panel(Activity activity,boolean isWifi,boolean isDisplay,Runnable settingsAction,View original){
      host=activity;wifi=isWifi;display=isDisplay;nativeSettings=settingsAction;returnFocus=original;
      android.util.DisplayMetrics dm=host.getResources().getDisplayMetrics();
      unit=Math.min(dm.widthPixels/1920f,dm.heightPixels/1080f);
      dialog=new Dialog(host);dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);dialog.setCancelable(false);
      root=new FrameLayout(host);root.setBackgroundColor(Color.TRANSPARENT);
      panel=new FrameLayout(host);panel.setClickable(true);panel.setClipChildren(true);panel.setAlpha(0);
      FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(px(640),px(298),Gravity.RIGHT|Gravity.CENTER_VERTICAL);
      p.rightMargin=px(52);root.addView(panel,p);
      material=new PopupGlass(host,root,panel,px(42));
      panel.setBackground(material);V4Edge.apply(panel,42);
      TextView title=label(display?"Display":wifi?"Wi-Fi":"Bluetooth",38,true);
      place(title,32,22,576,54);
      status=label("Loading status…",25,true);status.setTextColor(0xffe8f0ff);place(status,32,81,576,42);
      section=label("",22,false);section.setTextColor(0xffd2dce7);place(section,32,130,576,38);
      scroll=new ScrollView(host);scroll.setFillViewport(false);scroll.setFocusable(false);
      scroll.setVerticalScrollBarEnabled(false);scroll.setHorizontalScrollBarEnabled(false);
      rows=new LinearLayout(host);rows.setOrientation(LinearLayout.VERTICAL);rows.setPadding(px(2),px(2),px(2),px(2));
      scroll.addView(rows,new ScrollView.LayoutParams(-1,-2));place(scroll,27,177,586,1);
      note=label("",20,false);note.setTextColor(0xffe1e8ef);note.setSingleLine(false);note.setMaxLines(3);place(note,32,130,576,1);
      settings=button(display?"Picture Mode":wifi?"Wi-Fi settings":"Bluetooth settings",()->close(nativeSettings));
      done=button("Done",()->close(null));
      place(settings,32,202,370,57);place(done,417,202,191,57);
      resizeContent(0);
      settings.setNextFocusRightId(done.getId());done.setNextFocusLeftId(settings.getId());
      root.setOnClickListener(v->close(null));
      dialog.setContentView(root);
      dialog.setOnKeyListener((d,key,event)->{
        if(key==KeyEvent.KEYCODE_BACK){if(event.getAction()==KeyEvent.ACTION_UP)close(null);return true;}
        if(isConfirmKey(key))return confirm(event);
        if(event.getAction()==KeyEvent.ACTION_DOWN)clearConfirm();
        return closing;
      });
      dialog.setOnDismissListener(d->{disposed=true;generation++;if(motion!=null){motion.cancel();motion=null;}material.release();clearConfirm();if(returnFocus!=null&&returnFocus.isShown())returnFocus.post(returnFocus::requestFocus);});
    }
    private static boolean isConfirmKey(int key){
      return key==KeyEvent.KEYCODE_DPAD_CENTER||key==KeyEvent.KEYCODE_ENTER||
        key==KeyEvent.KEYCODE_NUMPAD_ENTER||key==KeyEvent.KEYCODE_BUTTON_A||key==KeyEvent.KEYCODE_BUTTON_SELECT;
    }
    void clearConfirm(){
      if(okTarget!=null)okTarget.setPressed(false);
      okTarget=null;okKey=-1;okDownTime=0;
    }
    boolean confirm(KeyEvent event){
      // Consume inherited opening-key repeats/releases before Android's focused
      // button can interpret them as a click. Only a fresh complete press
      // originating within this dialog is eligible to activate a row.
      if(closing||disposed){clearConfirm();return true;}
      if(event.getAction()==KeyEvent.ACTION_DOWN){
        if(event.getRepeatCount()==0){
          clearConfirm();
          if(event.getDownTime()>=openedAt){
            View focus=dialog.getCurrentFocus();
            if(focus!=null&&focus.isClickable()&&focus.isEnabled()){
              okTarget=focus;okKey=event.getKeyCode();okDownTime=event.getDownTime();focus.setPressed(true);
            }
          }
        }
      }else if(event.getAction()==KeyEvent.ACTION_UP){
        View target=okTarget;
        boolean activate=target!=null&&target==dialog.getCurrentFocus()&&target.isShown()&&target.isEnabled()&&
          okKey==event.getKeyCode()&&okDownTime==event.getDownTime()&&!event.isCanceled();
        clearConfirm();
        if(activate)target.performClick();
      }
      return true;
    }
    int px(float n){return Math.max(1,Math.round(n*unit));}
    TextView label(String text,int size,boolean bold){
      TextView t=new TextView(host);t.setText(text);t.setTextColor(Color.WHITE);
      t.setTextSize(TypedValue.COMPLEX_UNIT_PX,px(size));
      t.setGravity(Gravity.CENTER_VERTICAL);
      t.setTypeface(Typeface.create(bold?"sans-serif-medium":"sans-serif",Typeface.NORMAL));
      t.setIncludeFontPadding(false);t.setSingleLine(true);t.setEllipsize(TextUtils.TruncateAt.END);return t;
    }
    void place(View v,int x,int y,int w,int h){
      FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(px(w),px(h));p.leftMargin=px(x);p.topMargin=px(y);panel.addView(v,p);
    }
    private void relocate(View v,int y,int height){
      FrameLayout.LayoutParams lp=(FrameLayout.LayoutParams)v.getLayoutParams();
      lp.topMargin=px(y);lp.height=px(height);v.setLayoutParams(lp);
    }
    /** Content-sized compact panel, with at most three rows visible at once. */
    void resizeContent(int count){
      boolean hasRows=count>0;
      section.setVisibility(hasRows?View.VISIBLE:View.GONE);scroll.setVisibility(hasRows?View.VISIBLE:View.GONE);
      int noteY=130;
      if(hasRows){
        int height=4+86*Math.min(count,3);
        relocate(scroll,177,height);noteY=177+height+9;
      }
      int noteHeight=0;
      if(note.length()>0){
        note.setVisibility(View.VISIBLE);
        note.measure(View.MeasureSpec.makeMeasureSpec(px(576),View.MeasureSpec.EXACTLY),View.MeasureSpec.makeMeasureSpec(0,View.MeasureSpec.UNSPECIFIED));
        noteHeight=Math.max(30,(int)Math.ceil(note.getMeasuredHeight()/unit)+8);
        relocate(note,noteY,noteHeight);
      }else note.setVisibility(View.GONE);
      int actionsY=noteY+noteHeight+15;
      relocate(settings,actionsY,57);relocate(done,actionsY,57);
      FrameLayout.LayoutParams lp=(FrameLayout.LayoutParams)panel.getLayoutParams();
      lp.height=px(actionsY+57+24);panel.setLayoutParams(lp);
    }
    void style(View v,boolean current){
      boolean focused=v.isFocused();
      GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
        new int[]{focused?0x65ffffff:current?0x453f91ce:0x22ffffff,focused?0x36ffffff:0x18ffffff});
      bg.setCornerRadius(px(21));bg.setStroke(px(focused?3:1),focused?Color.WHITE:current?0xff87c5ff:0x49ffffff);
      v.setBackground(bg);V4Edge.apply(v,21);
    }
    void focusable(View v,Runnable click,boolean current){
      v.setId(View.generateViewId());v.setFocusable(true);v.setFocusableInTouchMode(true);v.setClickable(true);
      v.setOnClickListener(x->{if(!closing)click.run();});
      v.setOnFocusChangeListener((x,f)->style(v,current));style(v,current);
    }
    TextView button(String name,Runnable action){
      TextView t=label(name,25,true);t.setGravity(Gravity.CENTER);t.setContentDescription(name);focusable(t,action,false);return t;
    }
    void row(String title,String detail,boolean current,Runnable action){
      FrameLayout card=new FrameLayout(host);
      LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,px(77));p.bottomMargin=px(9);rows.addView(card,p);
      TextView text=label(title,26,true);TextView desc=label(detail,20,false);desc.setTextColor(0xffd9e0e7);
      FrameLayout.LayoutParams t=new FrameLayout.LayoutParams(px(489),px(36));t.leftMargin=px(22);t.topMargin=px(8);card.addView(text,t);
      FrameLayout.LayoutParams d=new FrameLayout.LayoutParams(px(489),px(28));d.leftMargin=px(22);d.topMargin=px(44);card.addView(desc,d);
      TextView symbol=label(current?"✓":"›",30,true);symbol.setTextColor(current?0xff89c9ff:0xffd9e0e7);symbol.setGravity(Gravity.CENTER);
      FrameLayout.LayoutParams s=new FrameLayout.LayoutParams(px(50),-1,Gravity.RIGHT|Gravity.CENTER_VERTICAL);s.rightMargin=px(8);card.addView(symbol,s);
      card.setContentDescription(title+", "+detail);card.setTag(title+" | "+detail);
      focusable(card,action,current);focusRows.add(card);
    }
    void request(Need need){
      close(()->{
        try{
          if(need==Need.WIFI_LOCATION_ON){
            try{
              host.startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS));
              Toast.makeText(host,"Turn on Location, then open Wi-Fi again.",Toast.LENGTH_LONG).show();
            }catch(RuntimeException unavailable){nativeSettings.run();}
            return;
          }
          if(Build.VERSION.SDK_INT<23){nativeSettings.run();return;}
          if(need==Need.WIFI_LOCATION)host.requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION,Manifest.permission.ACCESS_COARSE_LOCATION},REQUEST_WIFI);
          else if(need==Need.BLUETOOTH_CONNECT)host.requestPermissions(new String[]{BT_CONNECT},REQUEST_BT);
          Toast.makeText(host,"Open "+(wifi?"Wi-Fi":"Bluetooth")+" again after allowing access.",Toast.LENGTH_LONG).show();
        }catch(RuntimeException ignored){nativeSettings.run();}
      });
    }
    void refresh(){
      final int version=++generation;
      new Thread(()->{
        Snapshot result=display?readDisplay(host):wifi?readWifi(host):readBluetooth(host);
        host.runOnUiThread(()->{if(!disposed&&!closing&&version==generation)render(result);});
      },"NetworkSelection").start();
    }
    void render(Snapshot data){
      View focused=dialog.getCurrentFocus();
      Object priorKey=focused==null?null:focused.getTag();
      int priorIndex=focusRows.indexOf(focused);
      status.setText(data.status);section.setText(data.permission==Need.NONE?data.section:"Access");note.setText(data.note);
      rows.removeAllViews();focusRows.clear();
      if(data.permission==Need.WIFI_LOCATION_ON){
        row("Enable Location","Open Android Location settings",false,()->request(data.permission));
      }else if(data.permission==Need.WIFI_LOCATION){
        row("Allow location access","Show nearby Wi-Fi networks",false,()->request(data.permission));
      }else if(data.permission==Need.BLUETOOTH_CONNECT){
        row("Show paired devices","Android Nearby devices permission required",false,()->request(data.permission));
      }
      for(Entry item:data.items)row(item.name,item.detail,item.current,()->close(nativeSettings));
      resizeContent(focusRows.size());
      if(!focusRows.isEmpty()){
        for(int i=0;i<focusRows.size();i++){
          View r=focusRows.get(i);r.setNextFocusUpId(focusRows.get(Math.max(0,i-1)).getId());
          r.setNextFocusDownId(i+1<focusRows.size()?focusRows.get(i+1).getId():settings.getId());
        }
        View last=focusRows.get(focusRows.size()-1);
        settings.setNextFocusUpId(last.getId());done.setNextFocusUpId(last.getId());
      }else{settings.setNextFocusUpId(settings.getId());done.setNextFocusUpId(done.getId());}
      // Keep keyboard/D-pad focus where it was even if a background refresh
      // rebuilds the rows. If an entry disappeared, choose the nearest row.
      View target=focused==done?done:focused==settings?settings:null;
      if(target==null&&priorKey!=null)for(View r:focusRows)if(priorKey.equals(r.getTag())){target=r;break;}
      if(target==null&&priorIndex>=0&&!focusRows.isEmpty())target=focusRows.get(Math.min(priorIndex,focusRows.size()-1));
      if(target==null)target=focusRows.isEmpty()?done:focusRows.get(0);
      target.requestFocus();
    }
    void show(){
      Window w=dialog.getWindow();if(w==null)return;
      w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
      w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
      w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
      if(returnFocus!=null&&returnFocus.isShown()&&returnFocus.getWidth()>0&&returnFocus.getHeight()>0){
        int[] xy=new int[2];returnFocus.getLocationOnScreen(xy);anchorWidth=returnFocus.getWidth();anchorHeight=returnFocus.getHeight();
        anchorX=xy[0]+anchorWidth/2f;anchorY=xy[1]+anchorHeight/2f;anchorValid=true;
      }
      openedAt=SystemClock.uptimeMillis();done.requestFocus();
      // The same spring as the Control Center, but anchored to the clicked
      // tile rather than the window. Disable the system animation to avoid
      // double-pop and attach the normal dialog feedback explicitly.
      w.setWindowAnimations(0);dialog.show();UiSound.attach(dialog);w.setLayout(-1,-1);done.requestFocus();
      panel.post(()->{if(!disposed&&!closing)animatePopup(true,null);});
      refresh();
    }
    void presentMotion(){
      // Normalized phase, allowing only the small spring overshoot.
      float progress=(float)GlassControlCenter.clamp((phase+.48)/1.48,0,1.035);
      float sx=.91f,sy=.91f,dx=0,dy=0;
      if(anchorValid&&panel.getWidth()>0&&panel.getHeight()>0){
        int[] xy=new int[2];root.getLocationOnScreen(xy);
        sx=Math.max(.18f,Math.min(.88f,anchorWidth/panel.getWidth()));
        sy=Math.max(.18f,Math.min(.88f,anchorHeight/panel.getHeight()));
        dx=anchorX-(xy[0]+panel.getLeft()+panel.getWidth()/2f);
        dy=anchorY-(xy[1]+panel.getTop()+panel.getHeight()/2f);
      }
      panel.setPivotX(panel.getWidth()/2f);panel.setPivotY(panel.getHeight()/2f);
      panel.setScaleX(sx+(1-sx)*progress);panel.setScaleY(sy+(1-sy)*progress);
      panel.setTranslationX(dx*(1-progress));panel.setTranslationY(dy*(1-progress));
      panel.setAlpha((float)GlassControlCenter.clamp(progress*1.6f,0,1));
      root.setBackgroundColor(Color.argb(Math.round(37*frost),0,0,0));
    }
    void finishClose(Runnable after){
      panel.setVisibility(View.INVISIBLE);dialog.dismiss();
      if(after!=null&&!host.isFinishing()&&!host.isDestroyed())after.run();
    }
    void animatePopup(boolean opening,Runnable after){
      if(motion!=null){motion.cancel();motion=null;}
      if(!opening&&panel.getWidth()==0){finishClose(after);return;}
      if(Build.VERSION.SDK_INT>=26&&!ValueAnimator.areAnimatorsEnabled()){
        phase=opening?1:-.48;velocity=0;frost=opening?1:0;presentMotion();
        if(!opening)finishClose(after);return;
      }
      final double from=phase,v=velocity;final float ff=frost;
      final long start=SystemClock.uptimeMillis();
      presentMotion();
      motion=ValueAnimator.ofFloat(0,1);motion.setDuration(opening?180:140);motion.setInterpolator(new LinearInterpolator());
      motion.addUpdateListener(an->{
        if(disposed)return;
        float u=Math.min(1,Math.max(an.getAnimatedFraction(),(SystemClock.uptimeMillis()-start)/(opening?180f:140f)));
        double[] spring=GlassControlCenter.spring(from,v,opening,u*.300);
        phase=spring[0];velocity=spring[1];float eased=u*u*(3-2*u);
        frost=ff+((opening?1:0)-ff)*eased;presentMotion();
      });
      motion.addListener(new AnimatorListenerAdapter(){
        boolean cancelled;
        @Override public void onAnimationCancel(Animator a){cancelled=true;}
        @Override public void onAnimationEnd(Animator a){
          if(cancelled||disposed)return;
          phase=opening?1:-.48;velocity=0;frost=opening?1:0;presentMotion();
          if(!opening)finishClose(after);
        }
      });
      motion.start();
    }
    void close(Runnable after){
      if(closing||disposed)return;closing=true;generation++;clearConfirm();animatePopup(false,after);
    }
  }
}
