package com.ansub.tvhome;
import android.app.*;
import android.animation.ValueAnimator;
import android.view.animation.LinearInterpolator;
import android.content.*;
import android.database.ContentObserver;
import android.net.Uri;
import android.graphics.*;
import android.graphics.drawable.ColorDrawable;
import android.media.AudioManager;
import android.net.*;
import android.net.wifi.WifiManager;
import android.os.*;
import android.provider.Settings;
import android.view.*;
import android.view.animation.DecelerateInterpolator;
import android.widget.*;
import java.lang.reflect.Method;
import java.util.*;

public final class GlassControlCenter {
  private final Activity host;
  private final boolean advanced, editing;
  private final Set<String> hidden;
  private static final String CONTROL_PREFS="control_center_layout";
  private static final String HIDDEN_KEY="hidden_controls_v1";
  private static final String LARGE_KEY="large_control_v1",LARGE_SOURCE_KEY="large_source_v1";
  private static final String DEFAULT_LARGE="bigDisplay";
  private static final String[] LARGE_TYPES={"bigDisplay","wifi","bluetooth","standby","timer","clean","audio","input","wallpaper","apps","settings","nowPlaying","mirror"};
  private String largeType=DEFAULT_LARGE,largeSource=DEFAULT_LARGE;
  private ValueAnimator editBounce;
  private final Dialog dialog;
  private final FrameLayout surface, container;private final View dimLayer;
  private final AudioManager audio;
  private final Bitmap blurred;private final int backdropKey;
  private static final android.util.LruCache<String,Bitmap> TILE_TEXTURES=new android.util.LruCache<String,Bitmap>(3*1024*1024){protected int sizeOf(String k,Bitmap b){return b.getByteCount();}};
  private final int sw,sh,surfaceLeft;
  private final float s;
  private final ArrayList<Tile> items = new ArrayList<>();
  private Tile brightness, network, media, play;
  private static final int BRIGHTNESS_MIN=16, BRIGHTNESS_MAX=255, BRIGHTNESS_STEP=13;
  private int brightnessValue=-1;private boolean brightnessAutomatic,brightnessWritable;
  private long brightnessNoticeAt=-2000;private ContentObserver brightnessObserver;private int brightnessWriteGeneration;
  private ValueAnimator motion; private double phase=0,velocity=0; private float frost=0,frostProgress=0; private boolean closing=false; private boolean disposed=false;
  private static final java.util.WeakHashMap<Activity,GlassControlCenter> ACTIVE=new java.util.WeakHashMap<>();
  private static final java.util.WeakHashMap<Activity,Boolean> PENDING=new java.util.WeakHashMap<>();
  private static final int WHITE=Color.rgb(250,250,250), BLUE=Color.rgb(10,132,255);
  public static void show(Activity host) {show(host,false);}
  private static void show(Activity host,boolean advanced) {show(host,advanced,false);}
  private static void show(Activity host,boolean advanced,boolean editing) {
    if(host==null||host.isFinishing())return;
    GlassControlCenter active=ACTIVE.get(host); if(active!=null&&!active.disposed){if(!active.closing)active.close(null);return;}
    if(PENDING.containsKey(host))return;PENDING.put(host,true);
    // A GPU readback at every open stalls this television. Reuse the already
    // blurred launcher wallpaper, which is kept current by HomeGlass.
    Bitmap source=HomeGlass.volumeBackdrop(),cached=null;
    if(source!=null&&!source.isRecycled())try{cached=source.copy(Bitmap.Config.ARGB_8888,false);}catch(RuntimeException|OutOfMemoryError ignored){}
    present(host,cached,advanced,editing);
  }
  private static void present(Activity host,Bitmap bitmap,boolean advanced,boolean editing){
    PENDING.remove(host);
    if(host.isFinishing()||host.isDestroyed()||!host.hasWindowFocus()){if(bitmap!=null&&!bitmap.isRecycled())bitmap.recycle();return;}
    try { GlassControlCenter controller=new GlassControlCenter(host,bitmap,advanced,editing);ACTIVE.put(host,controller);controller.open(); } catch(RuntimeException ex) { ACTIVE.remove(host);
      android.util.Log.e("AnsubGlass","Control Center",ex);
      Toast.makeText(host,"Control Center could not open",Toast.LENGTH_SHORT).show();
    }
  }
  public static void installButton(Activity host){
    try{
      java.lang.reflect.Field clockField=host.getClass().getDeclaredField("pillView");clockField.setAccessible(true);
      View clock=(View)clockField.get(host);if(clock!=null){clock.animate().cancel();clock.setScaleX(1);clock.setScaleY(1);clock.setOnFocusChangeListener(null);clock.setOnClickListener(null);clock.setClickable(false);clock.setFocusable(false);clock.setFocusableInTouchMode(false);clock.setBackground(null);clock.setPadding(0,0,0,0);if(clock instanceof ViewGroup){ViewGroup g=(ViewGroup)clock;for(int i=0;i<g.getChildCount();i++)if(g.getChildAt(i) instanceof TextView)((TextView)g.getChildAt(i)).setShadowLayer(3f,0,1.3f,0x99000000);}}
    }catch(Exception e){android.util.Log.e("AnsubGlass","Clock label",e);}
    try{
      java.lang.reflect.Field f=host.getClass().getDeclaredField("tiles");f.setAccessible(true);
      java.util.List<?> tiles=(java.util.List<?>)f.get(host);View network=null;
      for(Object o:tiles){if(o instanceof View&&"network".equals(((View)o).getTag())){network=(View)o;break;}}
      if(network==null||!(network.getParent() instanceof View))return;
      View wrap=(View)network.getParent();FrameLayout.LayoutParams lp=(FrameLayout.LayoutParams)wrap.getLayoutParams();
      wrap.setVisibility(View.GONE); network.setFocusable(false);
      
      Method m=host.getClass().getDeclaredMethod("addIcon",String.class,String.class,android.graphics.drawable.Drawable.class,int.class);m.setAccessible(true);
      ImageView icon=(ImageView)m.invoke(host,"control-center","Control Center",new ControlGlyph(),lp.leftMargin);
      View button=(View)icon.getParent();button.setContentDescription("Control Center");button.setId(View.generateViewId());button.setOnClickListener(v->show(host));
      button.setLongClickable(true);
      button.setOnLongClickListener(v->{show(host,false,true);return true;});
      button.setContentDescription("Control Center. Hold OK to edit");
      button.setOnKeyListener(new View.OnKeyListener(){
        long down=-1;int pressedKey=-1;
        @Override public boolean onKey(View v,int key,KeyEvent e){
          if(key!=KeyEvent.KEYCODE_DPAD_CENTER&&key!=KeyEvent.KEYCODE_ENTER&&key!=KeyEvent.KEYCODE_NUMPAD_ENTER&&key!=KeyEvent.KEYCODE_BUTTON_A&&key!=KeyEvent.KEYCODE_BUTTON_SELECT)return false;
          if(e.getAction()==KeyEvent.ACTION_DOWN&&e.getRepeatCount()==0){down=e.getDownTime();pressedKey=key;v.setPressed(true);}
          else if(e.getAction()==KeyEvent.ACTION_UP){
            boolean same=down==e.getDownTime()&&pressedKey==key&&!e.isCanceled();
            boolean held=same&&e.getEventTime()-down>=ViewConfiguration.getLongPressTimeout();
            down=-1;pressedKey=-1;v.setPressed(false);
            if(same){if(held)v.performLongClick();else v.performClick();}
          }
          return true;
        }
      });
      
      if(Build.VERSION.SDK_INT>=26)button.setTooltipText("Hold OK to edit Control Center");
    }catch(Exception e){android.util.Log.e("AnsubGlass","Control Center icon",e);}
  }
  private static final class ControlGlyph extends android.graphics.drawable.Drawable{
    private final Paint p=new Paint(3);
    public void draw(Canvas c){Rect r=getBounds();c.save();c.translate(r.left,r.top);c.scale(r.width()/48f,r.height()/48f);p.setColor(Color.WHITE);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);c.drawRoundRect(5,8,43,21,6.5f,6.5f,p);c.drawRoundRect(5,27,43,40,6.5f,6.5f,p);p.setStyle(Paint.Style.FILL);c.drawCircle(15,14.5f,4,p);c.drawCircle(33,33.5f,4,p);c.restore();}
    public void setAlpha(int a){p.setAlpha(a);}public void setColorFilter(ColorFilter c){p.setColorFilter(c);}public int getOpacity(){return android.graphics.PixelFormat.TRANSLUCENT;}
    public int getIntrinsicWidth(){return 48;}public int getIntrinsicHeight(){return 48;}
  }
  private GlassControlCenter(Activity activity,Bitmap bitmap,boolean advanced,boolean editing) {
    host=activity; this.advanced=advanced;this.editing=editing;
    hidden=new HashSet<>(host.getSharedPreferences(CONTROL_PREFS,Context.MODE_PRIVATE).getStringSet(HIDDEN_KEY,Collections.emptySet()));
    largeType=host.getSharedPreferences(CONTROL_PREFS,Context.MODE_PRIVATE).getString(LARGE_KEY,DEFAULT_LARGE);
    if(!Arrays.asList(LARGE_TYPES).contains(largeType))largeType=DEFAULT_LARGE;
    largeSource=host.getSharedPreferences(CONTROL_PREFS,Context.MODE_PRIVATE).getString(LARGE_SOURCE_KEY,DEFAULT_LARGE);
    if(!Arrays.asList(LARGE_TYPES).contains(largeSource)||optionalLarge(largeSource))largeSource=DEFAULT_LARGE;
    audio=(AudioManager)host.getSystemService(Context.AUDIO_SERVICE);
    View decor=host.getWindow().getDecorView();
    sw=Math.max(1,decor.getWidth());sh=Math.max(1,decor.getHeight());
    s=Math.min(sw/1920f,sh/1080f);
    blurred=bitmap;backdropKey=System.identityHashCode(HomeGlass.volumeBackdrop());
    dialog=new Dialog(host);
    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
    container=new FrameLayout(host);container.setClipChildren(false);container.setOnClickListener(v->close(null));dimLayer=new View(host);dimLayer.setBackgroundColor(0x21000000);dimLayer.setAlpha(0);dimLayer.setClickable(false);container.addView(dimLayer,new FrameLayout.LayoutParams(-1,-1));
    surfaceLeft=Math.max(0,sw-px(720));
    surface=new FrameLayout(host){@Override public boolean hasOverlappingRendering(){return false;}}; surface.setClipChildren(false); surface.setClipToPadding(false);
    surface.setBackgroundColor(Color.TRANSPARENT);
    surface.setOnClickListener(v->close(null));
    dialog.setCancelable(false); dialog.setCanceledOnTouchOutside(false);
    dialog.setOnKeyListener((d,key,event)->{
      if(key==KeyEvent.KEYCODE_BACK){if(event.getAction()==KeyEvent.ACTION_UP)close(null);return true;}
      // Dispatch focused slider arrows before Android performs focus search.
      if(!editing&&brightness!=null&&dialog.getCurrentFocus()==brightness&&brightnessArrow(key,event))return true;
      return closing;
    });
    FrameLayout.LayoutParams surfaceParams=new FrameLayout.LayoutParams(sw-surfaceLeft,Math.min(sh,px(1080)));surfaceParams.leftMargin=surfaceLeft;container.addView(surface,surfaceParams); dialog.setContentView(container);
    dialog.setOnDismissListener(d->{disposed=true;stopEditBounce();stopBrightnessObserver();ACTIVE.remove(host);if(motion!=null)motion.cancel();if(blurred!=null&&!blurred.isRecycled())blurred.recycle();View icon=host.getWindow().getDecorView().findViewWithTag("control-center");if(icon!=null)icon.postDelayed(()->{if(host.hasWindowFocus()&&ACTIVE.get(host)==null)icon.requestFocus();},80);});
  }
  private static Bitmap snapshot(View decor,int w,int h) {
    try {
      int bw=Math.max(1,w/8),bh=Math.max(1,h/8);
      Bitmap b=Bitmap.createBitmap(bw,bh,Bitmap.Config.ARGB_8888);
      Canvas c=new Canvas(b); c.drawColor(Color.rgb(25,30,38)); c.scale(bw/(float)w,bh/(float)h); decor.draw(c);
      return gaussian(b);
    }catch(RuntimeException|OutOfMemoryError e){return null;}
  }
  private static Bitmap gaussian(Bitmap b){return FastGlassBlur.apply(b,2);}
  int px(float n){return Math.round(n*s);}
  String wifi(){
    try { ConnectivityManager cm=(ConnectivityManager)host.getSystemService(Context.CONNECTIVITY_SERVICE);
      NetworkCapabilities n=cm.getNetworkCapabilities(cm.getActiveNetwork());
      if(n!=null&&n.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET))return "Ethernet connected";
      if(n!=null&&n.hasTransport(NetworkCapabilities.TRANSPORT_WIFI))return "Connected";
      WifiManager wm=(WifiManager)host.getApplicationContext().getSystemService(Context.WIFI_SERVICE);
      return wm!=null&&wm.isWifiEnabled()?"On · not connected":"Off";
    }catch(Exception e){return "Network settings";}
  }
  void openSetting(String action){
    close(()->{try {host.startActivity(new Intent(action));}catch(Exception e){try{host.startActivity(new Intent(Settings.ACTION_SETTINGS));}catch(Exception ignored){}}});
  }
  private void networkSelectionShortcut(Tile tile,boolean wifi){
    Runnable nativeAction=()->openNetworkSettings(wifi);
    quickSelectionShortcut(tile,wifi?"Wi-Fi":"Bluetooth",()->NetworkSelection.show(host,wifi,nativeAction,tile),nativeAction);
  }
  private void displaySelectionShortcut(Tile tile){
    quickSelectionShortcut(tile,"Picture Mode",this::pictureMode,this::picture);
  }
  private void quickSelectionShortcut(Tile tile,String title,Runnable quickAction,Runnable nativeAction){
    tile.invalidate();
    tile.setLongClickable(true);
    tile.setContentDescription(title+". Press OK for quick selection; hold OK for system settings");
    if(Build.VERSION.SDK_INT>=26)tile.setTooltipText("Hold OK for settings");
    tile.setOnClickListener(v->{if(!closing&&!disposed)quickAction.run();});
    tile.setOnLongClickListener(v->{if(!closing&&!disposed)nativeAction.run();return true;});
    // Both remote actions run on release, not while the originating press is
    // still in flight between windows. Consume this sequence ourselves so
    // the OS cannot also dispatch the original tile's short click.
    tile.setOnKeyListener(new View.OnKeyListener(){
      long downAt=-1;int downKey=-1;boolean held;
      @Override public boolean onKey(View v,int key,KeyEvent event){
        if(key!=KeyEvent.KEYCODE_DPAD_CENTER&&key!=KeyEvent.KEYCODE_ENTER&&key!=KeyEvent.KEYCODE_NUMPAD_ENTER&&
            key!=KeyEvent.KEYCODE_BUTTON_A&&key!=KeyEvent.KEYCODE_BUTTON_SELECT)return false;
        if(event.getAction()==KeyEvent.ACTION_DOWN){
          if(event.getRepeatCount()==0){downAt=event.getDownTime();downKey=key;held=false;v.setPressed(true);}
          else if(downKey==key&&downAt==event.getDownTime())held|=event.isLongPress()||event.getEventTime()-downAt>=ViewConfiguration.getLongPressTimeout();
        }else if(event.getAction()==KeyEvent.ACTION_UP){
          boolean matched=downKey==key&&downAt==event.getDownTime()&&!event.isCanceled();
          boolean longPress=matched&&(held||event.getEventTime()-downAt>=ViewConfiguration.getLongPressTimeout());
          downAt=-1;downKey=-1;held=false;v.setPressed(false);
          if(matched&&!closing&&!disposed){if(longPress)v.performLongClick();else v.performClick();}
        }
        return true;
      }
    });
  }
  private void openNetworkSettings(boolean wifi){
    if(wifi){openSetting(Settings.ACTION_WIFI_SETTINGS);return;}
    close(()->{try{host.startActivity(new Intent(Settings.ACTION_BLUETOOTH_SETTINGS));}
      catch(RuntimeException ex){try{host.startActivity(new Intent("android.bluetooth.devicepicker.action.LAUNCH"));}
        catch(RuntimeException ignored){try{host.startActivity(new Intent(Settings.ACTION_SETTINGS));}catch(RuntimeException unavailable){Toast.makeText(host,"Bluetooth settings unavailable",Toast.LENGTH_SHORT).show();}}}});
  }
  private void launchPictureSettings(){
    try{Method m=host.getClass().getDeclaredMethod("openBrightness");m.setAccessible(true);m.invoke(host);}
    catch(Exception e){try{host.startActivity(new Intent(Settings.ACTION_DISPLAY_SETTINGS));}catch(Exception x){try{host.startActivity(new Intent(Settings.ACTION_SETTINGS));}catch(Exception ignored){}}}
  }
  void picture(){close(this::launchPictureSettings);}
  private void pictureMode(){
    close(()->{
      try{host.startActivity(new Intent("android.settings.PICTURE_MODE_SETTINGS"));}
      catch(RuntimeException unavailable){launchPictureSettings();}
    });
  }
  // This precise Android 11 Hisense firmware changes the generic Android
  // brightness value without changing its actual panel backlight. Do not
  // present that unrelated number as a functional slider on the tested TV.
  static boolean nativeBacklightOnly(){
    return Build.VERSION.SDK_INT==30&&"Hisense".equalsIgnoreCase(Build.MANUFACTURER)
      &&"SmartTV 4K FFM".equals(Build.MODEL)&&"songshan_emH_FFM".equals(Build.PRODUCT)
      &&"songshan".equals(Build.DEVICE);
  }
  private void refreshBrightness(){
    if(nativeBacklightOnly()){
      brightnessValue=-1;brightnessAutomatic=false;brightnessWritable=false;
      if(brightness!=null){brightness.sub="TV backlight settings";brightness.setContentDescription("Brightness. Press OK for TV backlight settings.");brightness.invalidate();}
      return;
    }
    try{
      int raw=Settings.System.getInt(host.getContentResolver(),Settings.System.SCREEN_BRIGHTNESS,-1);
      brightnessValue=raw>=0&&raw<=BRIGHTNESS_MAX?raw:-1;
      brightnessAutomatic=Settings.System.getInt(host.getContentResolver(),Settings.System.SCREEN_BRIGHTNESS_MODE,
          Settings.System.SCREEN_BRIGHTNESS_MODE_MANUAL)==Settings.System.SCREEN_BRIGHTNESS_MODE_AUTOMATIC;
      brightnessWritable=Build.VERSION.SDK_INT>=23?Settings.System.canWrite(host):
          host.checkCallingOrSelfPermission(android.Manifest.permission.WRITE_SETTINGS)==android.content.pm.PackageManager.PERMISSION_GRANTED;
    }catch(RuntimeException ignored){brightnessValue=-1;brightnessWritable=false;}
    if(brightness!=null){
      brightness.sub=brightnessValue<0?"OK for display settings":brightnessAutomatic?"Auto / OK for settings":!brightnessWritable?"OK to enable":"";
      String level=brightnessValue<0?"Unavailable":Math.round(brightnessValue*100f/BRIGHTNESS_MAX)+" percent";
      brightness.setContentDescription("Brightness, "+level+". "+(brightness.sub.isEmpty()?"Press left or right to adjust. OK for display settings.":brightness.sub));
      brightness.invalidate();
    }
  }
  private void startBrightnessObserver(){
    refreshBrightness();if(nativeBacklightOnly())return;
    try{
      brightnessObserver=new ContentObserver(new Handler(Looper.getMainLooper())){
        @Override public void onChange(boolean selfChange){if(!closing&&!disposed)refreshBrightness();}
      };
      host.getContentResolver().registerContentObserver(Settings.System.getUriFor(Settings.System.SCREEN_BRIGHTNESS),false,brightnessObserver);
      host.getContentResolver().registerContentObserver(Settings.System.getUriFor(Settings.System.SCREEN_BRIGHTNESS_MODE),false,brightnessObserver);
    }catch(RuntimeException ignored){stopBrightnessObserver();}
  }
  private void stopBrightnessObserver(){
    if(brightnessObserver!=null){try{host.getContentResolver().unregisterContentObserver(brightnessObserver);}catch(RuntimeException ignored){}brightnessObserver=null;}
  }
  private void brightnessNotice(String message){
    long now=SystemClock.uptimeMillis();
    if(now-brightnessNoticeAt>1500){brightnessNoticeAt=now;Toast.makeText(host,message,Toast.LENGTH_SHORT).show();}
  }
  private boolean brightnessArrow(int key,KeyEvent event){
    if(key!=KeyEvent.KEYCODE_DPAD_LEFT&&key!=KeyEvent.KEYCODE_DPAD_RIGHT)return false;
    if(event.getAction()==KeyEvent.ACTION_DOWN&&!closing&&!disposed)adjustBrightness(key==KeyEvent.KEYCODE_DPAD_LEFT?-1:1);
    return true;
  }
  private void adjustBrightness(int direction){
    if(nativeBacklightOnly()){brightnessNotice("Press OK to adjust the TV backlight in picture settings.");return;}
    refreshBrightness();
    if(brightnessValue<0){brightnessNotice("Brightness is unavailable here. Press OK for display settings.");return;}
    if(brightnessAutomatic){brightnessNotice("Automatic brightness is on. Press OK for display settings.");return;}
    if(!brightnessWritable){brightnessNotice("Press OK to enable brightness control in system settings.");return;}
    int old=brightnessValue;
    int target=direction<0?Math.min(old,Math.max(BRIGHTNESS_MIN,old-BRIGHTNESS_STEP)):
      Math.min(BRIGHTNESS_MAX,Math.max(BRIGHTNESS_MIN,old+BRIGHTNESS_STEP));
    if(target==old)return;
    try {
      final int write=++brightnessWriteGeneration;
      boolean changed=Settings.System.putInt(host.getContentResolver(),Settings.System.SCREEN_BRIGHTNESS,target);
      refreshBrightness();
      if(!changed){android.util.Log.w("AnsubBrightness","Settings provider rejected brightness write");brightnessNotice("This TV denied brightness adjustment. Press OK for display settings.");}
      else {
        android.util.Log.d("AnsubBrightness","Brightness request "+old+" -> "+target+"; read-back "+brightnessValue);
        // Some TV settings providers propagate changes asynchronously. Re-read
        // only the most recent write, avoiding a false rejection on stale data.
        new Handler(Looper.getMainLooper()).postDelayed(()->{
          if(closing||disposed||write!=brightnessWriteGeneration)return;
          refreshBrightness();
          if(brightnessValue==old){android.util.Log.w("AnsubBrightness","Brightness did not change after accepted write");brightnessNotice("Brightness did not change. Press OK for display settings.");}
        },180);
      }
    }catch(RuntimeException error){android.util.Log.w("AnsubBrightness","Brightness write unavailable: "+error.getClass().getSimpleName());refreshBrightness();brightnessNotice("Brightness cannot be adjusted here. Press OK for display settings.");}
  }
  private void brightnessSettings(){
    if(nativeBacklightOnly()){picture();return;}
    refreshBrightness();
    if(brightnessValue>=0&&!brightnessAutomatic&&!brightnessWritable&&Build.VERSION.SDK_INT>=23){
      Intent permission=new Intent(Settings.ACTION_MANAGE_WRITE_SETTINGS,Uri.parse("package:"+host.getPackageName()));
      close(()->{try{host.startActivity(permission);}catch(RuntimeException ignored){
        try{Method m=host.getClass().getDeclaredMethod("openBrightness");m.setAccessible(true);m.invoke(host);}catch(Exception e){
          try{host.startActivity(new Intent(Settings.ACTION_DISPLAY_SETTINGS));}catch(RuntimeException unavailable){Toast.makeText(host,"Display settings unavailable",Toast.LENGTH_SHORT).show();}
        }
      }});
    }else picture();
  }
  private Tile brightnessTile(int x,int y,int w,int h){
    Tile tile=tile(x,y,w,h,"brightness","Brightness","",this::brightnessSettings);
    brightness=tile;refreshBrightness();return tile;
  }
  void mediaKey(int code){
    if(audio==null)return;audio.dispatchMediaKeyEvent(new KeyEvent(KeyEvent.ACTION_DOWN,code));audio.dispatchMediaKeyEvent(new KeyEvent(KeyEvent.ACTION_UP,code));
    surface.postDelayed(()->{if(media!=null)media.invalidate();if(play!=null)play.invalidate();},250);
  }
  String mem(){ActivityManager.MemoryInfo m=new ActivityManager.MemoryInfo();((ActivityManager)host.getSystemService(Context.ACTIVITY_SERVICE)).getMemoryInfo(m);return (m.availMem>>20)+" MB free";}
  void memory(Tile t){
    new PopupMotion.Builder(host).setTitle("Free up memory?").setMessage("Close eligible background apps using your launcher's existing memory action.").setNegativeButton("Cancel",null).setPositiveButton("Free memory",(d,w)->{
      try{Method m=host.getClass().getDeclaredMethod("freeMemory");m.setAccessible(true);m.invoke(host);t.sub=mem();t.invalidate();}catch(Exception e){Toast.makeText(host,"Memory action unavailable",Toast.LENGTH_SHORT).show();}
    }).show();
  }
  private void afterClose(Runnable action){close(()->new Handler(Looper.getMainLooper()).postDelayed(action,150));}
  private void more(){afterClose(()->show(host,true));}
  private void launcherSettingsShortcut(Tile tile){
    quickSelectionShortcut(tile,"Standby",()->afterClose(()->StandbyDream.preview(host)),()->afterClose(()->ClockStylePicker.show(host)));
    tile.setContentDescription("Standby. Press OK to preview; hold OK for launcher settings");
    if(Build.VERSION.SDK_INT>=26)tile.setTooltipText("Hold OK for launcher settings");
  }
  private void powerOptions(){
    new PopupMotion.Builder(host).setTitle("Power options").setItems(new String[]{"Sleep timer / Auto power off","Start screen saver"},(d,idx)->{if(idx==0)openSetting("android.settings.TIMER_SETTINGS");else openSetting("com.google.android.pano.action.SLEEP");}).setNegativeButton("Cancel",null).show();
  }
  private String dndState(){
    NotificationManager manager=(NotificationManager)host.getSystemService(Context.NOTIFICATION_SERVICE);
    try{if(manager!=null&&manager.isNotificationPolicyAccessGranted())return manager.getCurrentInterruptionFilter()==NotificationManager.INTERRUPTION_FILTER_ALL?"Off":"On";}catch(Exception ignored){}
    return "Unavailable on TV";
  }
  private void dnd(){
    NotificationManager manager=(NotificationManager)host.getSystemService(Context.NOTIFICATION_SERVICE);
    try {if(manager!=null&&manager.isNotificationPolicyAccessGranted()){int f=manager.getCurrentInterruptionFilter();manager.setInterruptionFilter(f==NotificationManager.INTERRUPTION_FILTER_ALL?NotificationManager.INTERRUPTION_FILTER_PRIORITY:NotificationManager.INTERRUPTION_FILTER_ALL);return;}}catch(Exception ignored){}
    Toast.makeText(host,"This TV does not expose Do Not Disturb controls to the launcher.",Toast.LENGTH_LONG).show();
  }
  private void inputOptions(){
    try{
      Method list=host.getClass().getDeclaredMethod("hdmiInputs");list.setAccessible(true);
      Method label=host.getClass().getDeclaredMethod("inputLabel",android.media.tv.TvInputInfo.class);label.setAccessible(true);
      Method open=host.getClass().getDeclaredMethod("openInput",String.class);open.setAccessible(true);
      java.util.List<?> raw=(java.util.List<?>)list.invoke(host);java.util.ArrayList<String> labels=new java.util.ArrayList<>(),ids=new java.util.ArrayList<>();
      for(Object o:raw)if(o instanceof android.media.tv.TvInputInfo){android.media.tv.TvInputInfo info=(android.media.tv.TvInputInfo)o;labels.add(String.valueOf(label.invoke(host,info)));ids.add(info.getId());}
      if(labels.isEmpty()){openSetting(Settings.ACTION_SETTINGS);return;}
      new PopupMotion.Builder(host).setTitle("TV Inputs").setItems(labels.toArray(new String[0]),(d,i)->close(()->{try{open.invoke(host,ids.get(i));}catch(Exception e){Toast.makeText(host,"Input unavailable",Toast.LENGTH_SHORT).show();}})).setNegativeButton("Cancel",null).show();
    }catch(Exception ex){openSetting(Settings.ACTION_SETTINGS);}
  }
  private void startMemoryClean(Tile t){
    if(t.cleanState!=0||disposed)return;
    new PopupMotion.Builder(host).setTitle("Clean memory?").setMessage("Close eligible background apps. Your current launcher is kept open.").setNegativeButton("Cancel",null).setPositiveButton("Clean",(d,w)->{
      t.cleanState=1;t.cleanStart=SystemClock.uptimeMillis();t.invalidate();
      new Thread(()->{
        int count=-1;
        try{Method m=host.getClass().getDeclaredMethod("freeMemory");m.setAccessible(true);count=((Number)m.invoke(host)).intValue();}catch(Exception e){android.util.Log.e("AnsubGlass","Memory clean",e);}
        final int requested=count;host.runOnUiThread(()->{long elapsed=SystemClock.uptimeMillis()-t.cleanStart;new Handler(Looper.getMainLooper()).postDelayed(()->{
          if(disposed)return;t.cleanState=requested>=0?2:0;t.invalidate();
          if(requested>=0){Toast.makeText(host,"Cleanup requested for "+requested+" eligible apps. "+mem(),Toast.LENGTH_SHORT).show();new Handler(Looper.getMainLooper()).postDelayed(()->{if(!disposed){t.cleanState=0;t.invalidate();}},1200);}
          else Toast.makeText(host,"Memory cleanup unavailable",Toast.LENGTH_SHORT).show();
        },Math.max(0,1050-elapsed));});
      },"AnsubMemoryClean").start();
    }).show();
  }
  private void openPrimary(){
    // Keep the top-right close target clear; the panel begins just below it.
    int x=sw-px(690),top=px(164),gap=px(16),cw=px(302),row=px(128),right=x+cw+gap;
    Tile power=tile(x,top,cw,2*row+gap,"bigDisplay","Picture Mode","Picture settings",this::picture);displaySelectionShortcut(power);
    network=tile(right,top,cw,row,"wifi","Wi-Fi",wifi(),()->openSetting(Settings.ACTION_WIFI_SETTINGS));networkSelectionShortcut(network,true);
    Tile focus=tile(right,top+row+gap,cw,row,"bluetooth","Bluetooth","Pair devices",()->openSetting("android.bluetooth.devicepicker.action.LAUNCH"));networkSelectionShortcut(focus,false);
    int y3=top+2*(row+gap);
    Tile audioTile=tile(x,y3,cw,row,"standby","Standby","Hold OK to edit",()->afterClose(()->StandbyDream.preview(host)));launcherSettingsShortcut(audioTile);
    Tile timer=tile(right,y3,cw,row,"timer","Sleep Timer","TV settings",()->openSetting("android.settings.TIMER_SETTINGS"));
    int y4=y3+row+gap,diam=px(140),span=(2*cw+gap-diam)/3;
    Tile game=tile(x,y4,diam,diam,"clean","","",null);game.setContentDescription("Clean memory");game.setFocusable(true);game.setOnClickListener(v->startMemoryClean(game));if(Build.VERSION.SDK_INT>=26)game.setTooltipText("Clean memory");
    Tile access=tile(x+span,y4,diam,diam,"audio","","",()->openSetting(Settings.ACTION_SOUND_SETTINGS));access.setContentDescription("Audio settings");
    Tile guard=tile(x+2*span,y4,diam,diam,"input","","",this::inputOptions);guard.setContentDescription("TV inputs");
    Tile search=tile(x+3*span,y4,diam,diam,"wallpaper","","",()->close(()->WallpaperPicker.show(host)));search.setContentDescription("Wallpaper");if(Build.VERSION.SDK_INT>=26)search.setTooltipText("Wallpaper");
    Tile extras=brightnessTile(x,y4+diam+gap,2*cw+gap,px(118));
    int bottom=y4+diam+gap+px(118)+gap;
    Tile apps=tile(x,bottom,cw,px(92),"apps","Apps","Add to Home",()->afterClose(()->{try{Method m=host.getClass().getDeclaredMethod("showAddMenu",int.class);m.setAccessible(true);m.invoke(host,-1);}catch(Exception ex){Toast.makeText(host,"App picker unavailable",Toast.LENGTH_SHORT).show();}}));
    Tile tv=tile(right,bottom,cw,px(92),"settings","Settings","TV settings",()->openSetting(Settings.ACTION_SETTINGS));
    if(optionalLarge(largeType))createOptionalLarge(largeType,x,top,cw,2*row+gap);
    for(Tile t:items)t.setId(View.generateViewId());
    link(power,0,audioTile,network,0);link(network,0,focus,0,power);link(focus,network,timer,0,power);link(audioTile,power,game,timer,0);link(timer,focus,guard,0,audioTile);
    link(game,audioTile,extras,access,0);link(access,audioTile,extras,guard,game);link(guard,timer,extras,search,access);link(search,timer,extras,0,guard);link(extras,access,apps,0,0);link(apps,extras,0,tv,0);link(tv,extras,0,0,apps);
    extras.setNextFocusLeftId(extras.getId());extras.setNextFocusRightId(extras.getId());
    if(editing){
      if(optionalLarge(largeType))positionOptionalEditor();else swapLargePosition(DEFAULT_LARGE,largeType);
      prepareEditor();Tile first=findControl(largeType);finishOpen(first==null?network:first);
    }
    else if(!hidden.isEmpty()||optionalLarge(largeType)){finishOpen(compactPrimary());}
    else {if(!DEFAULT_LARGE.equals(largeType)){swapLargePosition(DEFAULT_LARGE,largeType);clearFocusLinks();}finishOpen(network);}
  }
  private String controlLabel(Tile t){
    switch(t.type){case "clean":return "Clean memory";case "audio":return "Audio settings";case "input":return "TV inputs";case "wallpaper":return "Wallpaper";default:return t.title;}
  }
  private Tile findControl(String type){for(Tile t:items)if(t.type.equals(type))return t;return null;}
  private void clearFocusLinks(){for(Tile t:items){t.setNextFocusUpId(View.NO_ID);t.setNextFocusDownId(View.NO_ID);t.setNextFocusLeftId(View.NO_ID);t.setNextFocusRightId(View.NO_ID);}if(brightness!=null&&!editing){brightness.setNextFocusLeftId(brightness.getId());brightness.setNextFocusRightId(brightness.getId());}}
  private void swapLargePosition(String old,String next){
    if(old.equals(next))return;
    Tile a=findControl(old),b=findControl(next);if(a==null||b==null)return;
    FrameLayout.LayoutParams ap=(FrameLayout.LayoutParams)a.getLayoutParams(),bp=(FrameLayout.LayoutParams)b.getLayoutParams();
    int ax=a.gx,ay=a.gy,aw=ap.width,ah=ap.height,bx=b.gx,by=b.gy,bw=bp.width,bh=bp.height;
    moveTile(a,bx,by,bw,bh);moveTile(b,ax,ay,aw,ah);
  }
  private boolean optionalLarge(String key){return "nowPlaying".equals(key)||"mirror".equals(key);}
  private void createOptionalLarge(String key,int x,int y,int w,int h){
    if(key.equals("nowPlaying"))tile(x,y,w,h,key,"Now Playing","Media controls",()->afterClose(()->NowPlaying.openFromControlCenter(host)));
    else if(key.equals("mirror"))tile(x,y,w,h,key,"Screen Mirroring","Cast your screen",()->openSetting(Settings.ACTION_CAST_SETTINGS));
  }
  private void positionOptionalEditor(){
    Tile base=findControl(DEFAULT_LARGE),source=findControl(largeSource);
    if(source!=null&&base!=null&&source!=base){
      FrameLayout.LayoutParams p=(FrameLayout.LayoutParams)source.getLayoutParams();
      moveTile(base,source.gx,source.gy,p.width,p.height);source.setVisibility(View.GONE);source.setFocusable(false);
    }else if(base!=null){base.setVisibility(View.GONE);base.setFocusable(false);}
  }
  private void persistEditor(){
    host.getSharedPreferences(CONTROL_PREFS,Context.MODE_PRIVATE).edit().putStringSet(HIDDEN_KEY,new HashSet<>(hidden)).putString(LARGE_KEY,largeType).putString(LARGE_SOURCE_KEY,largeSource).apply();
  }
  private void refreshEditor(){afterClose(()->show(host,false,true));}
  private void chooseLargeWidget(){
    ArrayList<String> choices=new ArrayList<>(),labels=new ArrayList<>();
    for(String key:LARGE_TYPES){
      if(key.equals(largeType))continue;
      Tile t=findControl(key);
      if(optionalLarge(key)){choices.add(key);labels.add(key.equals("nowPlaying")?"Now Playing":"Screen Mirroring");}
      else if(t!=null&&hidden.contains(key)){choices.add(key);labels.add(controlLabel(t));}
    }
    if(choices.isEmpty()){Toast.makeText(host,"Remove a control first to make it available here.",Toast.LENGTH_SHORT).show();return;}
    new PopupMotion.Builder(host).setTitle("Choose large widget").setItems(labels.toArray(new String[0]),(d,i)->{
      String next=choices.get(i),previous=largeType;
      if(!optionalLarge(previous))hidden.add(previous);else hidden.remove(previous);
      if(optionalLarge(next)&&!optionalLarge(previous))largeSource=previous;
      else if(!optionalLarge(next))largeSource=DEFAULT_LARGE;
      largeType=next;hidden.remove(next);persistEditor();refreshEditor();
    }).setNegativeButton("Cancel",null).show();
  }
  private void startEditBounce(){
    if(!editing||disposed||closing||editBounce!=null||(Build.VERSION.SDK_INT>=26&&!ValueAnimator.areAnimatorsEnabled()))return;
    editBounce=ValueAnimator.ofFloat(0,1);editBounce.setDuration(1100);editBounce.setRepeatCount(ValueAnimator.INFINITE);editBounce.setInterpolator(new LinearInterpolator());
    editBounce.addUpdateListener(a->{float phase=(float)a.getAnimatedValue();for(int i=0;i<items.size();i++){
      Tile t=items.get(i);double wave=Math.sin(Math.PI*((phase+i*.13)%1));t.setTranslationY((float)(-px(4)*wave*wave));
    }});editBounce.start();
  }
  private void stopEditBounce(){if(editBounce!=null){editBounce.removeAllUpdateListeners();editBounce.cancel();editBounce=null;}for(Tile t:items)t.setTranslationY(0);}
  private void updateEditorTile(Tile t){
    boolean off=hidden.contains(t.type);
    t.setAlpha(off?.46f:1f);
    t.setContentDescription(controlLabel(t)+(off?". Hidden. Press OK to add.":". Visible. Press OK to remove.")+(t.type.equals(largeType)?" Hold OK to change large widget.":""));
    t.normalCache=null;t.focusCache=null;t.invalidate();
  }
  private void prepareEditor(){
    int x=sw-px(690);
    TextView heading=new TextView(host);
    heading.setText("Edit Control Center");heading.setTextColor(WHITE);heading.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(31));
    heading.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));
    heading.setGravity(Gravity.CENTER_VERTICAL);
    place(heading,x,px(96),px(514),px(38));
    for(Tile t:items){
      t.setOnKeyListener(null);t.setOnLongClickListener(null);t.setLongClickable(false);
      t.setOnClickListener(v->{
        if(hidden.contains(t.type))hidden.remove(t.type);
        else{
          int visible=0;for(Tile item:items)if(!hidden.contains(item.type)&&item.getVisibility()==View.VISIBLE)visible++;
          if(visible<=1){Toast.makeText(host,"Keep at least one control",Toast.LENGTH_SHORT).show();return;}
          hidden.add(t.type);
        }
        persistEditor();updateEditorTile(t);
      });
      if(t.type.equals(largeType)){
        t.setLongClickable(true);t.setOnLongClickListener(v->{if(!closing&&!disposed)chooseLargeWidget();return true;});
        t.setOnKeyListener(new View.OnKeyListener(){
          long down=-1;int pressedKey=-1;
          @Override public boolean onKey(View v,int key,KeyEvent e){
            if(key!=KeyEvent.KEYCODE_DPAD_CENTER&&key!=KeyEvent.KEYCODE_ENTER&&key!=KeyEvent.KEYCODE_NUMPAD_ENTER&&key!=KeyEvent.KEYCODE_BUTTON_A&&key!=KeyEvent.KEYCODE_BUTTON_SELECT)return false;
            if(e.getAction()==KeyEvent.ACTION_DOWN&&e.getRepeatCount()==0){down=e.getDownTime();pressedKey=key;v.setPressed(true);}
            else if(e.getAction()==KeyEvent.ACTION_UP){
              boolean same=down==e.getDownTime()&&pressedKey==key&&!e.isCanceled();boolean held=same&&e.getEventTime()-down>=ViewConfiguration.getLongPressTimeout();down=-1;pressedKey=-1;v.setPressed(false);
              if(same&&!closing&&!disposed){if(held)v.performLongClick();else v.performClick();}
            }return true;
          }
        });
      }
      updateEditorTile(t);
    }
    View reset=editorButton("Reset",()->{
      boolean layoutChanged=!DEFAULT_LARGE.equals(largeType);largeType=largeSource=DEFAULT_LARGE;hidden.clear();persistEditor();
      if(layoutChanged)refreshEditor();else for(Tile t:items)updateEditorTile(t);
    });
    place(reset,x+px(181),px(998),px(260),px(60));
    for(Tile t:items){t.setNextFocusUpId(View.NO_ID);t.setNextFocusDownId(View.NO_ID);t.setNextFocusLeftId(View.NO_ID);t.setNextFocusRightId(View.NO_ID);}
  }
  private View editorButton(String label,Runnable action){
    TextView t=new TextView(host);t.setText(label);t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(26));
    t.setTextColor(WHITE);t.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));t.setGravity(Gravity.CENTER);
    t.setId(View.generateViewId());t.setFocusable(true);t.setFocusableInTouchMode(true);t.setClickable(true);
    t.setOnClickListener(v->action.run());
    t.setOnFocusChangeListener((v,f)->styleEditorButton(t,f));styleEditorButton(t,false);
    return t;
  }
  private void styleEditorButton(TextView t,boolean focused){
    android.graphics.drawable.GradientDrawable d=new android.graphics.drawable.GradientDrawable();d.setCornerRadius(px(30));
    d.setColor(focused?0xb24d5963:0x80313539);if(focused)d.setStroke(px(3),WHITE);t.setBackground(d);V4Edge.apply(t,30);
  }
  private void moveTile(Tile t,int x,int y,int w,int h){
    t.gx=x;t.gy=y;t.normalCache=null;t.focusCache=null;t.cachedVeil=-1;
    FrameLayout.LayoutParams p=(FrameLayout.LayoutParams)t.getLayoutParams();p.leftMargin=x-surfaceLeft;p.topMargin=y;p.width=w;p.height=h;t.setLayoutParams(p);
  }
  private Tile compactPrimary(){
    int x=sw-px(690),y=px(164),gap=px(16),cw=px(302),row=px(128),right=x+cw+gap,width=2*cw+gap;
    ArrayList<Tile> regular=new ArrayList<>(),circles=new ArrayList<>(),bottom=new ArrayList<>();
    Tile display=null,bright=null,first=null;
    for(Tile t:items){
      t.setNextFocusUpId(View.NO_ID);t.setNextFocusDownId(View.NO_ID);t.setNextFocusLeftId(View.NO_ID);t.setNextFocusRightId(View.NO_ID);
      if(hidden.contains(t.type)){t.setVisibility(View.GONE);t.setFocusable(false);continue;}
      if(first==null||t.type.equals("wifi"))first=t;
      if(t.type.equals(largeType)){display=t;continue;}
      String group=t.type.equals(DEFAULT_LARGE)&&!DEFAULT_LARGE.equals(largeType)?largeType:t.type;
      switch(group){case "brightness":bright=t;break;
        case "clean":case "audio":case "input":case "wallpaper":circles.add(t);break;
        case "apps":case "settings":bottom.add(t);break;default:regular.add(t);break;}
    }
    if(display!=null){
      if(regular.size()>=2){moveTile(display,x,y,cw,2*row+gap);moveTile(regular.remove(0),right,y,cw,row);moveTile(regular.remove(0),right,y+row+gap,cw,row);y+=2*(row+gap);}
      else {moveTile(display,x,y,cw,2*row+gap);if(!regular.isEmpty())moveTile(regular.remove(0),right,y,cw,row);y+=2*(row+gap);}
    }
    for(int i=0;i<regular.size();i+=2){moveTile(regular.get(i),x,y,cw,row);if(i+1<regular.size())moveTile(regular.get(i+1),right,y,cw,row);y+=row+gap;}
    if(!circles.isEmpty()){int diam=px(140),span=circles.size()==1?0:(width-diam)/(circles.size()-1);
      int start=circles.size()==1?x+(width-diam)/2:x;for(int i=0;i<circles.size();i++)moveTile(circles.get(i),start+i*span,y,diam,diam);y+=diam+gap;}
    if(bright!=null){moveTile(bright,x,y,width,px(118));y+=px(118)+gap;bright.setNextFocusLeftId(bright.getId());bright.setNextFocusRightId(bright.getId());}
    for(int i=0;i<bottom.size();i++)moveTile(bottom.get(i),x+i*(cw+gap),y,cw,px(92));
    if(first==null){hidden.clear();for(Tile t:items){t.setVisibility(View.VISIBLE);t.setFocusable(true);}return network;}
    return first;
  }
  private void open(){if(!advanced){openPrimary();return;}
    int x=sw-px(690),y=px(80);
    TextView heading=new TextView(host);heading.setText("More Controls");heading.setTextColor(WHITE);heading.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(39));heading.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));heading.setGravity(Gravity.CENTER_VERTICAL);
    place(heading,x,y,px(622),px(64)); 
    int top=y+px(84),gap=px(16),cw=px(302),row=px(128),rh=px(270),right=x+cw+gap; 
    network=tile(x,top,cw,row,"wifi","Wi-Fi",wifi(),()->openSetting(Settings.ACTION_WIFI_SETTINGS));networkSelectionShortcut(network,true);
    Tile bt=tile(x,top+row+gap,cw,row,"bluetooth","Bluetooth","Settings",()->openSetting(Settings.ACTION_BLUETOOTH_SETTINGS));networkSelectionShortcut(bt,false);
    media=tile(right,top,cw,rh,"media","Media","",null);media.setFocusable(false);media.setClickable(false);
    int btn=px(76),mediaY=top+rh-px(90);
    Tile prev=tile(right+px(18),mediaY,btn,btn,"prev","","",()->mediaKey(KeyEvent.KEYCODE_MEDIA_PREVIOUS));prev.small=true;
    play=tile(right+px(113),mediaY,btn,btn,"play","","",()->mediaKey(KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE));play.small=true;
    Tile next=tile(right+px(208),mediaY,btn,btn,"next","","",()->mediaKey(KeyEvent.KEYCODE_MEDIA_NEXT));next.small=true;
    int y3=top+2*(row+gap);
    Tile input=tile(x,y3,cw,row,"input","Inputs","HDMI / TV",()->openSetting("com.google.android.intent.action.CONNECT_INPUT"));
    Tile cast=tile(right,y3,row,row,"cast","","",()->openSetting(Settings.ACTION_CAST_SETTINGS));cast.setContentDescription("Screen mirroring"); 
    Tile settings=tile(right+cw-row,y3,row,row,"settings","","",()->openSetting(Settings.ACTION_SETTINGS));
    int y4=y3+row+gap;
    Tile mem=tile(x,y4,cw,row,"memory","Memory",mem(),null);mem.setOnClickListener(v->memory(mem));mem.setFocusable(true);
    Tile sound=tile(right,y4,cw,row,"sound","Sound","Settings",()->openSetting(Settings.ACTION_SOUND_SETTINGS));
    int y5=y4+row+gap;
    Tile disp=tile(x,y5,2*cw+gap,px(104),"display","Picture Mode","Picture and brightness settings",this::picture);displaySelectionShortcut(disp);
    brightnessTile(x,y5+px(116),2*cw+gap,px(118));
    for(Tile t:items)t.setId(View.generateViewId());
    link(network,0,bt,prev,0);link(bt,network,input,play,0);link(input,bt,mem,cast,0);link(mem,input,disp,sound,0);
    link(prev,0,cast,play,network);link(play,0,cast,next,prev);link(next,0,settings,0,play);
    link(cast,play,sound,settings,input);link(settings,next,sound,0,cast);link(sound,cast,disp,0,mem);
    link(disp,mem,brightness,0,0);link(brightness,disp,0,0,0);brightness.setNextFocusLeftId(brightness.getId());brightness.setNextFocusRightId(brightness.getId());
    finishOpen(network);
  }
  private void finishOpen(Tile first){
    if(!editing&&!advanced){
      int bottom=0;
      for(Tile t:items)if(t.getVisibility()==View.VISIBLE){FrameLayout.LayoutParams lp=(FrameLayout.LayoutParams)t.getLayoutParams();bottom=Math.max(bottom,lp.topMargin+lp.height);}
      TextView hint=new TextView(host);hint.setText("Hold Control Center logo to edit");hint.setTextColor(0xffdedede);
      hint.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(18));hint.setGravity(Gravity.CENTER);hint.setSingleLine(true);
      place(hint,sw-px(690),Math.min(bottom+px(8),sh-px(33)),px(622),px(30));
    }
    Window w=dialog.getWindow();w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
    w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    surface.setPivotX(sw-px(116)-surfaceLeft);surface.setPivotY(px(112));
    presentMotion();
    dialog.show();UiSound.attach(dialog);startBrightnessObserver(); w.setLayout(sw,sh); w.setGravity(Gravity.TOP|Gravity.LEFT);
    View closeButton=new View(host){final Paint p=new Paint(3);@Override protected void onDraw(Canvas c){if(isFocused()){p.setColor(0xeaffffff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(px(3));c.drawCircle(getWidth()/2f,getHeight()/2f,Math.min(getWidth(),getHeight())/2f-px(2),p);}}};
    FrameLayout.LayoutParams cb=new FrameLayout.LayoutParams(px(78),px(78));cb.leftMargin=sw-px(155);cb.topMargin=px(73);container.addView(closeButton,cb);closeButton.setId(View.generateViewId());closeButton.setFocusable(true);closeButton.setFocusableInTouchMode(true);closeButton.setClickable(true);closeButton.setContentDescription(editing?"Close Control Center editor":"Control Center. Press OK to close; hold OK to edit");closeButton.setOnClickListener(v->close(null));
    if(!editing&&!advanced){
      closeButton.setLongClickable(true);
      closeButton.setOnLongClickListener(v->{if(!closing&&!disposed)afterClose(()->show(host,false,true));return true;});
      closeButton.setOnKeyListener(new View.OnKeyListener(){
        long down=-1;int pressedKey=-1;
        @Override public boolean onKey(View v,int key,KeyEvent e){
          if(key!=KeyEvent.KEYCODE_DPAD_CENTER&&key!=KeyEvent.KEYCODE_ENTER&&key!=KeyEvent.KEYCODE_NUMPAD_ENTER&&key!=KeyEvent.KEYCODE_BUTTON_A&&key!=KeyEvent.KEYCODE_BUTTON_SELECT)return false;
          if(e.getAction()==KeyEvent.ACTION_DOWN&&e.getRepeatCount()==0){down=e.getDownTime();pressedKey=key;v.setPressed(true);}
          else if(e.getAction()==KeyEvent.ACTION_UP){boolean same=down==e.getDownTime()&&pressedKey==key&&!e.isCanceled();boolean held=same&&e.getEventTime()-down>=ViewConfiguration.getLongPressTimeout();down=-1;pressedKey=-1;v.setPressed(false);if(same&&!closing&&!disposed){if(held)v.performLongClick();else v.performClick();}}
          return true;
        }
      });
    }
    closeButton.setOnFocusChangeListener((v,f)->v.invalidate());closeButton.setNextFocusDownId(first.getId());first.setNextFocusUpId(closeButton.getId());
    first.setFocusableInTouchMode(true);first.requestFocusFromTouch();first.requestFocus();first.postDelayed(()->{if(!closing&&!disposed&&(dialog.getCurrentFocus()==null||dialog.getCurrentFocus()==closeButton)){first.requestFocusFromTouch();first.requestFocus();}},100);
    animatePopup(true,null);startEditBounce();
  }
  // Port of Scarfari's DownloadsRevealMotion: 180 ms subtle spring, faster close, independent Gaussian fade.
  static double clamp(double x,double lo,double hi){return Math.max(lo,Math.min(hi,x));}
  static double[] spring(double from,double v,boolean opening,double sec){
    double target=opening?1:-.48;if(sec<=0)return new double[]{from,v};if(sec>=.300)return new double[]{target,0};
    double f=2*Math.PI/.300,z=opening?.74:.97,a=f*z,b=f*Math.sqrt(1-z*z),x=from-target,c=(v+a*x)/b;
    double co=Math.cos(b*sec),si=Math.sin(b*sec),ex=Math.exp(-a*sec),wave=x*co+c*si;
    double d=ex*wave,speed=ex*(b*(-x*si+c*co)-a*wave);
    if(sec>.225){double u=(sec-.225)/.075,q=1-u*u*(3-2*u),rate=-6*u*(1-u)/.075;speed=speed*q+d*rate;d*=q;}
    return new double[]{target+d,speed};
  }
  private void close(Runnable after){if(closing||disposed)return;closing=true;stopEditBounce();animatePopup(false,after);}
  private void presentMotion(){
    float sc=(float)(.94+.06*clamp(phase,-.48,1.1));
    surface.setScaleX(sc);surface.setScaleY(sc);
    surface.setAlpha((float)(.80+.20*clamp(phase,0,1)));
    dimLayer.setAlpha(frost);
    // The tile display lists remain unchanged throughout the spring. Transform only the surface.
  }
  private void animatePopup(boolean opening,Runnable after){
    if(motion!=null){motion.cancel();motion=null;}
    if(Build.VERSION.SDK_INT>=26&&!ValueAnimator.areAnimatorsEnabled()){
      phase=opening?1:-.48;velocity=0;frostProgress=frost=opening?1:0;presentMotion();if(!opening){dialog.dismiss();if(after!=null)after.run();}return;
    }
    final double from=phase,v=velocity;final float ff=frostProgress;final long start=SystemClock.uptimeMillis();
    motion=ValueAnimator.ofFloat(0,1);motion.setDuration(opening?180:140);motion.setInterpolator(new LinearInterpolator());
    motion.addUpdateListener(anim->{
      if(disposed)return;
      float u=Math.min(1,Math.max(anim.getAnimatedFraction(),(SystemClock.uptimeMillis()-start)/(opening?180f:140f)));
      double[] sv=spring(from,v,opening,u*.300);phase=sv[0];velocity=sv[1];float raw=ff+((opening?1:0)-ff)*u;frostProgress=raw;frost=raw*raw*(3-2*raw);presentMotion();
    });
    motion.addListener(new android.animation.AnimatorListenerAdapter(){boolean cancelled;
      @Override public void onAnimationCancel(android.animation.Animator a){cancelled=true;}
      @Override public void onAnimationEnd(android.animation.Animator a){if(cancelled||disposed)return;phase=opening?1:-.48;velocity=0;frostProgress=frost=opening?1:0;presentMotion();if(!opening){surface.setVisibility(View.INVISIBLE);dialog.dismiss();if(after!=null)after.run();}}
    });
    motion.start();
  }
  void link(Tile t,Object up,Object down,Object right,Object left){
    if(up instanceof Tile)t.setNextFocusUpId(((Tile)up).getId());if(down instanceof Tile)t.setNextFocusDownId(((Tile)down).getId());if(right instanceof Tile)t.setNextFocusRightId(((Tile)right).getId());if(left instanceof Tile)t.setNextFocusLeftId(((Tile)left).getId());
  }
  void place(View v,int x,int y,int w,int h){FrameLayout.LayoutParams p=new FrameLayout.LayoutParams(w,h);p.leftMargin=x-surfaceLeft;p.topMargin=y;surface.addView(v,p);}
  Tile tile(int x,int y,int w,int h,String type,String title,String sub,Runnable action){
    Tile t=new Tile(x,y,type,title,sub);place(t,x,y,w,h);items.add(t);if(action!=null){t.setOnClickListener(v->action.run());t.setFocusable(true);}return t;
  }
  private class Tile extends View {
    int gx,gy;final String type,title;String sub;boolean small;int cleanState=0;long cleanStart=0;final Paint p=new Paint(3),rasterPaint=new Paint(3);int cachedVeil=-1;Bitmap normalCache,focusCache;String cacheText;int cacheVolume=-1,cacheClean=-1,cacheW=-1,cacheH=-1;
    Tile(int x,int y,String type,String title,String sub){super(host);gx=x;gy=y;this.type=type;this.title=title;this.sub=sub;
      setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription(title.isEmpty()?type:title+", "+sub);
      setOnFocusChangeListener((v,f)->{invalidate();v.animate().scaleX(f?1.035f:1f).scaleY(f?1.035f:1f).setDuration(150).setInterpolator(new DecelerateInterpolator()).start();});
    }
    @Override public boolean onKeyDown(int key,KeyEvent e){
      if(!editing&&type.equals("brightness")&&brightnessArrow(key,e))return true;return super.onKeyDown(key,e);
    }
    @Override public boolean onKeyUp(int key,KeyEvent event){
      if(!editing&&type.equals("brightness")&&brightnessArrow(key,event))return true;return super.onKeyUp(key,event);
    }
    int brightVeil(){
      if(blurred==null||blurred.isRecycled())return 0;
      float peak=0;
      for(int iy=0;iy<5;iy++)for(int ix=0;ix<5;ix++){
        int bx=Math.max(0,Math.min(blurred.getWidth()-1,Math.round((gx+(ix+.5f)*getWidth()/5f)*blurred.getWidth()/sw)));
        int by=Math.max(0,Math.min(blurred.getHeight()-1,Math.round((gy+(iy+.5f)*getHeight()/5f)*blurred.getHeight()/sh)));
        int c=blurred.getPixel(bx,by);float l=(.2126f*Color.red(c)+.7152f*Color.green(c)+.0722f*Color.blue(c))/255f;peak=Math.max(peak,l);
      }
      return (int)(Math.max(0,Math.min(1,(peak-.25f)/.65f))*96);
    }
    void color(int c){p.reset();p.setAntiAlias(true);p.setFilterBitmap(true);p.setColor(c);}
    int a(int a,int r,int g,int b){return Color.argb(a,r,g,b);}
    @Override protected void onDraw(Canvas real){
      if(getWidth()<2||getHeight()<2)return;
      int value=type.equals("brightness")?brightnessValue:-1;
      if(cacheW!=getWidth()||cacheH!=getHeight()||cacheClean!=cleanState||cacheVolume!=value||!java.util.Objects.equals(cacheText,sub)){
        normalCache=null;focusCache=null;cacheW=getWidth();cacheH=getHeight();cacheText=sub;cacheClean=cleanState;cacheVolume=value;
      }
      if(cleanState==1||type.equals("media")){drawContent(real);return;}
      boolean focused=isFocused();Bitmap image=focused?focusCache:normalCache;
      String textureKey=backdropKey+":"+gx+":"+gy+":"+getWidth()+":"+getHeight()+":"+type+":"+title+":"+sub+":"+focused+":"+value+":"+cleanState+":"+editing+":"+largeType;
      if(image==null)image=TILE_TEXTURES.get(textureKey);
      if(image==null){
        try{int w=Math.max(2,Math.round(getWidth()*.75f)),h=Math.max(2,Math.round(getHeight()*.75f));
          image=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);Canvas buffer=new Canvas(image);buffer.scale(w/(float)getWidth(),h/(float)getHeight());drawContent(buffer);TILE_TEXTURES.put(textureKey,image);if(focused)focusCache=image;else normalCache=image;
        }catch(RuntimeException|OutOfMemoryError e){drawContent(real);return;}
      }
      rasterPaint.setColor(Color.WHITE);real.drawBitmap(image,null,new Rect(0,0,getWidth(),getHeight()),rasterPaint);
      if(editing){boolean off=hidden.contains(type);float radius=px(19),cx=getWidth()-px(23),cy=px(23);
        Paint badge=new Paint(Paint.ANTI_ALIAS_FLAG);badge.setColor(off?0xff51cf86:0xffe9e9e9);real.drawCircle(cx,cy,radius,badge);
        badge.setColor(0xff25282d);badge.setStrokeWidth(px(3));badge.setStrokeCap(Paint.Cap.ROUND);real.drawLine(cx-px(8),cy,cx+px(8),cy,badge);
        if(off)real.drawLine(cx,cy-px(8),cx,cy+px(8),badge);
      }
    }
    private void drawContent(Canvas real){
      real.save();real.scale(s,s);float w=getWidth()/s,h=getHeight()/s;float radius=small?h/2:(type.equals("media")||type.equals("power")||type.equals("bigDisplay")?42:(type.equals("display")||type.equals("brightness")||type.equals("more")?34:(title.isEmpty()&&Math.abs(w-h)<4?h/2:Math.min(62,h/2))));
      RectF r=new RectF(1.8f,1.8f,w-1.8f,h-1.8f);Path path=new Path();path.addRoundRect(r,radius,radius,Path.Direction.CW);
      // Scarfari V4: quiet 6 px / 3% downward shadow; one pane, mirrored top/bottom rim, dark sides.
      color(a(8,0,0,0));real.drawRoundRect(new RectF(0,3,w,h+3),radius,radius,p);
      real.save();real.clipPath(path);
      if(blurred!=null&&!blurred.isRecycled()){color(WHITE);p.setAlpha(255);real.drawBitmap(blurred,null,new RectF(-gx/s,-gy/s,(sw-gx)/s,(sh-gy)/s),p);}else{color(Color.rgb(37,35,34));real.drawRect(0,0,w,h,p);}
      int contrast=cachedVeil>=0?cachedVeil:(cachedVeil=brightVeil());color(WHITE);p.setAlpha(255);p.setShader(new LinearGradient(0,0,0,h,new int[]{a(107+contrast,44,42,41),a(100+contrast,35,34,33),a(106+contrast,40,39,38)},new float[]{0,.55f,1},Shader.TileMode.CLAMP));real.drawRect(0,0,w,h,p);
      color(WHITE);p.setShader(new LinearGradient(0,0,0,h,new int[]{a(9,255,255,255),0,0,a(8,255,255,255)},new float[]{0,.22f,.78f,1},Shader.TileMode.CLAMP));real.drawRect(0,0,w,h,p);
      real.restore();
      color(WHITE);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.7f);p.setShader(new LinearGradient(0,0,0,h,new int[]{a(142,255,255,255),a(35,255,255,255),a(26,255,255,255),a(125,255,255,255)},new float[]{0,.27f,.72f,1},Shader.TileMode.CLAMP));real.drawRoundRect(r,radius,radius,p);
      color(WHITE);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.25f);p.setShader(new LinearGradient(0,0,w,0,new int[]{a(140,0,0,0),0,0,a(120,0,0,0)},new float[]{0,.065f,.935f,1},Shader.TileMode.CLAMP));real.drawRoundRect(r,radius,radius,p);
      if(isFocused()){color(a(225,255,255,255));p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3.0f);real.drawRoundRect(new RectF(3.5f,3.5f,w-3.5f,h-3.5f),Math.max(5,radius-2),Math.max(5,radius-2),p);}
      if(h>=220&&w>=230&&(type.equals("power")||(!advanced&&type.equals(largeType)))){
        String glyph=type.equals(DEFAULT_LARGE)?"display":type.equals("clean")?"memory":type.equals("nowPlaying")?"music":type.equals("mirror")?"cast":type;
        String heading=controlLabel(this);String detail=sub;
        if(type.equals("clean"))detail=mem();else if(type.equals("audio"))detail="TV audio";else if(type.equals("input"))detail="HDMI / TV";else if(type.equals("wallpaper"))detail="Change wallpaper";
        if(editing&&type.equals(largeType))detail="Hold OK to change widget";
        symbol(real,glyph,w/2,h*.40f,106,WHITE);float fs=fit(heading,29,true,w-30);font(fs,true);centeredLabel(real,heading,(w-p.measureText(heading))/2,h*.75f,fs,true);
        float ds=fit(detail,21,false,w-26);font(ds,false);centeredLabel(real,detail,(w-p.measureText(detail))/2,h*.87f,ds,false);real.restore();return;
      }
      if(type.equals(DEFAULT_LARGE)){if(w<180){symbol(real,"display",w/2,h/2,50,WHITE);}else{symbol(real,"display",51,h/2,40,WHITE);pair(real,title,sub,92,h/2,w-104,27,21);}real.restore();return;}
      if(type.equals("media")){color(a(32,255,255,255));real.drawRoundRect(new RectF(23,23,97,97),19,19,p);symbol(real,"music",60,60,37,WHITE);label(real,audio!=null&&audio.isMusicActive()?"Now playing":"Not Playing",25,149,27,true);real.restore();return;}
      if(type.equals("brightness")){
        if(nativeBacklightOnly()){
          symbol(real,"sun",51,h/2,42,WHITE);pair(real,title,sub,96,h/2,w-146,27,21);
          centeredLabel(real,">",w-35,h/2,36,false);real.restore();return;
        }
        centeredLabel(real,"Brightness",28,32,27,true);
        if(!sub.isEmpty()){font(20,false);centeredLabel(real,sub,w-28-p.measureText(sub),32,20,false);}
        float f=Math.max(0,brightnessValue)/(float)BRIGHTNESS_MAX,left=79,right=w-112,cy=81;
        symbol(real,"sun",43,cy,33,WHITE);color(a(45,255,255,255));real.drawRoundRect(new RectF(left,cy-4,right,cy+4),4,4,p);
        if(brightnessValue>=0&&f>0){color(WHITE);real.drawRoundRect(new RectF(left,cy-4,left+(right-left)*f,cy+4),4,4,p);}
        centeredLabel(real,brightnessValue<0?"--":Math.round(f*100)+"%",right+14,cy,23,true);real.restore();return;
      }
      if(type.equals("display")||type.equals("more")){symbol(real,type,51,h/2,40,WHITE);pair(real,title,sub,96,h/2,w-146,27,21);centeredLabel(real,"›",w-35,h/2,36,false);real.restore();return;}
      if(title.isEmpty()){
        if(type.equals("clean")){
          if(cleanState==1){float a=((SystemClock.uptimeMillis()-cleanStart)%900)/900f;float rr=Math.min(w,h)*.37f;color(a(48,255,255,255));p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(4);real.drawCircle(w/2,h/2,rr,p);color(BLUE);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(5);p.setStrokeCap(Paint.Cap.ROUND);real.drawArc(w/2-rr,h/2-rr,w/2+rr,h/2+rr,-90+a*360,110,false,p);symbol(real,"memory",w/2,h/2,47,WHITE);if(!disposed)postInvalidateOnAnimation();
          }else if(cleanState==2){symbol(real,"check",w/2,h/2,56,Color.rgb(65,225,133));}
          else symbol(real,"memory",w/2,h/2,50,WHITE);
        }else symbol(real,type,w/2,h/2,small?35:50,WHITE);
        real.restore();return;}
      boolean active=type.equals("wifi")||type.equals("bluetooth");boolean compact=h<105;float badge=compact?28:34;float cx=compact?42:53;float tx=compact?84:103;color(active?WHITE:a(44,255,255,255));real.drawCircle(cx,h/2,badge,p);symbol(real,type,cx,h/2,compact?32:38,active?BLUE:WHITE);pair(real,title,sub,tx,h/2,w-tx-12,compact?25:27,compact?19:21);real.restore();
    }
    void font(float size,boolean bold){color(WHITE);p.setTypeface(Typeface.create(bold?"sans-serif-medium":"sans-serif",Typeface.NORMAL));p.setTextSize(size);}
    float textHeight(float size,boolean bold){font(size,bold);Paint.FontMetrics fm=p.getFontMetrics();return fm.descent-fm.ascent;}
    float fit(String text,float size,boolean bold,float available){font(size,bold);float width=p.measureText(text);return width>available&&width>0?Math.max(16,size*available/width):size;}
    void pair(Canvas c,String title,String sub,float x,float cy,float width,float a,float b){a=fit(title,a,true,width);b=fit(sub,b,false,width);float gap=5;float ha=textHeight(a,true),hb=textHeight(b,false);float top=cy-(ha+gap+hb)/2;centeredLabel(c,title,x,top+ha/2,a,true);centeredLabel(c,sub,x,top+ha+gap+hb/2,b,false);}
    void centeredLabel(Canvas c,String v,float x,float cy,float size,boolean bold){font(size,bold);Paint.FontMetrics m=p.getFontMetrics();label(c,v,x,cy-(m.ascent+m.descent)/2,size,bold);}
    void label(Canvas c,String v,float x,float y,float size,boolean bold){color(WHITE);p.setAlpha(bold?255:210);p.setTypeface(Typeface.create(bold?"sans-serif-medium":"sans-serif",Typeface.NORMAL));p.setTextSize(size);p.setShadowLayer(1.1f,0,1f,a(155,0,0,0));c.drawText(v,x,y,p);}
    void symbol(Canvas c,String k,float x,float y,float sz,int col){
      c.save();c.translate(x,y);c.scale(sz/48f,sz/48f);
      // Optically center each symbol by its actual path extents.
      if(k.equals("sound")||k.equals("volume")||k.equals("audio"))c.translate(-5,0);
      else if(k.equals("input")||k.equals("display"))c.translate(0,-2.5f);
      else if(k.equals("cast"))c.translate(-1.5f,-.5f);
      else if(k.equals("music"))c.translate(-1.5f,2);
      else if(k.equals("prev"))c.translate(-1.5f,0);
      else if(k.equals("next"))c.translate(1.5f,0);
      color(col);p.setStyle(Paint.Style.STROKE);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);p.setStrokeWidth(3.8f);
      switch(k){
        case "wifi":for(int i=0;i<3;i++){float a=20-i*7;c.drawArc(-a,-a+8,a,a+8,222,96,false,p);}p.setStyle(Paint.Style.FILL);c.drawCircle(0,13,2.8f,p);break;
        case "bluetooth":c.drawLine(0,-21,0,21,p);c.drawLine(0,-21,12,-10,p);c.drawLine(12,-10,-13,11,p);c.drawLine(0,21,12,10,p);c.drawLine(12,10,-13,-11,p);break;
        case "audio":case "sound":case "volume":{Path sp=new Path();sp.moveTo(-18,-6);sp.lineTo(-10,-6);sp.lineTo(0,-17);sp.lineTo(0,17);sp.lineTo(-10,6);sp.lineTo(-18,6);sp.close();p.setStyle(Paint.Style.FILL);c.drawPath(sp,p);p.setStyle(Paint.Style.STROKE);c.drawArc(-7,-12,17,12,-55,110,false,p);c.drawArc(-11,-21,28,21,-50,100,false,p);break;}
        case "input":case "display":c.drawRoundRect(-20,-15,20,13,4,4,p);c.drawLine(-9,20,9,20,p);c.drawLine(0,13,0,20,p);if(k.equals("input")){c.drawLine(-10,-1,8,-1,p);c.drawLine(3,-6,8,-1,p);c.drawLine(3,4,8,-1,p);}break;
        case "cast":c.drawRoundRect(-17,-16,20,9,4,4,p);c.drawRoundRect(-8,-6,20,17,4,4,p);break;
        case "wallpaper":{c.drawRoundRect(-21,-16,21,17,4,4,p);c.drawCircle(11,-6,3.8f,p);Path peaks=new Path();peaks.moveTo(-19,12);peaks.lineTo(-7,-2);peaks.lineTo(1,7);peaks.lineTo(8,2);peaks.lineTo(19,13);c.drawPath(peaks,p);break;}
        case "apps":{for(int yy=-14;yy<=14;yy+=14)for(int xx=-14;xx<=14;xx+=14)c.drawRoundRect(xx-4,yy-4,xx+4,yy+4,2,2,p);break;}
        case "sun":case "settings":c.drawCircle(0,0,11,p);for(int i=0;i<8;i++){double th=i*Math.PI/4;c.drawLine((float)Math.cos(th)*14,(float)Math.sin(th)*14,(float)Math.cos(th)*20,(float)Math.sin(th)*20,p);}break;
        case "memory":c.drawRoundRect(-13,-13,13,13,3,3,p);for(int j=-8;j<=8;j+=8){c.drawLine(-20,j,-13,j,p);c.drawLine(13,j,20,j,p);c.drawLine(j,-20,j,-13,p);c.drawLine(j,13,j,20,p);}break;
        case "power":c.drawLine(0,-21,0,-4,p);c.drawArc(-17,-15,17,20,-55,290,false,p);break;
        case "moon":{p.setStyle(Paint.Style.FILL);Path moon=new Path();moon.addCircle(0,0,17,Path.Direction.CW);Path cut=new Path();cut.addCircle(9,-7,15,Path.Direction.CW);moon.op(cut,Path.Op.DIFFERENCE);c.drawPath(moon,p);break;}
        case "standby": case "timer":c.drawCircle(0,0,18,p);c.drawLine(0,0,-8,-9,p);break;
        case "game":c.drawRoundRect(-21,-12,21,12,11,11,p);c.drawLine(-14,0,-4,0,p);c.drawLine(-9,-5,-9,5,p);p.setStyle(Paint.Style.FILL);c.drawCircle(7,-3,2.8f,p);c.drawCircle(14,4,2.8f,p);break;
        case "access":c.drawCircle(0,0,20,p);p.setStyle(Paint.Style.FILL);c.drawCircle(0,-11,3.1f,p);p.setStyle(Paint.Style.STROKE);c.drawLine(-10,-5,10,-5,p);c.drawLine(0,-5,0,5,p);c.drawLine(0,5,-6,14,p);c.drawLine(0,5,6,14,p);break;
        case "guard":c.drawRoundRect(-5,-1,16,19,3,3,p);c.drawArc(-3,-15,14,5,180,180,false,p);p.setStyle(Paint.Style.FILL);c.drawCircle(-14,-10,4,p);p.setStyle(Paint.Style.STROKE);c.drawLine(-14,-5,-14,10,p);c.drawLine(-20,1,-8,1,p);c.drawLine(-14,10,-19,20,p);c.drawLine(-14,10,-9,20,p);break;
        case "search":c.drawCircle(-4,-4,13,p);c.drawLine(6,6,20,20,p);break;
        case "more":c.drawLine(-15,-12,15,-12,p);c.drawLine(-15,0,15,0,p);c.drawLine(-15,12,15,12,p);break;
        case "check":c.drawLine(-15,0,-4,11,p);c.drawLine(-4,11,18,-14,p);break;
        case "music":c.drawLine(-2,-16,-2,13,p);c.drawLine(-2,-16,17,-21,p);c.drawLine(17,-21,17,7,p);p.setStyle(Paint.Style.FILL);c.drawOval(-14,7,-1,17,p);c.drawOval(5,1,18,11,p);break;
        case "play":if(audio!=null&&audio.isMusicActive()){p.setStyle(Paint.Style.FILL);c.drawRoundRect(-12,-18,-4,18,2,2,p);c.drawRoundRect(4,-18,12,18,2,2,p);}else{triangle(c,-12,0,12,16,p);}break;
        case "prev":case "next": if(k.equals("prev"))c.scale(-1,1);triangle(c,-22,0,0,13,p);triangle(c,-3,0,19,13,p);break;
      }c.restore();
    }
    void triangle(Canvas c,float left,float y,float right,float h,Paint p){p.setStyle(Paint.Style.FILL);Path t=new Path();t.moveTo(left,y-h);t.lineTo(right,y);t.lineTo(left,y+h);t.close();c.drawPath(t,p);}
  }
}
