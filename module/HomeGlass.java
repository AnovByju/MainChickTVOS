package com.ansub.tvhome;

import android.app.Activity;
import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.reflect.Field;
import java.util.*;
import java.util.concurrent.*;

public final class HomeGlass {
  private HomeGlass(){}
  private static final WeakHashMap<Activity,State> STATES=new WeakHashMap<>();
  private static final int BW=240,BH=135;
  static State state(Activity host) {State s=STATES.get(host);if(s==null){s=new State(host);STATES.put(host,s);}return s;}
  static Object field(Activity a,String n)throws Exception{Field f=a.getClass().getDeclaredField(n);f.setAccessible(true);return f.get(a);}
  public static void install(Activity host){
    try{
      State s=state(host);s.views.clear();
      Object pill=field(host,"pillView"); if(pill instanceof ViewGroup){ViewGroup clock=(ViewGroup)pill;float u=host.getResources().getDisplayMetrics().widthPixels/1920f;float clockSize=GlassClock.getHomeSize(host)/100f;
        if(clock.getLayoutParams() instanceof ViewGroup.MarginLayoutParams){ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)clock.getLayoutParams();lp.height=Math.round(u*(44+92*clockSize));lp.topMargin=Math.round(56*u);clock.setLayoutParams(lp);}
        clock.setPadding(0,0,0,0);clock.setMinimumWidth(0);clock.setBackground(null);clock.setClickable(false);clock.setFocusable(false);clock.setFocusableInTouchMode(false);
        for(int i=0;i<clock.getChildCount();i++)if(clock.getChildAt(i) instanceof android.widget.TextClock){View old=clock.getChildAt(i);HomeClockFace face=new HomeClockFace(host);ViewGroup.LayoutParams cp=old.getLayoutParams();cp.width=Math.round(u*Math.max(330*clockSize,220));cp.height=Math.round(u*(44+92*clockSize));clock.removeViewAt(i);clock.addView(face,i,cp);s.views.add(new java.lang.ref.WeakReference<>(face));}else if(clock.getChildAt(i) instanceof HomeClockFace)s.views.add(new java.lang.ref.WeakReference<>(clock.getChildAt(i)));

      }
      Object shelf=field(host,"shelfView");if(shelf instanceof View)style(s,(View)shelf,52,Kind.SHELF);
      Object dock=field(host,"dockView");if(dock instanceof View)style(s,(View)dock,52,Kind.SHELF);
      java.util.List<?> tiles=(java.util.List<?>)field(host,"tiles"); java.util.List<?> appKeys=(java.util.List<?>)field(host,"rowApps"); int maxBottom=0; View firstApp=null, control=null; java.util.ArrayList<View> bounceTiles=new java.util.ArrayList<>();
      for(Object item:tiles)if(item instanceof View){View v=(View)item;Object tag=v.getTag();String name=tag==null?"":tag.toString();
        if(name.equals("network")||v.getVisibility()!=View.VISIBLE)continue;
        if(name.equals("control-center")||name.startsWith("quick:")){if(name.equals("control-center"))control=v;style(s,v,36,Kind.STATUS);continue;}
        if(!appKeys.contains(name)){
          v.setFocusable(false);v.setVisibility(View.GONE);if(v.getParent() instanceof View)((View)v.getParent()).setVisibility(View.GONE);continue;
        }
        if(firstApp==null)firstApp=v;bounceTiles.add(v);
        if(v.getParent() instanceof View){View wrapper=(View)v.getParent();if(wrapper.getLayoutParams() instanceof ViewGroup.MarginLayoutParams){ViewGroup.MarginLayoutParams lp=(ViewGroup.MarginLayoutParams)wrapper.getLayoutParams();maxBottom=Math.max(maxBottom,lp.topMargin+Math.max(0,v.getLayoutParams().height));}}
        boolean artwork=v instanceof ViewGroup&&((ViewGroup)v).getChildCount()>0&&((ViewGroup)v).getChildAt(0) instanceof ImageView;
        if(!artwork && v instanceof ViewGroup){ViewGroup vg=(ViewGroup)v;if(vg.getChildCount()>0&&vg.getChildAt(0) instanceof ViewGroup){ViewGroup inner=(ViewGroup)vg.getChildAt(0);if(inner.getChildCount()>0&&inner.getChildAt(0) instanceof ImageView){ImageView image=(ImageView)inner.getChildAt(0);ViewGroup.LayoutParams p=image.getLayoutParams();int size=Math.round(108*host.getResources().getDisplayMetrics().widthPixels/1920f);p.width=size;p.height=size;image.setLayoutParams(p);image.setScaleType(ImageView.ScaleType.FIT_CENTER);}}}else if(artwork){((ImageView)((ViewGroup)v).getChildAt(0)).setScaleType(ImageView.ScaleType.FIT_CENTER);} style(s,v,32,artwork?Kind.ART:Kind.PANE);
      }
      Object root=field(host,"root");if(root instanceof View){int screen=host.getResources().getDisplayMetrics().heightPixels;((View)root).setMinimumHeight(Math.max(screen,maxBottom+Math.round(40*host.getResources().getDisplayMetrics().widthPixels/1920f)));}
      if(root instanceof View)NowPlaying.attach(host,(View)root,firstApp,control);FavoritesActivity.refreshTile(host);FocusBounce.install(host,bounceTiles);
      final View fallback=firstApp==null?control:firstApp;
      if(fallback!=null)fallback.post(()->{View f=host.getCurrentFocus();if(f==null||!f.isShown())fallback.requestFocus();});
      s.request();
    }catch(Exception ex){android.util.Log.e("AnsubGlass","Home glass",ex);}
  }
  public static void resume(Activity host){FocusBounce.resume(host);FavoritesActivity.refreshTile(host);UiSound.resume(host);NowPlaying.resume(host);WallpaperPicker.preload(host);OnlineWallpaperGallery.preload(host);State s=state(host);s.running=true;s.handler.removeCallbacks(s.tick);s.handler.post(s.tick);}
  public static void pause(Activity host){FocusBounce.pause(host);UiSound.pause(host);NowPlaying.pause(host);State s=STATES.get(host);if(s!=null){s.running=false;s.version++;s.handler.removeCallbacks(s.tick);}}
  public static void destroy(Activity host){FocusBounce.destroy(host);UiSound.destroy(host);NowPlaying.destroy(host);State s=STATES.remove(host);if(s!=null){s.running=false;s.version++;s.handler.removeCallbacksAndMessages(null);s.worker.shutdownNow();if(s.blur!=null){s.blur.recycle();s.blur=null;}}}
  static Bitmap clockBackdrop(Activity host){return state(host).blur;}
  static Bitmap favoritesBackdrop(){for(State s:STATES.values())if(!s.a.isDestroyed()&&s.blur!=null&&!s.blur.isRecycled())try{return s.blur.copy(Bitmap.Config.ARGB_8888,false);}catch(RuntimeException ignored){}return null;}
  // Reuse only the launcher's existing tiny wallpaper-only blur. Never capture another app.
  static Bitmap volumeBackdrop(){for(State s:STATES.values())if(s.running&&!s.a.isDestroyed()&&s.blur!=null&&!s.blur.isRecycled())return s.blur;return null;}

  public static void backdropChanged(Activity host){State s=STATES.get(host);if(s!=null){s.lastStatic=null;s.request();}}
  public static void applyPane(Activity host,View v,float radius){State s=state(host);style(s,v,radius,Kind.PANE);s.request();}
  private enum Kind{SHELF,PANE,ART,STATUS}
  private static void style(State s,View v,float rad,Kind k){
    Drawable existing=k==Kind.ART?v.getForeground():v.getBackground();
    if(!(existing instanceof Glass)||((Glass)existing).s!=s||((Glass)existing).kind!=k||((Glass)existing).radius!=rad){
      if(k==Kind.ART)v.setForeground(new Glass(s,v,rad,k));else v.setBackground(new Glass(s,v,rad,k));
    }
    for(java.lang.ref.WeakReference<View> ref:s.views)if(ref.get()==v)return;
    s.views.add(new java.lang.ref.WeakReference<>(v));
  }
  private static final class State{
    final Activity a;final Handler handler=new Handler(Looper.getMainLooper());final ExecutorService worker=Executors.newSingleThreadExecutor();
    final ArrayList<java.lang.ref.WeakReference<View>> views=new ArrayList<>();
    Bitmap blur;Drawable lastStatic;boolean running,pending;int version;long lastCapture;
    final Runnable tick=new Runnable(){public void run(){if(!running)return;request();handler.postDelayed(this,LiveWallpaper.isLive(a)?1400:4000);}};
    State(Activity a){this.a=a;}
    void invalidate(){for(Iterator<java.lang.ref.WeakReference<View>> it=views.iterator();it.hasNext();){View v=it.next().get();if(v==null)it.remove();else v.invalidate();}}
    void request(){
      if(!running||pending||a.isDestroyed())return;
      // Capture only the wallpaper, not a screenshot containing the dock/cards.
      View d=a.getWindow().getDecorView();if(d.getWidth()<2||d.getHeight()<2)return;
      Drawable bg=d.getBackground();boolean live=LiveWallpaper.isLive(a);
      if(!live&&blur!=null&&bg==lastStatic)return;
      Bitmap frame=null;
      try{frame=LiveWallpaper.captureBackdrop(a,BW,BH);
        if(frame==null){
          frame=Bitmap.createBitmap(BW,BH,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(frame);c.drawColor(0xff211b20);
          if(bg!=null){Rect old=new Rect(bg.getBounds());try{c.scale(BW/(float)d.getWidth(),BH/(float)d.getHeight());bg.setBounds(0,0,d.getWidth(),d.getHeight());bg.draw(c);}finally{bg.setBounds(old);}}
        }
      }catch(RuntimeException|OutOfMemoryError ex){if(frame!=null)frame.recycle();return;}
      lastStatic=live?null:bg;pending=true;final int ticket=version;final Bitmap raw=frame;
      try{worker.execute(()->{Bitmap out=blur(raw);handler.post(()->{pending=false;if(!running||ticket!=version||a.isDestroyed()){if(out!=null&&!out.isRecycled())out.recycle();return;}if(out!=null){blur=out;invalidate();}});});}
      catch(RejectedExecutionException e){pending=false;raw.recycle();}
    }
  }
  private static Bitmap blur(Bitmap b){return FastGlassBlur.apply(b,2);}
  private static final class Glass extends Drawable{
    final State s;final View view;final float radius;final Kind kind;final Paint p=new Paint(3);final Path path=new Path();final RectF box=new RectF();final int[] pos=new int[2];int alpha=255;Bitmap normalRaster,focusRaster,cacheBackdrop;int cacheW=-1,cacheH=-1,cacheAlpha=-1;final Paint rasterPaint=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
    Glass(State s,View view,float radius,Kind kind){this.s=s;this.view=view;this.radius=radius;this.kind=kind;}
    int argb(int a,int r,int g,int b){return Color.argb(Math.round(a*alpha/255f),r,g,b);}
    void reset(int c){p.reset();p.setAntiAlias(true);p.setFilterBitmap(true);p.setColor(c);}
    @Override public boolean isStateful(){return true;}
    @Override protected boolean onStateChange(int[] state){invalidateSelf();return true;}
    float unit(){return s.a.getResources().getDisplayMetrics().widthPixels/1920f;}
    float rad(){return Math.min(Math.min(getBounds().width(),getBounds().height())/2f,(radius+(view.isFocused()&&kind!=Kind.SHELF&&kind!=Kind.STATUS?8:0))*unit());}
    @Override public void getOutline(Outline o){o.setRoundRect(getBounds(),rad());}
    @Override public void draw(Canvas c){
      Rect b=getBounds();if(b.width()<3||b.height()<3)return;
      Bitmap backdrop=kind==Kind.ART?null:s.blur;
      if(cacheW!=b.width()||cacheH!=b.height()||cacheAlpha!=alpha||cacheBackdrop!=backdrop){
        normalRaster=null;focusRaster=null;cacheW=b.width();cacheH=b.height();cacheAlpha=alpha;cacheBackdrop=backdrop;
      }
      boolean focused=view.isFocused()&&kind!=Kind.SHELF;
      Bitmap raster=focused?focusRaster:normalRaster;
      if(raster==null||raster.isRecycled()){
        try{
          float scale=Math.min(1f,640f/Math.max(b.width(),b.height()));
          int rw=Math.max(1,Math.round(b.width()*scale)),rh=Math.max(1,Math.round(b.height()*scale));
          raster=Bitmap.createBitmap(rw,rh,Bitmap.Config.ARGB_8888);Canvas work=new Canvas(raster);
          work.scale(rw/(float)b.width(),rh/(float)b.height()); work.translate(-b.left,-b.top);
          drawUncached(work);
          if(focused)focusRaster=raster;else normalRaster=raster;
        }catch(RuntimeException|OutOfMemoryError error){drawUncached(c);return;}
      }
      rasterPaint.setColor(Color.WHITE);rasterPaint.setAlpha(255);c.drawBitmap(raster,null,b,rasterPaint);
    }
    private void drawUncached(Canvas c){
      Rect b=getBounds();if(b.width()<3||b.height()<3)return;float u=unit(),r=rad();box.set(b);box.inset(.75f*u,.75f*u);path.reset();path.addRoundRect(box,r,r,Path.Direction.CW);
      boolean focus=view.isFocused()&&kind!=Kind.SHELF;
      // Preserve the full original banner art. Only the glass perimeter is added.
      if(kind!=Kind.ART){
        c.save();c.clipPath(path);Bitmap bg=s.blur;
        float peak=0;
        view.getLocationOnScreen(pos);View d=s.a.getWindow().getDecorView();int sw=Math.max(1,d.getWidth()),sh=Math.max(1,d.getHeight());float sx=Math.max(.8f,view.getScaleX()),sy=Math.max(.8f,view.getScaleY());
        if(bg!=null&&!bg.isRecycled()){
          reset(Color.WHITE);p.setAlpha(alpha);c.drawBitmap(bg,null,new RectF(b.left-pos[0]/sx,b.top-pos[1]/sy,b.left+(sw-pos[0])/sx,b.top+(sh-pos[1])/sy),p);
          for(int j=0;j<3;j++)for(int i=0;i<3;i++){int x=Math.max(0,Math.min(bg.getWidth()-1,Math.round((pos[0]+(i+.5f)*b.width()*sx/3)*bg.getWidth()/sw)));int y=Math.max(0,Math.min(bg.getHeight()-1,Math.round((pos[1]+(j+.5f)*b.height()*sy/3)*bg.getHeight()/sh)));int col=bg.getPixel(x,y);peak=Math.max(peak,(.2126f*Color.red(col)+.7152f*Color.green(col)+.0722f*Color.blue(col))/255);}
        }else{reset(argb(175,38,34,36));c.drawRect(box,p);}
        int base=kind==Kind.SHELF?70:kind==Kind.STATUS?90:103;
        int contrast=Math.round(Math.max(0,Math.min(1,(peak-.28f)/.65f))*84);
        int tint=Math.min(217,base+contrast+(focus?15:0));
        reset(Color.WHITE);p.setShader(new LinearGradient(0,box.top,0,box.bottom,new int[]{argb(tint+7,49,46,45),argb(tint,35,34,34),argb(tint+6,41,39,39)},new float[]{0,.55f,1},Shader.TileMode.CLAMP));c.drawRect(box,p);
        reset(Color.WHITE);p.setShader(new LinearGradient(0,box.top,0,box.bottom,new int[]{argb(9,255,255,255),0,0,argb(8,255,255,255)},new float[]{0,.22f,.78f,1},Shader.TileMode.CLAMP));c.drawRect(box,p);c.restore();
      }
      // Same single V4 rim as the Control Center: neutral top/bottom, directionally dark sides.
      reset(Color.WHITE);p.setStrokeWidth((kind==Kind.ART?1.8f:1.6f)*u);p.setStyle(Paint.Style.STROKE);
      p.setShader(new LinearGradient(0,box.top,0,box.bottom,new int[]{argb(kind==Kind.ART?132:142,255,255,255),argb(35,255,255,255),argb(26,255,255,255),argb(125,255,255,255)},new float[]{0,.27f,.72f,1},Shader.TileMode.CLAMP));c.drawRoundRect(box,r,r,p);
      reset(Color.WHITE);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.2f*u);
      p.setShader(new LinearGradient(box.left,0,box.right,0,new int[]{argb(115,0,0,0),0,0,argb(100,0,0,0)},new float[]{0,.065f,.935f,1},Shader.TileMode.CLAMP));c.drawRoundRect(box,r,r,p);
      if(focus){reset(argb(180,255,255,255));p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2.5f*u);c.drawRoundRect(box,r,r,p);}
    }
    @Override public void setAlpha(int a){alpha=a;invalidateSelf();}
    @Override public void setColorFilter(ColorFilter f){}
    @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
  }
}
