package com.ansub.tvhome;

import android.content.Context;
import android.graphics.*;
import android.widget.TextClock;
import android.view.View;
import java.text.SimpleDateFormat;
import java.util.*;

/** High contrast, beveled glass glyphs with an optically lit rim. */
public final class GlassClock extends TextClock {
  private final Paint glyph=new Paint(3);
  private final Path outline=new Path();
  private final RectF bounds=new RectF();
  public GlassClock(Context context){super(context);setIncludeFontPadding(false);setSingleLine(true);setTypeface(Typeface.create("sans-serif-black",Typeface.NORMAL));setFontFeatureSettings("tnum");setGravity(android.view.Gravity.CENTER);}
  @Override protected void onDraw(Canvas c){
    String text=getText().toString();if(text.isEmpty())return;float size=getTextSize();glyph.setTypeface(getTypeface());glyph.setTextSize(size);outline.reset();glyph.getTextPath(text,0,text.length(),0,0,outline);outline.computeBounds(bounds,true);
    float x=(getWidth()-bounds.width())/2-bounds.left,y=(getHeight()-bounds.height())/2-bounds.top;
    c.save();c.translate(x,y);drawGlass(c,outline,bounds,Math.max(1,size*.027f),null,null);c.restore();
  }
  static void drawGlass(Canvas c,Path path,RectF box,float edge,Bitmap refract,RectF target){
    Paint p=new Paint(3);p.setStyle(Paint.Style.STROKE);p.setStrokeJoin(Paint.Join.ROUND);p.setStrokeWidth(edge*3.5f);p.setColor(0xbe111b2d);c.drawPath(path,p);
    p.setStyle(Paint.Style.FILL);p.setShader(new LinearGradient(box.left,box.top,box.right,box.bottom,new int[]{0xfff5fbff,0xffa6bdcf,0xffe1f1ff,0xff7f9db7,0xffe6f5ff},new float[]{0,.27f,.50f,.76f,1},Shader.TileMode.CLAMP));c.drawPath(path,p);p.setShader(null);
    if(refract!=null&&target!=null){c.save();c.clipPath(path);p.setAlpha(82);c.drawBitmap(refract,null,target,p);c.restore();p.setAlpha(255);p.setShader(new LinearGradient(box.left,box.top,box.right,box.bottom,new int[]{0xd0ffffff,0x446f91b0,0xb8e4f1ff,0x4a536d88},new float[]{0,.35f,.54f,1},Shader.TileMode.CLAMP));c.drawPath(path,p);p.setShader(null);}
    p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(edge);p.setShader(new LinearGradient(box.left,box.top,box.right,box.bottom,new int[]{0xffffffff,0xfff6fbff,0xff8498ae,0xffdeefff},new float[]{0,.32f,.68f,1},Shader.TileMode.CLAMP));c.drawPath(path,p);p.setShader(null);
  }
  static void glyphPath(String text,float size,Path path,RectF bounds){Paint p=new Paint(3);p.setTypeface(Typeface.create("sans-serif-black",Typeface.NORMAL));p.setTextSize(size);path.reset();p.getTextPath(text,0,text.length(),0,0,path);path.computeBounds(bounds,true);}
}
