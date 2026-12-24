package com.ansub.tvhome;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.os.*;
import android.view.*;
import android.view.animation.DecelerateInterpolator;
import android.widget.*;
import android.text.Html;
import android.util.LruCache;
import org.json.*;
import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

/** Paginated, licensed Wikimedia photographs. Downloads only the selected full image. */
public final class OnlineWallpaperGallery {
  static final int MODE=26;
  static final String NAME="Online Photo";
  private static final String BASE="https://commons.wikimedia.org/w/api.php";
  private static final String UA="MainChickTVOS/1.5.7 (TV wallpaper gallery; https://github.com/AnovByju)";
  private static final String[] NAV={"All","Landscapes","Mountains","Urban","Nature","Space","Mac wallpapers","On device"};
  private static final String[][] CATS={
    {"landscapes","cityscapes","mountains","forests","aurora","sunsets","lakes","waterfalls","architecture","galaxies","Alps","nebulae","twilights","Himalayas"},
    {"landscapes","sunsets","lakes","waterfalls","twilights"},
    {"mountains","Alps","Himalayas"},
    {"cityscapes","architecture"},
    {"forests","waterfalls","lakes","nature","protected areas","bodies of water","habitats","landforms"},
    {"aurora","galaxies","nebulae","astronomy"}
  };
  private static final ExecutorService LIST=Executors.newFixedThreadPool(2), WARM=Executors.newSingleThreadExecutor(), DOWNLOAD=Executors.newSingleThreadExecutor(), CANCEL=Executors.newSingleThreadExecutor();
  private static ThreadPoolExecutor pool(int size){return new ThreadPoolExecutor(size,size,0L,TimeUnit.MILLISECONDS,new ArrayBlockingQueue<Runnable>(48));}
  private static final ThreadPoolExecutor IMAGES=pool(3), ASSETS=pool(2);
  private static final LruCache<String,Bitmap> CACHE=new LruCache<String,Bitmap>(6*1024*1024){protected int sizeOf(String k,Bitmap v){return v.getByteCount();}};
  private final Activity host;private final Dialog dialog;private final FrameLayout root,panel;private final GridView grid;
  private final float u;private final TextView title,status,credits;private final ArrayList<TextView> tabs=new ArrayList<>();
  private final ArrayList<Photo> photos=new ArrayList<>();private final HashSet<String> seen=new HashSet<>();private final ConcurrentHashMap<String,PreviewJob> pending=new ConcurrentHashMap<>();private volatile HttpURLConnection selectedConnection;private final HashSet<String> failures=new HashSet<>();
  private final PhotoAdapter adapter=new PhotoAdapter();private final ArrayList<Source> sources=new ArrayList<>();
  private int cat=-1,sourceIndex=0,retries=0,macCursor=0;private volatile int token=0;private volatile boolean closed=false;private boolean busy=false,applying=false,exhausted=false;private long retryAfter=0;
  private static final class Source{final String name;String cursor="";boolean done=false;Source(String n){name="Featured pictures of "+n;}}
  private final Handler main=new Handler(Looper.getMainLooper());
  private static final java.util.concurrent.atomic.AtomicBoolean WARMED=new java.util.concurrent.atomic.AtomicBoolean();
  static void preload(Context c){if(!WARMED.compareAndSet(false,true))return;Context app=c.getApplicationContext();WARM.execute(()->{
      ArrayList<Photo> first=new ArrayList<>(MacDynamicWallpapers.cards().subList(0,4));first.addAll(MacWallpaperCatalog.photos(0,8));
      for(Photo p:first){if(CACHE.get(p.thumb)!=null)continue;try{Bitmap b=assetPreview(app,p);if(b!=null)CACHE.put(p.thumb,b);}catch(Exception|OutOfMemoryError ignored){}}
    });}
  private static Bitmap assetPreview(Context c,Photo p)throws IOException{
    try(InputStream in=c.getAssets().open(p.thumb.substring(6))){BitmapFactory.Options o=new BitmapFactory.Options();o.inPreferredConfig=Bitmap.Config.RGB_565;o.inScaled=false;return BitmapFactory.decodeStream(in,null,o);}
  }
  private static java.lang.ref.WeakReference<OnlineWallpaperGallery> active=new java.lang.ref.WeakReference<>(null);
  public static void show(Activity a){OnlineWallpaperGallery old=active.get();if(old!=null&&!old.closed)return;try{OnlineWallpaperGallery g=new OnlineWallpaperGallery(a);active=new java.lang.ref.WeakReference<>(g);g.showDialog();}catch(RuntimeException e){android.util.Log.w("OnlineWallpaper","Gallery",e);WallpaperPicker.showLocal(a);}}
  private OnlineWallpaperGallery(Activity a){
    host=a;View decor=a.getWindow().getDecorView();u=Math.min(decor.getWidth()/1920f,decor.getHeight()/1080f);
    dialog=new Dialog(a);dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);dialog.setCancelable(false);
    root=new FrameLayout(a);root.setBackgroundColor(0x29000000);root.setOnClickListener(v->close(null));panel=new FrameLayout(a);panel.setClickable(true);panel.setClipChildren(true);
    root.addView(panel,new FrameLayout.LayoutParams(px(1640),px(875),Gravity.CENTER));HomeGlass.applyPane(a,panel,46);
    place(label("Wallpaper",44,true),38,25,500,60);place(label("Explore the world / Wikimedia Commons & 512 Pixels",22,false),40,87,1000,34);
    for(int i=0;i<NAV.length;i++){final int c=i;TextView t=button(NAV[i],()->{if(c==NAV.length-1)close(()->WallpaperPicker.showLocal(host));else select(c);});tabs.add(t);place(t,38,152+i*72,256,59);}
    title=label("All",35,true);place(title,326,140,975,50);status=label("",21,false);place(status,326,194,1232,30);
    grid=new GridView(a);grid.setId(View.generateViewId());grid.setNumColumns(4);grid.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);grid.setColumnWidth(px(302));grid.setHorizontalSpacing(px(14));grid.setVerticalSpacing(px(14));grid.setPadding(px(5),px(5),px(5),px(5));grid.setClipToPadding(true);grid.setVerticalScrollBarEnabled(true);grid.setFocusable(true);grid.setFocusableInTouchMode(true);grid.setDescendantFocusability(ViewGroup.FOCUS_BLOCK_DESCENDANTS);
    GradientDrawable selector=new GradientDrawable();selector.setColor(Color.TRANSPARENT);selector.setCornerRadius(px(20));selector.setStroke(px(3),0xfffafafa);grid.setSelector(selector);grid.setDrawSelectorOnTop(true);grid.setAdapter(adapter);grid.setOnItemClickListener((parent,view,pos,id)->{if(pos>=0&&pos<photos.size())apply(photos.get(pos));});
    grid.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener(){public void onNothingSelected(AdapterView<?> p){}public void onItemSelected(AdapterView<?> p,View v,int pos,long id){if(pos>=0&&pos<photos.size()){Photo photo=photos.get(pos);credits.setText(photo.title+" / "+photo.credit);if(pos>=photos.size()-8)loadMore();}}});
    grid.setOnScrollListener(new AbsListView.OnScrollListener(){public void onScrollStateChanged(AbsListView v,int st){}public void onScroll(AbsListView v,int first,int visible,int total){if(visible>0){pruneThumbs(first,visible);if(first+visible+4>=total)loadMore();}}});
    place(grid,320,237,1284,551);
    credits=label("Choose a photo with OK to apply it.",20,false);credits.setSingleLine(true);credits.setEllipsize(android.text.TextUtils.TruncateAt.END);place(credits,326,806,1260,45);
    for(int i=0;i<tabs.size();i++){TextView t=tabs.get(i);if(i>0)t.setNextFocusUpId(tabs.get(i-1).getId());if(i+1<tabs.size())t.setNextFocusDownId(tabs.get(i+1).getId());t.setNextFocusRightId(grid.getId());}
    dialog.setContentView(root);dialog.setOnKeyListener((d,key,e)->{if(key==KeyEvent.KEYCODE_BACK){if(e.getAction()==KeyEvent.ACTION_UP)close(null);return true;}return closed;});
    dialog.setOnDismissListener(d->{closed=true;token++;cancelPending();cancelSelection();photos.clear();if(active.get()==this)active.clear();});
  }
  private int px(float n){return Math.max(1,Math.round(n*u));}
  private void place(View v,int x,int y,int w,int h){FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(px(w),px(h));lp.leftMargin=px(x);lp.topMargin=px(y);panel.addView(v,lp);}
  private TextView label(String text,int size,boolean strong){TextView t=new TextView(host);t.setText(text);t.setTextColor(strong?0xfffafafa:0xffe5e5e9);t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(size));t.setTypeface(Typeface.create(strong?"sans-serif-medium":"sans-serif",Typeface.NORMAL));t.setGravity(Gravity.CENTER_VERTICAL);t.setIncludeFontPadding(false);return t;}
  private TextView button(String text,Runnable click){TextView t=label(text,25,true);t.setGravity(Gravity.CENTER);t.setId(View.generateViewId());t.setFocusable(true);t.setFocusableInTouchMode(true);t.setClickable(true);if(click!=null)t.setOnClickListener(v->click.run());t.setOnFocusChangeListener((v,f)->style(t,tabs.indexOf(t)==cat));style(t,false);return t;}
  private void style(TextView t,boolean selected){boolean f=t.isFocused();GradientDrawable b=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{f?0x77ffffff:selected?0x44c7d8ff:0x304c4d50,f?0x4affffff:selected?0x365e7b9c:0x30333639});b.setCornerRadius(px(29));if(f)b.setStroke(px(3),0xfff7fbff);t.setBackground(b);V4Edge.apply(t,29);}
  private void showDialog(){Window w=dialog.getWindow();w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);w.addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);panel.setAlpha(0);panel.setScaleX(.97f);panel.setScaleY(.97f);dialog.show();UiSound.attach(dialog);w.setLayout(-1,-1);panel.animate().alpha(1).scaleX(1).scaleY(1).setDuration(180).setInterpolator(new DecelerateInterpolator()).start();select(0);tabs.get(0).requestFocus();}
  private void close(Runnable then){if(closed)return;closed=true;token++;cancelPending();cancelSelection();panel.animate().cancel();panel.animate().alpha(0).scaleX(.97f).scaleY(.97f).setDuration(140).withEndAction(()->{dialog.dismiss();if(then!=null)then.run();}).start();}
  private void select(int c){
    if(closed||applying)return;
    cat=c;token++;cancelPending();busy=false;exhausted=false;retries=0;retryAfter=0;sourceIndex=0;macCursor=0;sources.clear();seen.clear();photos.clear();failures.clear();
    if(c<CATS.length)for(String category:CATS[c])sources.add(new Source(category));
    title.setText(NAV[c]);for(int i=0;i<tabs.size();i++)style(tabs.get(i),i==c);grid.setNextFocusLeftId(tabs.get(c).getId());
    credits.setText("Scroll for more photos. OK downloads in high quality.");
    if(c==CATS.length){for(Photo p:MacDynamicWallpapers.cards())if(seen.add(p.id))photos.add(p);appendMac(MacWallpaperCatalog.size());exhausted=true;status.setText(MacWallpaperSchedule.TITLES.length+" dynamic collections / "+MacWallpaperCatalog.size()+" still wallpapers");adapter.notifyDataSetChanged();grid.setSelection(0);return;}
    if(c==0){for(Photo p:MacDynamicWallpapers.cards().subList(0,4))if(seen.add(p.id))photos.add(p);appendMac(4);}adapter.notifyDataSetChanged();grid.setSelection(0);loadMore();
  }
  private void appendMac(int count){for(Photo p:MacWallpaperCatalog.photos(macCursor,count))if(seen.add(p.id))photos.add(p);macCursor=Math.min(MacWallpaperCatalog.size(),macCursor+count);}
  private void loadMore(){
    if(closed||busy||applying||exhausted||cat<0||sources.isEmpty()||SystemClock.uptimeMillis()<retryAfter)return;
    Source found=null;for(int i=0;i<sources.size();i++){int idx=(sourceIndex+i)%sources.size();if(!sources.get(idx).done){found=sources.get(idx);sourceIndex=(idx+1)%sources.size();break;}}
    if(found==null){exhausted=true;status.setText(photos.size()+" photos / End of collection");return;}
    final Source src=found;final int ticket=token;final String cursor=src.cursor;busy=true;status.setText(photos.isEmpty()?"Loading photographs...":photos.size()+" photos / Loading more...");
    LIST.execute(()->{if(ticket!=token||closed)return;try{
      Page result=query(host.getApplicationContext(),src.name,cursor);int attempts=0;while(result.photos.isEmpty()&&result.next!=null&&attempts++<2&&ticket==token&&!closed)result=query(host.getApplicationContext(),src.name,result.next);final Page page=result;
      main.post(()->{if(ticket!=token||closed)return;src.cursor=page.next==null?"":page.next;src.done=page.next==null;busy=false;retries=0;int prev=photos.size();for(Photo p:page.photos)if(seen.add(p.id))photos.add(p);
        if(cat==0&&macCursor<MacWallpaperCatalog.size())appendMac(4);status.setText(photos.size()+" photos / Scroll to explore");if(photos.size()!=prev)adapter.notifyDataSetChanged();
        if(photos.size()<16||photos.size()==prev||grid.getLastVisiblePosition()+5>=photos.size())main.postDelayed(()->{if(ticket==token)loadMore();},250);
      });
    }catch(Exception ex){android.util.Log.w("OnlineWallpaper","Catalog failed",ex);main.post(()->{if(ticket!=token||closed)return;busy=false;status.setText(photos.isEmpty()?"Connection unavailable. Choose the category again to retry.":"Connection interrupted. Scroll to retry.");retryAfter=SystemClock.uptimeMillis()+3000;if(retries++<2)main.postDelayed(()->{if(ticket==token)loadMore();},3100);});}});
  }
  private final class PhotoAdapter extends BaseAdapter{
    public int getCount(){return photos.size();}public Object getItem(int p){return photos.get(p);}public long getItemId(int p){try{return Long.parseLong(photos.get(p).id);}catch(Exception e){return p;}}public boolean hasStableIds(){return true;}
    public View getView(int pos,View convert,ViewGroup parent){Thumb v=convert instanceof Thumb?(Thumb)convert:new Thumb();v.bind(photos.get(pos));v.setLayoutParams(new AbsListView.LayoutParams(-1,px(171)));return v;}
  }
  private void pruneThumbs(int first,int visible){
    HashSet<String> keep=new HashSet<>();
    for(int i=Math.max(0,first-4);i<Math.min(photos.size(),first+visible+4);i++)keep.add(photos.get(i).thumb);
    for(PreviewJob job:pending.values())if(!keep.contains(job.photo.thumb))job.cancel();
  }
  private void cancelPending(){for(PreviewJob job:pending.values())job.cancel();}
  private void cancelSelection(){HttpURLConnection c=selectedConnection;if(c!=null)CANCEL.execute(c::disconnect);}
  private void fetchThumb(Photo p){
    if(closed||applying)return;
    PreviewJob job=new PreviewJob(p,token);
    if(pending.putIfAbsent(p.thumb,job)!=null)return;
    try{job.executor.execute(job);}catch(RejectedExecutionException e){pending.remove(p.thumb,job);}
  }
  private final class PreviewJob implements Runnable {
    final Photo photo;final int ticket;final ThreadPoolExecutor executor;
    volatile boolean cancelled;volatile HttpURLConnection connection;
    PreviewJob(Photo p,int t){photo=p;ticket=t;executor=p.thumb.startsWith("asset:")?ASSETS:IMAGES;}
    boolean live(){return !cancelled&&!closed&&ticket==token;}
    void cancel(){
      if(cancelled)return;cancelled=true;executor.remove(this);pending.remove(photo.thumb,this);
      HttpURLConnection c=connection;if(c!=null)CANCEL.execute(c::disconnect);
    }
    public void run(){
      try {
        if(!live())return;
        Bitmap b=CACHE.get(photo.thumb);
        if(b==null&&photo.thumb.startsWith("asset:")){
          try{b=assetPreview(host,photo);}catch(IOException missing){b=networkPreview(photo.thumbRemote);}
        }else if(b==null){b=networkPreview(photo.thumb);}
        if(b!=null&&live()){CACHE.put(photo.thumb,b);publishThumb(photo,b,ticket);}
      }catch(Exception|OutOfMemoryError e){
        if(live())main.post(()->{if(live()){failures.add(photo.thumb);for(int i=0;i<grid.getChildCount();i++){View v=grid.getChildAt(i);if(v instanceof Thumb&&((Thumb)v).photo==photo)v.invalidate();}}});
      }finally{pending.remove(photo.thumb,this);}
    }
    Bitmap networkPreview(String source)throws IOException {
      if(source==null||!live())return null;
      int limit=photo.thumb.startsWith("asset:")?8*1024*1024:512*1024;
      byte[] data=GalleryCache.read(host,source,limit);
      if(data==null){data=fetch(source,limit,this);if(!live())return null;GalleryCache.write(host,source,data);}
      BitmapFactory.Options o=new BitmapFactory.Options();o.inPreferredConfig=Bitmap.Config.RGB_565;o.inJustDecodeBounds=true;
      BitmapFactory.decodeByteArray(data,0,data.length,o);if(o.outWidth<1||o.outHeight<1||o.outWidth>15000||o.outHeight>15000)throw new IOException("Bad preview");
      o.inSampleSize=1;while(Math.max(o.outWidth,o.outHeight)/o.inSampleSize>320)o.inSampleSize*=2;o.inJustDecodeBounds=false;
      return BitmapFactory.decodeByteArray(data,0,data.length,o);
    }
  }
  private void publishThumb(Photo p,Bitmap b,int ticket){main.post(()->{if(ticket==token&&!closed)for(int i=0;i<grid.getChildCount();i++){View v=grid.getChildAt(i);if(v instanceof Thumb&&((Thumb)v).photo==p){((Thumb)v).bitmap=b;v.invalidate();}}});}
  private final class Thumb extends View{
    Photo photo;final Paint paint=new Paint(3);Bitmap bitmap;
    Thumb(){super(host);setFocusable(false);setClickable(false);}
    void bind(Photo p){photo=p;bitmap=CACHE.get(p.thumb);setContentDescription(p.title+", "+p.credit);if(bitmap==null&&!failures.contains(p.thumb))fetchThumb(p);invalidate();}
    protected void onDraw(Canvas c){if(photo==null)return;float w=getWidth(),h=getHeight();RectF b=new RectF(px(3),px(3),w-px(3),h-px(3));Path clip=new Path();clip.addRoundRect(b,px(20),px(20),Path.Direction.CW);c.save();c.clipPath(clip);paint.setColor(0x555f646c);c.drawRect(b,paint);if(bitmap==null)bitmap=CACHE.get(photo.thumb);if(bitmap!=null&&!bitmap.isRecycled()){float z=Math.max(b.width()/bitmap.getWidth(),b.height()/bitmap.getHeight());RectF r=new RectF(b.centerX()-bitmap.getWidth()*z/2,b.centerY()-bitmap.getHeight()*z/2,b.centerX()+bitmap.getWidth()*z/2,b.centerY()+bitmap.getHeight()*z/2);paint.setColor(Color.WHITE);paint.setFilterBitmap(true);c.drawBitmap(bitmap,null,r,paint);}else{paint.setColor(0xffdedde0);paint.setTextSize(px(19));paint.setTextAlign(Paint.Align.CENTER);c.drawText(failures.contains(photo.thumb)?"Preview unavailable":"Loading...",b.centerX(),b.centerY(),paint);}c.restore();V4Edge.drawRim(c,b,px(20),Math.max(.45f,px(100)/100f));paint.setStyle(Paint.Style.FILL);if(photo.dynamicGroup>=0){paint.setColor(0xc9000000);c.drawRoundRect(px(9),h-px(36),w-px(9),h-px(7),px(9),px(9),paint);paint.setColor(0xfffafafa);paint.setTextAlign(Paint.Align.LEFT);paint.setTextSize(px(17));c.drawText(photo.title,px(18),h-px(16),paint);}
      String activeId=host.getSharedPreferences("config",0).getString("onlineWallpaperId","");if((photo.dynamicGroup>=0&&MacDynamicWallpapers.active(host,photo.dynamicGroup))||(photo.id.equals(activeId)&&NAME.equals(host.getSharedPreferences("config",0).getString("wallpaper","")))){paint.setColor(0xc9000000);c.drawCircle(w-px(27),px(27),px(18),paint);paint.setColor(0xff64e39c);paint.setStrokeWidth(px(3));c.drawLine(w-px(36),px(27),w-px(30),px(33),paint);c.drawLine(w-px(30),px(33),w-px(18),px(20),paint);}}
  }
  private void apply(Photo photo){
    if(photo.dynamicGroup>=0){if(!closed&&!applying)applyDynamic(photo);return;}
    if(closed||applying)return;
    if(photo.id.equals(host.getSharedPreferences("config",0).getString("onlineWallpaperId",""))&&new File(host.getFilesDir(),"online-wallpaper.jpg").isFile()&&NAME.equals(host.getSharedPreferences("config",0).getString("wallpaper",""))){status.setText("Already applied / available offline");return;}
    applying=true;status.setText("Downloading high-resolution wallpaper…");final int ticket=token;
    DOWNLOAD.execute(()->{File tmp=null,raw=null;try{
      String url=photo.full;
      if(url==null){JSONObject q=new JSONObject(new String(fetch(BASE+"?action=query&format=json&formatversion=2&pageids="+photo.id+"&prop=imageinfo&iiprop=url%7Csize&iiurlwidth=2560",1024*1024),java.nio.charset.StandardCharsets.UTF_8));JSONObject info=q.getJSONObject("query").getJSONArray("pages").getJSONObject(0).getJSONArray("imageinfo").getJSONObject(0);url=info.optString("thumburl",info.optString("url"));}
      raw=File.createTempFile("wallpaper-download-", ".image",host.getCacheDir());downloadSelected(url,raw,photo.full==null?16*1024*1024:72*1024*1024,ticket);
      BitmapFactory.Options b=new BitmapFactory.Options();b.inJustDecodeBounds=true;BitmapFactory.decodeFile(raw.getAbsolutePath(),b);if(b.outWidth<1000||b.outHeight<560||b.outWidth>30000||b.outHeight>30000)throw new IOException("Invalid photo dimensions");
      int target=Math.max(1920,Math.min(3840,host.getResources().getDisplayMetrics().widthPixels));int sample=1;while(b.outWidth/(sample*2)>=target&&b.outHeight/(sample*2)>=target*9/16)sample*=2;
      if("image/jpeg".equals(b.outMimeType)&&sample==1&&(long)b.outWidth*b.outHeight<=12_000_000L){
        BitmapFactory.Options probeOptions=new BitmapFactory.Options();probeOptions.inSampleSize=8;
        Bitmap probe=BitmapFactory.decodeFile(raw.getAbsolutePath(),probeOptions);
        if(probe==null)throw new IOException("Image decode failed");
        probe.recycle();tmp=raw;raw=null;
      }else{
        b.inJustDecodeBounds=false;b.inSampleSize=sample;b.inPreferredConfig=Bitmap.Config.ARGB_8888;Bitmap im=BitmapFactory.decodeFile(raw.getAbsolutePath(),b);if(im==null)throw new IOException("Image decode failed");
        tmp=File.createTempFile("online-wallpaper-", ".jpg",host.getCacheDir());try(FileOutputStream os=new FileOutputStream(tmp)){if(!im.compress(Bitmap.CompressFormat.JPEG,94,os))throw new IOException("Unable to save photo");}finally{im.recycle();raw.delete();raw=null;}
      }
      final File ready=tmp;tmp=null;main.post(()->{if(closed||ticket!=token){ready.delete();return;}try{File dest=new File(host.getFilesDir(),"online-wallpaper.jpg");android.system.Os.rename(ready.getAbsolutePath(),dest.getAbsolutePath());host.getSharedPreferences("config",0).edit().putString("wallpaper",NAME).putString("onlineWallpaperId",photo.id).putString("onlineWallpaperCredit",photo.credit+" • "+photo.title).putString("onlineWallpaperSource",photo.source).putString("onlineWallpaperLicense",photo.licenseUrl).apply();LiveWallpaper.refreshOnline(host);MacDynamicWallpapers.scheduleCleanup(host);status.setText("Wallpaper applied • saved for offline use");credits.setText(photo.credit+"  •  "+photo.title);grid.invalidateViews();}catch(Exception ex){ready.delete();status.setText("Unable to apply. Please try again.");}finally{applying=false;grid.invalidateViews(); if(grid.getLastVisiblePosition()+5>=photos.size())loadMore();}});
    }catch(Exception|OutOfMemoryError e){if(tmp!=null)tmp.delete();if(raw!=null)raw.delete();android.util.Log.w("OnlineWallpaper","Download failed",e);main.post(()->{if(!closed&&ticket==token){applying=false;status.setText("Download failed. Current wallpaper kept; try again.");grid.invalidateViews();}});}});
  }
  private void applyDynamic(Photo photo){
    final int group=photo.dynamicGroup,ticket=token,current=MacDynamicWallpapers.phase(group);applying=true;cancelPending();
    status.setText("Downloading current time-of-day image...");
    MacDynamicWallpapers.ensureSelected(host,current,ok->{
      if(closed||ticket!=token)return;applying=false;if(!ok){status.setText("Download failed. Current wallpaper kept. Try again shortly.");grid.invalidateViews();return;}
      host.getSharedPreferences("config",0).edit().putString("wallpaper",MacDynamicWallpapers.NAME).putInt("macDynamicGroup",group).apply();
      LiveWallpaper.refreshDynamic(host);MacDynamicWallpapers.prefetch(host,group);status.setText("Dynamic wallpaper applied / Other phases cache in background");credits.setText(MacWallpaperSchedule.TITLES[group]+" / Changes with local time");grid.invalidateViews();
    });
  }
  private void downloadSelected(String value,File dest,int limit,int ticket)throws IOException{
    URL url=new URL(value);String domain=url.getHost();if(!allowed(url))throw new IOException("Unsupported wallpaper source");
    if("thumb.wikimedia.org".equals(domain)&&url.getQuery()!=null)url=new URL(url.getProtocol(),url.getHost(),url.getPath());HttpURLConnection c=(HttpURLConnection)url.openConnection();c.setInstanceFollowRedirects(false);c.setConnectTimeout(8000);c.setReadTimeout(18000);c.setRequestProperty("User-Agent",UA);
    selectedConnection=c;try{if(closed||ticket!=token)throw new IOException("Selection cancelled");if(c.getResponseCode()!=200)throw new IOException("HTTP "+c.getResponseCode());if(c.getContentLengthLong()>limit)throw new IOException("Image too large");try(InputStream in=c.getInputStream();OutputStream out=new FileOutputStream(dest)){byte[] buf=new byte[32768];int n,total=0;while((n=in.read(buf))!=-1){if(closed||ticket!=token)throw new IOException("Selection cancelled");total+=n;if(total>limit)throw new IOException("Image too large");out.write(buf,0,n);}}}finally{selectedConnection=null;c.disconnect();}
  }
  private static boolean allowed(URL url){String h=url.getHost();return "https".equals(url.getProtocol())&&("commons.wikimedia.org".equals(h)||"upload.wikimedia.org".equals(h)||"thumb.wikimedia.org".equals(h)||("media.512pixels.net".equals(h)&&(url.getPath().startsWith("/downloads/macos-wallpapers-")||url.getPath().startsWith("/wp-content/uploads/"))));}
  private static String enc(String s)throws Exception{return URLEncoder.encode(s,"UTF-8");}
  private static byte[] fetch(String value,int limit)throws IOException{return fetch(value,limit,null);}
  private static byte[] fetch(String value,int limit,PreviewJob job)throws IOException{
    URL url=new URL(value);if("thumb.wikimedia.org".equals(url.getHost())&&url.getQuery()!=null)url=new URL(url.getProtocol(),url.getHost(),url.getPath());String host=url.getHost();if(!allowed(url))throw new IOException("Unsupported image source");
    HttpURLConnection c=(HttpURLConnection)url.openConnection();c.setInstanceFollowRedirects(false);c.setConnectTimeout(6500);c.setReadTimeout(9000);c.setRequestProperty("User-Agent",UA);c.setRequestProperty("Api-User-Agent",UA);
    if(job!=null)job.connection=c;try{if(job!=null&&!job.live())throw new IOException("Preview cancelled");if(c.getResponseCode()!=200)throw new IOException("HTTP "+c.getResponseCode());if(c.getContentLengthLong()>limit)throw new IOException("Image too large");try(InputStream in=c.getInputStream();ByteArrayOutputStream out=new ByteArrayOutputStream()){byte[] buf=new byte[8192];int n;while((n=in.read(buf))!=-1){if(job!=null&&!job.live())throw new IOException("Preview cancelled");if(out.size()+n>limit)throw new IOException("Image too large");out.write(buf,0,n);}return out.toByteArray();}}finally{if(job!=null)job.connection=null;c.disconnect();}
  }
  private static String metadata(JSONObject m,String key){JSONObject o=m.optJSONObject(key);if(o==null)return "";String v=Html.fromHtml(o.optString("value"),Html.FROM_HTML_MODE_LEGACY).toString().replaceAll("\\s+"," ").trim();return v.length()>180?v.substring(0,180):v;}
  static final class Photo{String id,title,thumb,thumbRemote,full,credit,source,licenseUrl;int dynamicGroup=-1;}
  static final class Page{final ArrayList<Photo> photos=new ArrayList<>();String next;}
  private static Page query(Context context,String category,String cursor)throws Exception{
    String q=BASE+"?action=query&format=json&formatversion=2&generator=categorymembers&gcmtype=file&gcmlimit=20&gcmtitle="+enc("Category:"+category)+"&prop=imageinfo&iiprop=url%7Csize%7Cmime%7Cextmetadata&iiurlwidth=160&iiextmetadatafilter=Artist%7CLicenseShortName%7CLicenseUrl";
    if(!cursor.isEmpty())q+="&gcmcontinue="+enc(cursor)+"&continue="+enc("gcmcontinue||");
    byte[] bytes=GalleryCache.read(context,q,4*1024*1024);JSONObject json=null;
    if(bytes!=null)try{json=new JSONObject(new String(bytes,java.nio.charset.StandardCharsets.UTF_8));if(json.has("error"))json=null;}catch(JSONException invalid){}
    if(json==null){bytes=fetch(q,4*1024*1024);json=new JSONObject(new String(bytes,java.nio.charset.StandardCharsets.UTF_8));if(json.has("error"))throw new IOException(json.getJSONObject("error").optString("info"));GalleryCache.write(context,q,bytes);}
    Page result=new Page();JSONObject cont=json.optJSONObject("continue");if(cont!=null)result.next=cont.optString("gcmcontinue",null);JSONObject data=json.optJSONObject("query");JSONArray pages=data==null?null:data.optJSONArray("pages");if(pages==null)return result;
    for(int i=0;i<pages.length();i++){JSONObject item=pages.getJSONObject(i);JSONArray imgs=item.optJSONArray("imageinfo");if(imgs==null||imgs.length()==0)continue;JSONObject info=imgs.getJSONObject(0);int w=info.optInt("width"),h=info.optInt("height");if(w<1920||h<1080||w/(float)h<1.4f||w/(float)h>2.7f||!"image/jpeg".equals(info.optString("mime")))continue;JSONObject m=info.optJSONObject("extmetadata");if(m==null)continue;
      String license=metadata(m,"LicenseShortName");if(!(license.startsWith("CC BY")||license.startsWith("CC0")||license.equalsIgnoreCase("Public domain")))continue;String artist=metadata(m,"Artist"),thumb=info.optString("thumburl");if(thumb.isEmpty()||artist.isEmpty())continue;
      Photo p=new Photo();p.id=item.optString("pageid");p.title=item.optString("title").replaceFirst("^File:","").replaceFirst("(?i)\\.jpe?g$","").replace('_',' ');p.thumb=thumb;p.credit=artist+" / "+license;p.licenseUrl=metadata(m,"LicenseUrl");p.source=info.optString("descriptionurl");result.photos.add(p);
    }return result;
  }
}
