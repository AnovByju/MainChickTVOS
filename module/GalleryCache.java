package com.ansub.tvhome;
import android.content.Context;
import java.io.*;
import java.security.MessageDigest;
import java.util.*;

final class GalleryCache {
  private static final long CAP=12L*1024*1024,TTL=24L*60*60*1000;
  private static File file(Context c,String key)throws Exception{
    byte[] hash=MessageDigest.getInstance("SHA-256").digest(key.getBytes("UTF-8"));
    StringBuilder hex=new StringBuilder();for(byte b:hash){int n=b&255;hex.append(Character.forDigit(n>>4,16)).append(Character.forDigit(n&15,16));}
    File dir=new File(c.getCacheDir(),"gallery-preview-v1");if(!dir.isDirectory())dir.mkdirs();
    return new File(dir,hex+".cache");
  }
  static synchronized byte[] read(Context c,String key,int limit){
    try{File f=file(c,key);long length=f.length();if(!f.isFile()||length<=0||length>limit||System.currentTimeMillis()-f.lastModified()>TTL)return null;
      try(DataInputStream in=new DataInputStream(new FileInputStream(f))){byte[] bytes=new byte[(int)length];in.readFully(bytes);return in.read()==-1?bytes:null;}
    }catch(Exception ignored){return null;}
  }
  static synchronized void write(Context c,String key,byte[] bytes){
    if(bytes==null||bytes.length==0||bytes.length>CAP)return;
    File tmp=null;
    try{File f=file(c,key);tmp=File.createTempFile("preview-", ".tmp", f.getParentFile());try(OutputStream out=new FileOutputStream(tmp)){out.write(bytes);}
      android.system.Os.rename(tmp.getAbsolutePath(),f.getAbsolutePath());tmp=null;
      File[] files=f.getParentFile().listFiles((d,n)->n.endsWith(".cache"));if(files==null)return;Arrays.sort(files,Comparator.comparingLong(File::lastModified));
      long total=0;for(File x:files)total+=x.length();
      for(File x:files){if(total<=CAP&&System.currentTimeMillis()-x.lastModified()<=TTL)break;long n=x.length();if(x.delete())total-=n;}
    }catch(Exception ignored){}finally{if(tmp!=null)tmp.delete();}
  }
}
