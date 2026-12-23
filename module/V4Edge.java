package com.ansub.tvhome;

import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.view.View;

/** V4's single low-sheen edge: softly lit ends with directional darker side edges. */
final class V4Edge extends Drawable {
  final View view;final float radius,unit;final Paint paint=new Paint(Paint.ANTI_ALIAS_FLAG);final RectF box=new RectF();
  private LinearGradient vertical,horizontal;
  V4Edge(View v,float r){view=v;radius=r;unit=Math.max(.45f,v.getResources().getDisplayMetrics().widthPixels/1920f);}
  static void apply(View v,float radius){Drawable f=v.getForeground();if(!(f instanceof V4Edge)||((V4Edge)f).radius!=radius)v.setForeground(new V4Edge(v,radius));}
  @Override protected void onBoundsChange(Rect b){super.onBoundsChange(b);box.set(b);box.inset(.95f*unit,.95f*unit);if(box.width()>0&&box.height()>0){vertical=vertical(box);horizontal=horizontal(box);}}
  static LinearGradient vertical(RectF b){return new LinearGradient(0,b.top,0,b.bottom,new int[]{0x8effffff,0x23ffffff,0x1affffff,0x7dffffff},new float[]{0,.27f,.72f,1},Shader.TileMode.CLAMP);}
  static LinearGradient horizontal(RectF b){return new LinearGradient(b.left,0,b.right,0,new int[]{0x73000000,0,0,0x64000000},new float[]{0,.065f,.935f,1},Shader.TileMode.CLAMP);}
  @Override public void draw(Canvas c){if(vertical==null||horizontal==null)return;drawInternal(c,box,Math.min(radius*unit,box.height()/2f),unit,paint,vertical,horizontal);}
  static void drawRim(Canvas c,RectF b,float radius,float unit){if(b.width()<=1||b.height()<=1)return;drawInternal(c,b,Math.min(radius,b.height()/2f),unit,new Paint(Paint.ANTI_ALIAS_FLAG),vertical(b),horizontal(b));}
  private static void drawInternal(Canvas c,RectF b,float r,float u,Paint p,Shader v,Shader h){p.setStyle(Paint.Style.STROKE);p.setColor(Color.WHITE);p.setStrokeWidth(Math.max(.7f,1.6f*u));p.setShader(v);c.drawRoundRect(b,r,r,p);p.setStrokeWidth(Math.max(.6f,1.2f*u));p.setShader(h);c.drawRoundRect(b,r,r,p);p.setShader(null);p.setStyle(Paint.Style.FILL);}
  @Override public void setAlpha(int a){}@Override public void setColorFilter(ColorFilter f){}@Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
}
