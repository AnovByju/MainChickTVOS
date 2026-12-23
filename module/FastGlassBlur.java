package com.ansub.tvhome;
import android.graphics.Bitmap;
/** Three separable sliding box filters approximate a Gaussian without per-pixel kernels. */
final class FastGlassBlur {
  private FastGlassBlur(){}
  static Bitmap apply(Bitmap b,int radius){
    if(b==null||b.isRecycled())return null;
    try{int w=b.getWidth(),h=b.getHeight();int[] a=new int[w*h],c=new int[a.length];b.getPixels(a,0,w,0,0,w,h);
      for(int i=0;i<3;i++){int r=(i==1?radius+1:radius);pass(a,c,w,h,r,true);pass(c,a,w,h,r,false);}
      b.setPixels(a,0,w,0,0,w,h);return b;
    }catch(RuntimeException|OutOfMemoryError e){return b;}
  }
  private static int clamp(int v,int max){return v<0?0:v>max?max:v;}
  private static void pass(int[] src,int[] dst,int w,int h,int rad,boolean horizontal){
    int length=horizontal?w:h,lines=horizontal?h:w,step=horizontal?1:w,n=2*rad+1;
    for(int line=0;line<lines;line++){
      int base=horizontal?line*w:line;int red=0,green=0,blue=0;
      for(int k=-rad;k<=rad;k++){int v=src[base+clamp(k,length-1)*step];red+=(v>>>16)&255;green+=(v>>>8)&255;blue+=v&255;}
      for(int i=0;i<length;i++){
        dst[base+i*step]=0xff000000|((red/n)<<16)|((green/n)<<8)|(blue/n);
        int old=src[base+clamp(i-rad,length-1)*step],next=src[base+clamp(i+rad+1,length-1)*step];red+=((next>>>16)&255)-((old>>>16)&255);green+=((next>>>8)&255)-((old>>>8)&255);blue+=(next&255)-(old&255);
      }
    }
  }
}
