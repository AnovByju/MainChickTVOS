package com.ansub.tvhome;

import android.graphics.*;
import android.os.Build;
import android.os.SystemClock;
import android.animation.ValueAnimator;
import java.lang.ref.WeakReference;

/** A single bounded art transition shared by the views displaying a media session. */
final class ArtworkFade {
    static final long DURATION_MS=1000L;
    private final int side;
    private Bitmap oldArt,current;
    private long started=-1L;
    private boolean initialized;
    private String identity="";
    private WeakReference<Bitmap> lastRaw=new WeakReference<>(null);
    private int lastRawGeneration=-1;
    private int version;

    ArtworkFade(int side){this.side=Math.max(1,Math.min(200,side));}
    Bitmap current(){return current;}
    Bitmap previous(){return oldArt;}
    int version(){return version;}
    static float fractionAt(long started,long now){
        return started<0?1f:Math.max(0f,Math.min(1f,(now-started)/(float)DURATION_MS));
    }
    float fraction(){
        float f=fractionAt(started,SystemClock.uptimeMillis());
        if(f>=1f){oldArt=null;started=-1L;}
        return f;
    }
    static int alpha(float f){return Math.max(0,Math.min(255,Math.round(255f*f)));}
    boolean update(String key,Bitmap raw){
        key=key==null?"":key;
        boolean sameIdentity=identity.equals(key);
        identity=key;
        if(raw!=null&&raw.isRecycled())raw=null;
        Bitmap next=null;
        if(raw!=null){
            int generation=raw.getGenerationId();
            if(lastRaw.get()==raw&&lastRawGeneration==generation&&current!=null&&!current.isRecycled())return false;
            next=normalize(raw);
            // Failure to read a new image must not make otherwise valid cover art disappear.
            if(next==null)return false;
            lastRaw=new WeakReference<>(raw);lastRawGeneration=generation;
        }else{
            lastRaw=new WeakReference<>(null);lastRawGeneration=-1;
            // Metadata can briefly omit art for the same track. Retain its last known cover.
            if(sameIdentity&&current!=null)return false;
        }
        if(initialized&&equal(current,next)){if(next!=null&&next!=current)next.recycle();return false;}
        long now=SystemClock.uptimeMillis();
        if(!initialized||!motionEnabled()){
            oldArt=null;started=-1L;
        }else{
            float f=fractionAt(started,now);
            // Preserve the visible blend when another real album cover arrives mid-fade.
            // At rest we retain only one normalized bitmap; during a fade at most two.
            if(f<1f&&oldArt!=null&&current!=null){
                Bitmap composite=composite(oldArt,current,f);
                oldArt=composite!=null?composite:(f<.5f?oldArt:current);
            }else if(f<1f&&f<.5f){
                // A placeholder is view-specific; retain the dominant layer if interrupted.
            }else oldArt=current;
            started=now;
        }
        initialized=true;current=next;version++;return true;
    }
    void clear(){
        boolean changed=initialized||oldArt!=null||current!=null;
        // A render node may still be displaying a previous bitmap: release references, do not recycle.
        initialized=false;oldArt=null;current=null;identity="";lastRaw=new WeakReference<>(null);
        lastRawGeneration=-1;started=-1L;if(changed)version++;
    }
    private static boolean equal(Bitmap a,Bitmap b){
        if(a==b)return true;if(a==null||b==null)return false;
        try{return a.sameAs(b);}catch(RuntimeException ignored){return false;}
    }
    private static boolean motionEnabled(){return Build.VERSION.SDK_INT<26||ValueAnimator.areAnimatorsEnabled();}
    private Bitmap normalize(Bitmap raw){
        Bitmap source=raw,temp=null,out=null;
        try{
            if(Build.VERSION.SDK_INT>=26&&raw.getConfig()==Bitmap.Config.HARDWARE){
                temp=raw.copy(Bitmap.Config.ARGB_8888,false);if(temp==null)return null;source=temp;
            }
            int size=Math.min(source.getWidth(),source.getHeight());
            if(size<1)return null;
            int x=(source.getWidth()-size)/2,y=(source.getHeight()-size)/2;
            out=Bitmap.createBitmap(side,side,Bitmap.Config.ARGB_8888);
            Canvas c=new Canvas(out);Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
            c.drawBitmap(source,new Rect(x,y,x+size,y+size),new Rect(0,0,side,side),p);
            return out;
        }catch(RuntimeException|OutOfMemoryError ignored){if(out!=null)out.recycle();return null;}
        finally{if(temp!=null)temp.recycle();}
    }
    private Bitmap composite(Bitmap from,Bitmap to,float fraction){
        Bitmap out=null;
        try{
            out=Bitmap.createBitmap(side,side,Bitmap.Config.ARGB_8888);
            Canvas c=new Canvas(out);Paint paint=new Paint(Paint.FILTER_BITMAP_FLAG);
            RectF dst=new RectF(0,0,side,side);
            paint.setAlpha(255);c.drawBitmap(from,null,dst,paint);
            paint.setAlpha(alpha(fraction));c.drawBitmap(to,null,dst,paint);
            return out;
        }catch(RuntimeException|OutOfMemoryError ignored){if(out!=null)out.recycle();return null;}
    }
    // The new opaque album tile overlays the old opaque tile; this avoids a dark dip
    // during a normal image-to-image transition. For a placeholder, each layer fades.
    interface Placeholder {void draw(int alpha);}
    void draw(Canvas c,Paint paint,RectF dst,float fraction,Placeholder fallback){
        Bitmap from=previous(),to=current();
        if(fraction<1f){
            if(from!=null){paint.setAlpha(to!=null?255:alpha(1f-fraction));c.drawBitmap(from,null,dst,paint);}
            else if(fallback!=null)fallback.draw(alpha(1f-fraction));
        }
        if(to!=null){paint.setAlpha(alpha(fraction));c.drawBitmap(to,null,dst,paint);}
        else if(fallback!=null)fallback.draw(alpha(fraction));
        paint.setAlpha(255);
    }
}
