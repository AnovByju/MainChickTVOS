package com.ansub.tvhome;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.Consumer;

/** Only caches chosen dynamic collection stills. All I/O happens off the UI thread. */
final class MacDynamicWallpapers {
  static final int MODE=27;
  static final String NAME="Mac Dynamic";
  private static final String UA="MainChickTVOS/1.5.7 (personal wallpaper gallery; https://github.com/AnovByju)";
  private static final Handler MAIN=new Handler(Looper.getMainLooper());
  private static final ExecutorService IO=Executors.newSingleThreadExecutor(r->{Thread t=new Thread(r,"mac-wallpaper-cache");t.setDaemon(true);return t;});
  private static final ThreadPoolExecutor FOREGROUND=(ThreadPoolExecutor)Executors.newFixedThreadPool(1,r->{Thread t=new Thread(r,"mac-wallpaper-selected");t.setDaemon(true);return t;});
  private static final ThreadPoolExecutor BACKGROUND=(ThreadPoolExecutor)Executors.newFixedThreadPool(1,r->{Thread t=new Thread(r,"mac-wallpaper-next-phase");t.setDaemon(true);return t;});
  private static final HashMap<Integer,Work> PENDING=new HashMap<>();
  private static final class Work implements Runnable {
    final Context app;final int index;final ArrayList<Consumer<Boolean>> callbacks=new ArrayList<>();
    Work(Context a,int i){app=a;index=i;}
    public void run(){
      boolean success=false;try{download(app,index);success=true;}catch(Exception|OutOfMemoryError e){android.util.Log.w("MacDynamic","Variant "+index+" failed",e);}
      final boolean ok=success;synchronized(PENDING){PENDING.remove(index);if(ok)RETRY.remove(index);else RETRY.put(index,System.currentTimeMillis()+90_000);}
      MAIN.post(()->{for(Consumer<Boolean> callback:callbacks)callback.accept(ok);if(ok)scheduleCleanup(app);});
    }
  }
  private static final HashMap<Integer,Long> RETRY=new HashMap<>();
  private static Runnable cleanupAction;
  private static long cleanupDeadline=0;
  private static int prefetching=-1;
  private static SharedPreferences prefs(Context c){return c.getSharedPreferences("config",0);}
  static int group(Context c){return prefs(c).getInt("macDynamicGroup",-1);}
  static boolean active(Context c,int group){return NAME.equals(prefs(c).getString("wallpaper",""))&&group(c)==group&&MacWallpaperSchedule.valid(group);}
  static int phase(int group){return MacWallpaperSchedule.phaseAtHour(group,Calendar.getInstance().get(Calendar.HOUR_OF_DAY));}
  static String filename(int index){return "mac-dynamic-"+index+".jpg";}
  static File file(Context c,int index){return new File(c.getFilesDir(),filename(index));}
  static boolean ready(Context c,int index){return index>=0&&file(c,index).isFile()&&file(c,index).length()>4096;}
  static int fallback(Context c,int group){if(!MacWallpaperSchedule.valid(group))return -1;for(int i:MacWallpaperSchedule.VARIANTS[group])if(ready(c,i))return i;return -1;}
  static String credit(int index){return MacWallpaperCatalog.photos(index,1).get(0).title+" / Apple / 512 Pixels";}
  static ArrayList<OnlineWallpaperGallery.Photo> cards(){
    ArrayList<OnlineWallpaperGallery.Photo> out=new ArrayList<>();
    for(int g=0;g<MacWallpaperSchedule.TITLES.length;g++){OnlineWallpaperGallery.Photo p=MacWallpaperCatalog.photos(phase(g),1).get(0);p.title=MacWallpaperSchedule.TITLES[g]+" Dynamic";p.id="mac-dynamic-"+g;p.dynamicGroup=g;p.credit="Changes with local time / Apple / 512 Pixels";out.add(p);}return out;
  }
  static void ensure(Context context,int index,Consumer<Boolean> completion){ensure(context,index,completion,true,false);}
  static void ensureSelected(Context context,int index,Consumer<Boolean> completion){ensure(context,index,completion,true,true);}
  private static void ensure(Context context,int index,Consumer<Boolean> completion,boolean foreground,boolean explicit){
    Context app=context.getApplicationContext();if(index<0||index>=MacWallpaperCatalog.size()){if(completion!=null)MAIN.post(()->completion.accept(false));return;}
    if(ready(app,index)){if(completion!=null)MAIN.post(()->completion.accept(true));return;}
    synchronized(PENDING){
      Work work=PENDING.get(index);if(work!=null){
        if(completion!=null)work.callbacks.add(completion);
        if(foreground&&BACKGROUND.remove(work))FOREGROUND.execute(work);
        return;
      }
      Long retry=RETRY.get(index);if(!explicit&&retry!=null&&System.currentTimeMillis()<retry){if(completion!=null)MAIN.post(()->completion.accept(false));return;}
      work=new Work(app,index);if(completion!=null)work.callbacks.add(completion);PENDING.put(index,work);
      (foreground?FOREGROUND:BACKGROUND).execute(work);
    }
  }
  static void prefetch(Context context,int group){
    Context app=context.getApplicationContext();if(!active(app,group)||prefetching==group)return;
    prefetching=group;prefetchNext(app,group,0);
  }
  private static void prefetchNext(Context app,int group,int pos){
    if(!active(app,group)||prefetching!=group||pos>=MacWallpaperSchedule.VARIANTS[group].length){if(prefetching==group)prefetching=-1;return;}
    int index=MacWallpaperSchedule.VARIANTS[group][pos];
    if(ready(app,index)){prefetchNext(app,group,pos+1);return;}
    ensure(app,index,ok->prefetchNext(app,group,pos+1),false,false);
  }
  private static void download(Context c,int index)throws Exception{
    if(ready(c,index))return;String link=MacWallpaperCatalog.photos(index,1).get(0).full;
    URL url=new URL(link);if(!"https".equals(url.getProtocol())||!"media.512pixels.net".equals(url.getHost())||!url.getPath().startsWith("/downloads/macos-wallpapers-6k/"))throw new IOException("Unsupported source");
    File raw=File.createTempFile("mac-dynamic-raw-", ".image",c.getCacheDir()),out=null;
    HttpURLConnection conn=(HttpURLConnection)url.openConnection();conn.setInstanceFollowRedirects(false);conn.setConnectTimeout(8000);conn.setReadTimeout(20000);conn.setRequestProperty("User-Agent",UA);
    try{
      int limit=72*1024*1024;if(conn.getResponseCode()!=200||conn.getContentLengthLong()>limit)throw new IOException("Image unavailable or too large");
      try(InputStream in=conn.getInputStream();FileOutputStream dest=new FileOutputStream(raw)){byte[] buf=new byte[32768];int n,total=0;while((n=in.read(buf))!=-1){total+=n;if(total>limit)throw new IOException("Image too large");dest.write(buf,0,n);}}
      BitmapFactory.Options b=new BitmapFactory.Options();b.inJustDecodeBounds=true;BitmapFactory.decodeFile(raw.getAbsolutePath(),b);if(b.outWidth<1000||b.outHeight<560||b.outWidth>30000||b.outHeight>30000)throw new IOException("Invalid image");
      Bitmap im;
      if(android.os.Build.VERSION.SDK_INT>=28){
        im=android.graphics.ImageDecoder.decodeBitmap(android.graphics.ImageDecoder.createSource(raw),(decoder,info,source)->{
          android.util.Size dimensions=info.getSize();
          float factor=Math.min(1f,3840f/Math.max(dimensions.getWidth(),dimensions.getHeight()));
          decoder.setAllocator(android.graphics.ImageDecoder.ALLOCATOR_SOFTWARE);
          if(factor<1f)decoder.setTargetSize(Math.max(1,Math.round(dimensions.getWidth()*factor)),Math.max(1,Math.round(dimensions.getHeight()*factor)));
        });
      }else{
        int sample=1;while(Math.max(b.outWidth,b.outHeight)/sample>4096)sample*=2;
        b.inSampleSize=sample;b.inJustDecodeBounds=false;b.inPreferredConfig=Bitmap.Config.RGB_565;
        im=BitmapFactory.decodeFile(raw.getAbsolutePath(),b);
      }
      if(im==null)throw new IOException("Decode failed");
      out=File.createTempFile("mac-dynamic-save-", ".jpg",c.getCacheDir());try(FileOutputStream os=new FileOutputStream(out)){if(!im.compress(Bitmap.CompressFormat.JPEG,94,os))throw new IOException("Save failed");}finally{im.recycle();}
      android.system.Os.rename(out.getAbsolutePath(),file(c,index).getAbsolutePath());out=null;android.util.Log.i("MacDynamic","Cached variant "+index);
    }finally{conn.disconnect();raw.delete();if(out!=null)out.delete();}
  }
  /** Reclaim only app-managed downloads, never original assets/user pictures. */
  static void scheduleCleanup(Context context){Context app=context.getApplicationContext();long due=System.currentTimeMillis()+180_000L;prefs(app).edit().putLong("wallpaperCleanupAt",due).apply();arm(app,due);}
  static void restoreCleanup(Context context){Context app=context.getApplicationContext();long due=prefs(app).getLong("wallpaperCleanupAt",0);if(due==0){scheduleCleanup(app);return;}if(cleanupDeadline!=due)arm(app,due);}
  private static void arm(Context app,long due){if(cleanupAction!=null)MAIN.removeCallbacks(cleanupAction);cleanupDeadline=due;cleanupAction=()->{if(cleanupDeadline!=due)return;cleanupAction=null;cleanupDeadline=0;IO.execute(()->cleanup(app,due));};MAIN.postDelayed(cleanupAction,Math.max(0,due-System.currentTimeMillis()));}
  private static void cleanup(Context app,long due){
    SharedPreferences p=prefs(app);if(p.getLong("wallpaperCleanupAt",0)!=due)return;
    String mode=p.getString("wallpaper","");int g=group(app);HashSet<Integer> keep=new HashSet<>();if(NAME.equals(mode)&&MacWallpaperSchedule.valid(g))for(int i:MacWallpaperSchedule.VARIANTS[g])keep.add(i);
    int deleted=0;for(int i=0;i<MacWallpaperCatalog.size();i++){if(p.getLong("wallpaperCleanupAt",0)!=due)return;if(!keep.contains(i)){File stale=file(app,i);if(stale.isFile()&&stale.delete())deleted++;}}
    if(!OnlineWallpaperGallery.NAME.equals(mode)){File stale=new File(app.getFilesDir(),"online-wallpaper.jpg");if(stale.isFile()&&stale.delete())deleted++;}
    if(p.getLong("wallpaperCleanupAt",0)==due)p.edit().remove("wallpaperCleanupAt").apply();android.util.Log.i("MacDynamic","Cleaned "+deleted+" unused downloaded wallpapers");
  }
}
