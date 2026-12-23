package com.ansub.tvhome;
import android.app.Activity;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.tv.TvContract;
import android.media.tv.TvView;
import android.view.View;
import android.view.WindowManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import java.util.List;
public final class AirPlayShortcut extends Activity {
  static final String KEY="com.mediatek.partner.airplay";
  static final String INPUT="com.mediatek.AirplayAPK/.AirPlayTvInputService";
  public static void include(List<String> apps){if(!apps.contains(KEY))apps.add(KEY);FavoritesActivity.include(apps);}
  public static Intent intent(String key){return KEY.equals(key)?new Intent("com.vt.airplay.action.showSettings").setClassName(KEY,KEY+".AirPlaySettingActivity"):FavoritesActivity.intent(key);}
  public static String label(String key,String original){return KEY.equals(key)?"AirPlay":FavoritesActivity.label(key,original);}
  public static Drawable icon(String key,Drawable original){if(!KEY.equals(key))return original;
    Bitmap bitmap=Bitmap.createBitmap(256,256,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(bitmap);Paint p=new Paint(3);p.setColor(0xff1678e9);c.drawRoundRect(0,0,256,256,54,54,p);p.setColor(Color.WHITE);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(11);p.setStrokeCap(Paint.Cap.ROUND);Path screen=new Path();screen.moveTo(91,167);screen.lineTo(55,167);screen.quadTo(46,167,46,157);screen.lineTo(46,68);screen.quadTo(46,58,55,58);screen.lineTo(201,58);screen.quadTo(210,58,210,68);screen.lineTo(210,157);screen.quadTo(210,167,201,167);screen.lineTo(165,167);c.drawPath(screen,p);p.setStyle(Paint.Style.FILL);Path tri=new Path();tri.moveTo(128,129);tri.lineTo(84,191);tri.lineTo(172,191);tri.close();c.drawPath(tri,p);return new BitmapDrawable(null,bitmap);
  }
  public static Drawable banner(String key,Drawable original){if(!KEY.equals(key))return FavoritesActivity.banner(key,original);Bitmap b=Bitmap.createBitmap(512,288,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(b);Paint p=new Paint(3);p.setShader(new LinearGradient(0,0,0,288,0xff3b3d41,0xff242629,Shader.TileMode.CLAMP));c.drawRect(0,0,512,288,p);c.translate(0,13);p.setShader(null);p.setColor(Color.WHITE);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(9);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);Path screen=new Path();screen.moveTo(209,179);screen.lineTo(157,179);screen.quadTo(146,179,146,168);screen.lineTo(146,66);screen.quadTo(146,55,157,55);screen.lineTo(355,55);screen.quadTo(366,55,366,66);screen.lineTo(366,168);screen.quadTo(366,179,355,179);screen.lineTo(303,179);c.drawPath(screen,p);p.setStyle(Paint.Style.FILL);Path tri=new Path();tri.moveTo(256,141);tri.lineTo(207,207);tri.lineTo(305,207);tri.close();c.drawPath(tri,p);return new BitmapDrawable(null,b);}
  // Only the exact vendor passthrough URI is accepted. The real OEM TvInputService
  // renders the AirPlay stream/curtain into Android's public TvView.
  private TvView receiverView;
  @Override public void onCreate(Bundle saved){
    super.onCreate(saved);
    Intent src=getIntent();Uri data=src==null?null:src.getData();
    if(src==null||!Intent.ACTION_VIEW.equals(src.getAction())||data==null||!"content".equals(data.getScheme())||!"android.media.tv".equals(data.getAuthority())||!("/passthrough/"+INPUT).equals(data.getPath())){finish();return;}
    HomeRedirectGuard.noteExternalHandoff();
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON|WindowManager.LayoutParams.FLAG_FULLSCREEN);
    getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    receiverView=new TvView(this);receiverView.setBackgroundColor(Color.BLACK);receiverView.setFocusable(true);receiverView.setFocusableInTouchMode(true);setContentView(receiverView);receiverView.requestFocus();
    receiverView.setCallback(new TvView.TvInputCallback(){
      @Override public void onConnectionFailed(String input){android.util.Log.e("AirPlayShortcut","Native TV-input session connection failed");Toast.makeText(AirPlayShortcut.this,"AirPlay receiver unavailable",Toast.LENGTH_LONG).show();finish();}
      @Override public void onDisconnected(String input){android.util.Log.w("AirPlayShortcut","Native TV-input session disconnected");finish();}
      @Override public void onVideoAvailable(String input){android.util.Log.i("AirPlayShortcut","Native AirPlay video available");}
      @Override public void onVideoUnavailable(String input,int reason){android.util.Log.i("AirPlayShortcut","Native AirPlay video unavailable: "+reason);}
    });
    try{receiverView.tune(INPUT,TvContract.buildChannelUriForPassthroughInput(INPUT));android.util.Log.i("AirPlayShortcut","Native AirPlay TvView tune requested");}catch(RuntimeException e){android.util.Log.e("AirPlayShortcut","Cannot open native TV input",e);finish();}
  }
  @Override protected void onDestroy(){if(receiverView!=null){receiverView.reset();receiverView=null;}super.onDestroy();}
}