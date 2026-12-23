package com.ansub.tvhome;

import android.app.*;


import android.content.*;
import android.graphics.*;
import android.graphics.drawable.ColorDrawable;
import android.os.*;
import android.view.*;
import android.view.animation.DecelerateInterpolator;
import android.widget.*;
import java.lang.reflect.*;
import java.util.*;

public final class WallpaperPicker {
  private final Activity host;
  private final Dialog dialog;
  private final FrameLayout root,panel;
  private final String[] names;
  private final int[][] palettes;
  private final Method show;
  private final int before;
  private final float s;
  private final ArrayList<Card> cards=new ArrayList<>();
  private int previewed;
  private boolean closing;
  private static final java.util.concurrent.ConcurrentHashMap<String,Bitmap> THUMBS=new java.util.concurrent.ConcurrentHashMap<>();private static final java.util.concurrent.atomic.AtomicBoolean PRELOADING=new java.util.concurrent.atomic.AtomicBoolean();private static final java.util.concurrent.ExecutorService THUMB_WORKER=java.util.concurrent.Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r,"wallpaper-thumbnails");t.setDaemon(true);return t;});private static java.lang.ref.WeakReference<WallpaperPicker> active=new java.lang.ref.WeakReference<>(null);private final long openingAt=SystemClock.uptimeMillis();private final ArrayList<TextView> tabs=new ArrayList<>();private ScrollView scroll;private FrameLayout grid;private TextView countLabel;private int category=0;
  private TextView nextPhoto;private final Handler previewHandler=new Handler(Looper.getMainLooper());private Runnable delayedPreview;


  private static final int WHITE=0xfffafafa;
  public static String[] homeSettings(String[] old){ArrayList<String> result=new ArrayList<>();for(String name:old)if(!"Wallpaper".equals(name))result.add(name);return result.toArray(new String[0]);}
  public static void show(Activity host){OnlineWallpaperGallery.show(host);}
  public static void showLocal(Activity host){try{if(host==null||host.isFinishing())return;WallpaperPicker picker=new WallpaperPicker(host);active=new java.lang.ref.WeakReference<>(picker);picker.open();preload(host);}catch(Exception ex){android.util.Log.e("AnsubGlass","Wallpaper picker",ex);Toast.makeText(host,"Wallpaper picker unavailable",Toast.LENGTH_SHORT).show();}}
  private WallpaperPicker(Activity a)throws Exception{
    host=a;
    Field f=a.getClass().getDeclaredField("WALLPAPER_NAMES");f.setAccessible(true);names=(String[])f.get(null);
    Field p=a.getClass().getDeclaredField("WALLPAPERS");p.setAccessible(true);palettes=(int[][])p.get(null);
    show=a.getClass().getDeclaredMethod("showWallpaper",int.class);show.setAccessible(true);
    String current=a.getSharedPreferences("config",Context.MODE_PRIVATE).getString("wallpaper","Dusk");before=Math.max(0,Arrays.asList(names).indexOf(current));previewed=before;
    View decor=a.getWindow().getDecorView();s=Math.min(decor.getWidth()/1920f,decor.getHeight()/1080f);
    dialog=new Dialog(a);dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);dialog.setCancelable(false);dialog.setCanceledOnTouchOutside(false);
    root=new FrameLayout(host);root.setBackgroundColor(0x30000000);root.setOnClickListener(v->close(false));
    panel=new FrameLayout(host);panel.setClickable(true);panel.setClipChildren(true);panel.setClipToPadding(true);
    FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(px(1460),px(800),Gravity.CENTER);root.addView(panel,lp);
    HomeGlass.applyPane(host,panel,48);
    dialog.setContentView(root);
    dialog.setOnKeyListener((d,key,event)->{if(key==KeyEvent.KEYCODE_BACK){if(event.getAction()==KeyEvent.ACTION_UP)close(false);return true;}return closing;});
    dialog.setOnDismissListener(d->{previewHandler.removeCallbacksAndMessages(null);panel.animate().cancel();if(active.get()==this)active.clear();});
  }
  public static void preload(Context context){
    if(THUMBS.size()>=LiveWallpaper.STILL_FILES.length||!PRELOADING.compareAndSet(false,true))return;
    final Context app=context.getApplicationContext();
    THUMB_WORKER.execute(()->{
      try{for(String name:LiveWallpaper.STILL_FILES){if(THUMBS.containsKey(name))continue;try(java.io.InputStream in=app.getAssets().open("wallpapers/thumbs/"+name)){BitmapFactory.Options options=new BitmapFactory.Options();options.inPreferredConfig=Bitmap.Config.RGB_565;Bitmap b=BitmapFactory.decodeStream(in,null,options);if(b!=null)THUMBS.put(name,b);}catch(Exception|OutOfMemoryError e){android.util.Log.w("WallpaperPerf","Thumbnail unavailable: "+name,e);}}
      }finally{PRELOADING.set(false);new Handler(Looper.getMainLooper()).post(()->{WallpaperPicker p=active.get();if(p!=null&&!p.closing)for(Card card:p.cards)card.invalidate();});}
    });
  }
  int px(float v){return Math.max(1,Math.round(v*s));}
  void place(View v,int x,int y,int w,int h){FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(px(w),px(h));lp.leftMargin=Math.round(x*s);lp.topMargin=Math.round(y*s);panel.addView(v,lp);}
  TextView label(String value,int size,int color,boolean bold){TextView t=new TextView(host);t.setText(value);t.setTextColor(color);t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(size));t.setTypeface(Typeface.create(bold?"sans-serif-medium":"sans-serif",Typeface.NORMAL));t.setGravity(Gravity.CENTER_VERTICAL);t.setIncludeFontPadding(false);return t;}
  private static final String[] CATEGORIES={"All","Urban","Landscape","Nature","Colors","Dynamic","Custom"};
  private int[] visible(int cat){
    if(cat==1)return new int[]{24,25};
    if(cat==2)return new int[]{18,19,21,22};
    if(cat==3)return new int[]{20,23,18,19,21,22};
    if(cat==4){int[] items=new int[14];for(int i=0;i<14;i++)items[i]=i;return items;}
    if(cat==5)return new int[]{15,16,17};
    if(cat==6)return new int[]{14};
    int[] items=new int[Math.min(names.length,OnlineWallpaperGallery.MODE)];int j=0;for(int i=18;i<items.length;i++)items[j++]=i;for(int i=15;i<18;i++)items[j++]=i;for(int i=0;i<15;i++)items[j++]=i;return items;
  }
  private void open(){
    place(label("On-device wallpapers",44,WHITE,true),40,24,700,60);
    TextView online=label("Explore Online  ›",25,WHITE,true);online.setGravity(Gravity.CENTER);online.setFocusable(true);online.setClickable(true);fastRim(online,26);place(online,800,30,296,54);online.setOnClickListener(v->{if(closing)return;closing=true;panel.animate().cancel();panel.animate().alpha(0).setDuration(140).withEndAction(()->{dialog.dismiss();OnlineWallpaperGallery.show(host);}).start();});
    nextPhoto=label("Next Photo  >",25,WHITE,true);nextPhoto.setGravity(Gravity.CENTER);nextPhoto.setFocusable(true);nextPhoto.setFocusableInTouchMode(true);nextPhoto.setClickable(true);nextPhoto.setId(View.generateViewId());nextPhoto.setContentDescription("Next aerial photo");nextPhoto.setOnClickListener(v->{if(previewed==15&&!LiveWallpaper.nextAerial(host))Toast.makeText(host,"Photo is loading",Toast.LENGTH_SHORT).show();});place(nextPhoto,1120,30,296,54);fastRim(nextPhoto,26);nextPhoto.setVisibility(previewed==15?View.VISIBLE:View.GONE);
    for(int i=0;i<CATEGORIES.length;i++){final int cat=i;TextView tab=label(CATEGORIES[i],25,WHITE,true);tab.setGravity(Gravity.CENTER);tab.setFocusable(true);tab.setFocusableInTouchMode(true);tab.setClickable(true);tab.setId(View.generateViewId());tabs.add(tab);place(tab,40+i*196,104,182,54);fastRim(tab,26);tab.setOnClickListener(v->selectCategory(cat));tab.setOnFocusChangeListener((v,focused)->{if(focused&&category!=cat)selectCategory(cat);updateTabStyles();});}
    scroll=new ScrollView(host);scroll.setFillViewport(false);scroll.setClipToPadding(true);scroll.setClipChildren(true);scroll.setClipBounds(new Rect(0,0,px(1388),px(550)));scroll.setVerticalScrollBarEnabled(true);scroll.setFocusable(false);scroll.setPadding(px(4),px(7),px(4),px(7));grid=new FrameLayout(host);grid.setClipChildren(false);grid.setClipToPadding(false);scroll.addView(grid,new ScrollView.LayoutParams(-1,-2));place(scroll,36,174,1388,550);
    countLabel=label("",21,0xffe3e7ed,false);place(countLabel,42,745,1380,30);
    selectCategory(0);
    Window w=dialog.getWindow();w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    panel.setScaleX(.97f);panel.setScaleY(.97f);panel.setAlpha(0);dialog.show();UiSound.attach(dialog);w.setLayout(-1,-1);
    panel.getViewTreeObserver().addOnDrawListener(new ViewTreeObserver.OnDrawListener(){boolean logged=false;public void onDraw(){if(logged)return;logged=true;android.util.Log.i("WallpaperPerf","first draw "+(SystemClock.uptimeMillis()-openingAt)+" ms, cached "+THUMBS.size());panel.post(()->{if(panel.getViewTreeObserver().isAlive())panel.getViewTreeObserver().removeOnDrawListener(this);});}});
    panel.animate().alpha(1).scaleX(1).scaleY(1).setDuration(180).setInterpolator(new DecelerateInterpolator(1.8f)).start();
    tabs.get(0).requestFocusFromTouch();tabs.get(0).requestFocus();
  }
  private void fastRim(View view,int radius){
    android.graphics.drawable.GradientDrawable bg=new android.graphics.drawable.GradientDrawable(android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM,new int[]{0x534c4d50,0x40333639});
    bg.setCornerRadius(px(radius));bg.setStroke(px(1.2f),0x69ffffff);view.setBackground(bg);
  }
  private void updateTabStyles(){for(int i=0;i<tabs.size();i++){TextView tab=tabs.get(i);tab.setTextColor(i==category?0xffd7efff:WHITE);tab.setAlpha(i==category||tab.isFocused()?1f:.76f);tab.setSelected(i==category);tab.invalidate();}}
  private void selectCategory(int cat){
    if(grid==null||(!cards.isEmpty()&&category==cat))return;category=cat;grid.removeAllViews();cards.clear();int[] ids=visible(cat);int cw=260,ch=153,space=16;
    for(int j=0;j<ids.length;j++){int i=ids[j];if(i>=names.length)continue;Card c=new Card(i,i>=15&&i<=17);c.setId(View.generateViewId());FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(px(cw),px(ch));lp.leftMargin=px(5+(j%5)*(cw+space));lp.topMargin=px(5+(j/5)*(ch+space));grid.addView(c,lp);cards.add(c);fastRim(c,24);}
    ViewGroup.LayoutParams gp=grid.getLayoutParams();gp.height=px(Math.max(550,15+((ids.length+4)/5)*(ch+space)));grid.setLayoutParams(gp);scroll.scrollTo(0,0);
    for(int j=0;j<cards.size();j++){Card c=cards.get(j);if(j>=5)c.setNextFocusUpId(cards.get(j-5).getId());else c.setNextFocusUpId(tabs.get(category).getId());if(j+5<cards.size())c.setNextFocusDownId(cards.get(j+5).getId());if(j%5>0)c.setNextFocusLeftId(cards.get(j-1).getId());if(j%5<4&&j+1<cards.size())c.setNextFocusRightId(cards.get(j+1).getId());}
    for(int i=0;i<tabs.size();i++){TextView tab=tabs.get(i);if(i>0)tab.setNextFocusLeftId(tabs.get(i-1).getId());if(i+1<tabs.size())tab.setNextFocusRightId(tabs.get(i+1).getId());if(!cards.isEmpty())tab.setNextFocusDownId(cards.get(0).getId());if(previewed==15)tab.setNextFocusUpId(nextPhoto.getId());}
    nextPhoto.setNextFocusDownId(tabs.get(category).getId());countLabel.setText(ids.length+" wallpapers  •  "+CATEGORIES[category]);updateTabStyles();
  }
  private Bitmap imageFor(int index){
    String name=null;if(index==15)name="fjord.jpg";else if(index==16){int h=Calendar.getInstance().get(Calendar.HOUR_OF_DAY);name=h>=5&&h<9?"dawn.jpg":h>=9&&h<17?"island.jpg":h>=17&&h<20?"sunset.jpg":"night.jpg";}else if(index>=18&&index-18<LiveWallpaper.STILL_FILES.length)name=LiveWallpaper.STILL_FILES[index-18];
    return name==null?null:THUMBS.get(name);
  }
  private void preview(int i){if(i<0||i>=names.length||i==previewed)return;try{show.invoke(host,i);previewed=i;host.getSharedPreferences("config",Context.MODE_PRIVATE).edit().putString("wallpaper",names[i]).apply();MacDynamicWallpapers.scheduleCleanup(host);if(nextPhoto!=null)nextPhoto.setVisibility(i==15?View.VISIBLE:View.GONE);for(Card c:cards)c.invalidate();if(previewed==15){for(TextView tab:tabs)tab.setNextFocusUpId(nextPhoto.getId());}else{for(TextView tab:tabs)tab.setNextFocusUpId(View.NO_ID);}}catch(Exception e){android.util.Log.e("AnsubGlass","Wallpaper preview",e);}}
  private void close(boolean select){if(closing)return;closing=true;panel.animate().cancel();panel.animate().alpha(0).scaleX(.97f).scaleY(.97f).setDuration(140).withEndAction(dialog::dismiss).start();}
  private final class Card extends View{
    final int index;final boolean feature;final Paint p=new Paint(3);
    Card(int i,boolean f){super(host);index=i;feature=f;setFocusable(true);setFocusableInTouchMode(true);setClickable(true);setContentDescription(names[i]);setOnClickListener(v->{if(delayedPreview!=null)previewHandler.removeCallbacks(delayedPreview);requestFocus();preview(index);});
      setOnFocusChangeListener((v,focused)->{if(delayedPreview!=null)previewHandler.removeCallbacks(delayedPreview);if(focused&&!closing){delayedPreview=()->{if(isFocused()&&!closing)preview(index);};previewHandler.postDelayed(delayedPreview,150);}invalidate();v.animate().scaleX(focused?1.027f:1).scaleY(focused?1.027f:1).setDuration(140).setInterpolator(new DecelerateInterpolator()).start();if(focused){v.requestRectangleOnScreen(new Rect(0,0,v.getWidth(),v.getHeight()),false);}});}
    void text(Canvas c,String t,float x,float y,int size,boolean bold,int color){p.reset();p.setAntiAlias(true);p.setColor(color);p.setTypeface(Typeface.create(bold?"sans-serif-medium":"sans-serif",Typeface.NORMAL));p.setTextSize(size);p.setShadowLayer(1,0,1,0x99000000);c.drawText(t,x,y,p);}
    @Override protected void onDraw(Canvas c){
      super.onDraw(c);c.save();c.scale(s,s);float w=getWidth()/s,h=getHeight()/s;
      RectF image=feature?new RectF(8,8,w-8,h-40):new RectF(8,8,w-8,h-8);
      Path rounded=new Path();rounded.addRoundRect(image,feature?20:16,feature?20:16,Path.Direction.CW);c.save();c.clipPath(rounded);
      p.reset();p.setAntiAlias(true);p.setFilterBitmap(true);
      Bitmap photo=imageFor(index);
      if(photo!=null&&!photo.isRecycled()){
        float z=Math.max(image.width()/photo.getWidth(),image.height()/photo.getHeight());RectF dst=new RectF(image.centerX()-photo.getWidth()*z/2,image.centerY()-photo.getHeight()*z/2,image.centerX()+photo.getWidth()*z/2,image.centerY()+photo.getHeight()*z/2);c.drawBitmap(photo,null,dst,p);
      }else{
        int[] colors=palettes[index];p.setShader(new LinearGradient(image.left,image.top,image.right,image.bottom,new int[]{colors[0],colors[1],colors[2]},null,Shader.TileMode.CLAMP));c.drawRect(image,p);
        p.setShader(new RadialGradient(image.left+image.width()*.24f,image.top+image.height()*.25f,image.width()*.6f,new int[]{colors[3],colors[3]&0xffffff},null,Shader.TileMode.CLAMP));c.drawRect(image,p);
        p.setShader(new RadialGradient(image.left+image.width()*.68f,image.top+image.height()*.84f,image.width()*.55f,new int[]{colors[4],colors[4]&0xffffff},null,Shader.TileMode.CLAMP));c.drawRect(image,p);
      }c.restore();p.reset();p.setAntiAlias(true);p.setColor(0x66ffffff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.4f);c.drawRoundRect(image,feature?20:16,feature?20:16,p);
      String name=index==15?"Aerial Photos":names[index];
      if(feature)text(c,name,14,h-13,22,true,WHITE);else if(index==14){p.reset();p.setAntiAlias(true);p.setColor(0xeaffffff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);p.setStrokeCap(Paint.Cap.ROUND);float x=image.centerX(),y=image.centerY();c.drawRoundRect(x-25,y-19,x+25,y+19,5,5,p);c.drawCircle(x+13,y-9,4,p);Path peaks=new Path();peaks.moveTo(x-22,y+13);peaks.lineTo(x-8,y-3);peaks.lineTo(x+2,y+7);peaks.lineTo(x+10,y+1);peaks.lineTo(x+23,y+14);c.drawPath(peaks,p);c.drawLine(x-6,y+27,x+6,y+27,p);c.drawLine(x,y+21,x,y+33,p);}

      if(index==previewed){p.reset();p.setAntiAlias(true);p.setColor(0xe9000000);c.drawCircle(w-32,32,16,p);p.setColor(0xff49dc83);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3.3f);p.setStrokeCap(Paint.Cap.ROUND);c.drawLine(w-40,32,w-34,38,p);c.drawLine(w-34,38,w-23,26,p);}
      if(isFocused()){p.reset();p.setAntiAlias(true);p.setColor(0xeaffffff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(3);c.drawRoundRect(new RectF(2,2,w-2,h-2),feature?30:23,feature?30:23,p);}
      c.restore();
    }
  }
}
