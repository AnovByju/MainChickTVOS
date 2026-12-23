package com.ansub.tvhome;

import android.service.dreams.DreamService;
import android.content.Context;
import android.graphics.*;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.*;
import java.io.InputStream;

/** Real Android ambient screensaver; never intercepts remote power or blocks sleep. */
public final class StandbyDream extends DreamService {
  private Scene scene;
  @Override public void onAttachedToWindow(){super.onAttachedToWindow();setInteractive(false);setFullscreen(true);setScreenBright(false);scene=new Scene(this);setContentView(scene);}
  @Override public void onDreamingStarted(){super.onDreamingStarted();if(scene!=null)scene.start();}
  @Override public void onDreamingStopped(){if(scene!=null)scene.stop();super.onDreamingStopped();}
  @Override public void onDetachedFromWindow(){if(scene!=null){scene.stop();scene.release();scene=null;}super.onDetachedFromWindow();}
  public static void preview(android.app.Activity host){
    android.app.Dialog d=new android.app.Dialog(host,android.R.style.Theme_Material_NoActionBar_Fullscreen);
    Scene s=new Scene(host);d.setContentView(s);d.setOnKeyListener((dialog,key,e)->{if(e.getAction()==android.view.KeyEvent.ACTION_UP)d.dismiss();return true;});s.setOnClickListener(v->d.dismiss());d.setOnDismissListener(x->{s.stop();s.release();});PopupMotion.show(d);d.getWindow().setLayout(-1,-1);s.start();
  }
  static final class Scene extends View {
    private final Handler handler=new Handler(Looper.getMainLooper());
    private final Paint p=new Paint(3);private final Path path=new Path();private final RectF bounds=new RectF(), photoRect=new RectF();
    private Bitmap photo,glass;private int index=0;private boolean running;private long start;
    private static final String[] PHOTOS={"wallpapers/fjord.jpg","wallpapers/glacier.jpg","wallpapers/island.jpg"};
    private final Runnable tick=new Runnable(){public void run(){if(!running)return;long mins=(System.currentTimeMillis()-start)/60000;int next=(int)(mins/3%PHOTOS.length);if(next!=index){index=next;load();}invalidate();handler.postDelayed(this,Math.max(500,60000-System.currentTimeMillis()%60000));}};
    Scene(Context c){super(c);setContentDescription("Ambient clock and date");setBackgroundColor(0xff172638);}
    void start(){running=true;start=System.currentTimeMillis();index=0;load();handler.removeCallbacks(tick);handler.post(tick);}
    void stop(){running=false;handler.removeCallbacks(tick);}
    void release(){if(photo!=null){photo.recycle();photo=null;}if(glass!=null){glass.recycle();glass=null;}}
    void load(){Bitmap b=null;try(InputStream in=getContext().getAssets().open(PHOTOS[index])){BitmapFactory.Options o=new BitmapFactory.Options();o.inSampleSize=2;b=BitmapFactory.decodeStream(in,null,o);}catch(Exception ignored){}if(b==null)return;release();photo=b;glass=Bitmap.createScaledBitmap(photo,120,68,true);}
    void cover(Bitmap b,int width,int height,RectF dest){float s=Math.max(width/(float)b.getWidth(),height/(float)b.getHeight());float w=b.getWidth()*s,h=b.getHeight()*s;dest.set((width-w)/2,(height-h)/2,(width+w)/2,(height+h)/2);}
    @Override protected void onDraw(Canvas c){super.onDraw(c);int w=getWidth(),h=getHeight();if(w==0||h==0)return;p.reset();p.setAntiAlias(true);p.setFilterBitmap(true);
      if(photo!=null){cover(photo,w,h,photoRect);c.drawBitmap(photo,null,photoRect,p);}else c.drawColor(0xff26394e);p.setColor(0x440a1422);c.drawRect(0,0,w,h,p);
      Date now=new Date();String format=getContext().getSharedPreferences("config",0).getString("clock","24");String str=new SimpleDateFormat("12".equals(format)?"h:mm":"HH:mm",Locale.getDefault()).format(now);String date=new SimpleDateFormat("EEE MMM d",Locale.getDefault()).format(now);
      // A very small positional drift protects against fixed bright glyphs during long idle sessions.
      int minute=Calendar.getInstance().get(Calendar.MINUTE);float dx=(minute%5-2)*w*.003f,dy=(minute%7-3)*h*.003f;
      p.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));p.setTextAlign(Paint.Align.CENTER);p.setTextSize(h*.073f);p.setColor(0xfff8fcff);p.setShadowLayer(h*.009f,0,h*.002f,0xaa14263a);c.drawText(date,w*.5f+dx,h*.31f+dy,p);p.clearShadowLayer();
      GlassClock.glyphPath(str,h*.39f,path,bounds);float scale=Math.min(1,(w*.74f)/Math.max(1,bounds.width()));float x=w*.5f+dx-(bounds.left+bounds.width()/2)*scale,y=h*.49f+dy-(bounds.top+bounds.height()/2)*scale;
      c.save();c.translate(x,y);c.scale(scale,scale);RectF sample=null;if(glass!=null){cover(glass,w,h,photoRect);sample=new RectF((photoRect.left-x)/scale,(photoRect.top-y)/scale,(photoRect.right-x)/scale,(photoRect.bottom-y)/scale);sample.offset(-h*.014f,h*.01f);}
      GlassClock.drawGlass(c,path,bounds,h*.0017f,glass,sample);c.restore();
    }
  }
}
