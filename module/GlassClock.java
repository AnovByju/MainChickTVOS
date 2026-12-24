package com.ansub.tvhome;

import android.content.Context;
import android.graphics.*;
import android.widget.TextClock;

/** High contrast, beveled glass glyphs with an optically lit rim. */
public final class GlassClock extends TextClock {
  public static final String[] STYLE_LABELS={"Modern","Condensed","Classic","Thin","Light","Mono","Serif","Bold","Italic"};
  public static final String STYLE_PREF="clockStyle";
  public static final String HOME_SIZE_PREF="clockHomeSize";
  public static final String COLOR_PREF="clockColor";
  public static final String[] COLOR_LABELS={"White","Black","Gray"};
  private static int clampColor(int index){return Math.max(0,Math.min(2,index));}
  public static int getColor(Context c){return clampColor(c.getSharedPreferences("config",0).getInt(COLOR_PREF,0));}
  public static void setColor(Context c,int index){c.getSharedPreferences("config",0).edit().putInt(COLOR_PREF,clampColor(index)).apply();}
  static int dateColor(int index){return index==1?0xff181b1e:index==2?0xff9a9a9a:0xfff8fcff;}
  static int dateContrast(int index){return index==1?0xdde8edf2:0xd414263a;}
  private static final Typeface[] STYLES={
    Typeface.create("sans-serif-medium",Typeface.NORMAL),
    Typeface.create("sans-serif-condensed",Typeface.BOLD),
    Typeface.create("serif",Typeface.BOLD),
    Typeface.create("sans-serif-thin",Typeface.NORMAL),
    Typeface.create("sans-serif-light",Typeface.NORMAL),
    Typeface.create("monospace",Typeface.NORMAL),
    Typeface.create("serif",Typeface.NORMAL),
    Typeface.create("sans-serif-black",Typeface.NORMAL),
    Typeface.create("sans-serif",Typeface.ITALIC)
  };
  private static final Typeface CLOCK_FONT=STYLES[0];
  private static int clampStyle(int style){return Math.max(0,Math.min(STYLES.length-1,style));}
  public static int getStyle(Context c){return clampStyle(c.getSharedPreferences("config",0).getInt(STYLE_PREF,0));}
  public static void setStyle(Context c,int style){c.getSharedPreferences("config",0).edit().putInt(STYLE_PREF,clampStyle(style)).apply();}
  public static Typeface styleTypeface(int style){return STYLES[clampStyle(style)];}
  public static int getHomeSize(Context c){return Math.max(70,Math.min(150,c.getSharedPreferences("config",0).getInt(HOME_SIZE_PREF,100)));}
  public static void setHomeSize(Context c,int size){c.getSharedPreferences("config",0).edit().putInt(HOME_SIZE_PREF,Math.max(70,Math.min(150,size))).apply();}
  private final DigitLine line=new DigitLine();
  public GlassClock(Context context){super(context);setIncludeFontPadding(false);setSingleLine(true);setTypeface(CLOCK_FONT);setFontFeatureSettings("tnum");setGravity(android.view.Gravity.CENTER);}
  @Override protected void onDraw(Canvas c){
    String text=getText().toString().replaceFirst("(?i)\\s*(am|pm)$","");if(text.isEmpty())return;
    float size=getTextSize();line.setColor(getColor(getContext()));line.update(text,size,getStyle(getContext()));
    float x=(getWidth()-line.visible.width())/2-line.visible.left,y=(getHeight()-line.bounds.height())/2-line.bounds.top;
    c.save();c.translate(x,y);line.draw(c,Math.max(1,size*.027f),null,null);c.restore();
    if(line.animating()&&isShown())postInvalidateOnAnimation();
  }

  /** Fixed-width digit slots, with a fade of changed glyphs only. */
  static final class DigitLine {
    static final long DURATION=180;
    final RectF bounds=new RectF(),visible=new RectF();
    final RectF metric=new RectF();
    final Paint glyph=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
    final Path complete=new Path(),stable=new Path(),outgoing=new Path(),incoming=new Path();
    final Path single=new Path();
    final GlassBrush brush=new GlassBrush();
    String text="";
    float size=-1;
    int style=-1;
    long began=-1;
    DigitLine(){glyph.setTypeface(CLOCK_FONT);}
    void setColor(int color){brush.setColor(color);}
    String normalized(String str){
      // Keep natural one-digit hours without a leading blank or AM/PM suffix.
      return str;
    }
    float advance(char ch,int i,float digit,float marker){
      if(ch==':')return glyph.measureText(":");
      if(Character.isDigit(ch))return digit;
      if(ch==' ')return glyph.measureText(" ");
      return marker;
    }
    void add(Path dest,char ch,float x,float cell){
      if(Character.isWhitespace(ch))return;
      String str=String.valueOf(ch);single.reset();
      glyph.getTextPath(str,0,str.length(),0,0,single);
      single.computeBounds(metric,true);
      single.offset(x+(cell-metric.width())*.5f-metric.left,0);
      dest.addPath(single);
    }
    boolean update(String raw,float newSize){return update(raw,newSize,0);}
    boolean update(String raw,float newSize,int newStyle){
      newStyle=clampStyle(newStyle);
      String next=normalized(raw);
      if(next.equals(text)&&size==newSize&&style==newStyle)return false;
      final String old=text;
      final boolean tween=!old.isEmpty()&&size==newSize&&style==newStyle&&old.length()==next.length();
      text=next;size=newSize;style=newStyle;glyph.setTypeface(styleTypeface(style));
      glyph.setTextSize(size);
      float digit=0,marker=0;
      for(char ch='0';ch<='9';ch++)digit=Math.max(digit,glyph.measureText(String.valueOf(ch)));
      for(int i=0;i<next.length();i++)if(Character.isDigit(next.charAt(i)))digit=Math.max(digit,glyph.measureText(String.valueOf(next.charAt(i))));
      for(char ch='A';ch<='Z';ch++)marker=Math.max(marker,glyph.measureText(String.valueOf(ch)));
      marker=Math.max(marker,glyph.measureText("M"));
      single.reset();glyph.getTextPath("0123456789",0,10,0,0,single);single.computeBounds(metric,true);
      final float top=metric.top,bottom=metric.bottom;
      stable.reset();complete.reset();outgoing.reset();incoming.reset();
      float x=0;boolean changed=false;
      for(int i=0;i<next.length();i++){
        char ch=next.charAt(i);
        float width=advance(ch,i,digit,marker);
        add(complete,ch,x,width);
        if(tween&&old.charAt(i)!=ch){add(outgoing,old.charAt(i),x,width);add(incoming,ch,x,width);changed=true;}
        else add(stable,ch,x,width);
        x+=width;
      }
      bounds.set(0,top,x,bottom);complete.computeBounds(visible,true);
      began=changed?android.os.SystemClock.uptimeMillis():-1;
      return true;
    }
    float fraction(){
      if(began<0)return 1;
      float f=Math.min(1f,(android.os.SystemClock.uptimeMillis()-began)/(float)DURATION);
      return f*f*(3-2*f);
    }
    boolean animating(){return fraction()<1;}
    void draw(Canvas c,float edge,Bitmap refract,RectF target){
      float f=fraction();
      if(f>=1){began=-1;brush.draw(c,complete,bounds,edge,refract,target);return;}
      brush.draw(c,stable,bounds,edge,refract,target);
      brush.draw(c,outgoing,bounds,edge,refract,target,Math.round(255*(1-f)));
      brush.draw(c,incoming,bounds,edge,refract,target,Math.round(255*f));
    }
  }
  /** Reused per view. Only allocates shaders when glyph bounds change. */
  static final class GlassBrush {
    final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);
    final RectF last=new RectF();
    LinearGradient face,gloss,rim;int outlineOpacity=190;float outlineWidth=3.5f;
    int color=0;
    void setColor(int index){index=clampColor(index);if(color!=index){color=index;face=null;}}
    int outlineColor(){return color==1?0xffe2e7eb:0xff111b2d;}
    void prepare(RectF box){
      if(face!=null&&last.equals(box))return;
      last.set(box);
      int[] faceColors=color==1?new int[]{0xff33383d,0xff0e1115,0xff292d31,0xff080b0e,0xff303438}:color==2?new int[]{0xffbfc2c5,0xff777c81,0xffaeb3b6,0xff686d72,0xffb9bdc0}:new int[]{0xfff5fbff,0xffa6bdcf,0xffe1f1ff,0xff7f9db7,0xffe6f5ff};
      int[] glossColors=color==1?new int[]{0x506e737a,0x4420262c,0x785b6269,0x4a12171c}:color==2?new int[]{0x80d2d5d8,0x44777b81,0x90bfc3c6,0x4a53585d}:new int[]{0xd0ffffff,0x446f91b0,0xb8e4f1ff,0x4a536d88};
      int[] rimColors=color==1?new int[]{0xff8e979f,0xff646d76,0xff39424a,0xff737d86}:color==2?new int[]{0xffeceeef,0xffbcbfc2,0xff676c70,0xffc8cbce}:new int[]{0xffffffff,0xfff6fbff,0xff8498ae,0xffdeefff};
      face=new LinearGradient(box.left,box.top,box.right,box.bottom,faceColors,new float[]{0,.27f,.50f,.76f,1},Shader.TileMode.CLAMP);
      gloss=new LinearGradient(box.left,box.top,box.right,box.bottom,glossColors,new float[]{0,.35f,.54f,1},Shader.TileMode.CLAMP);
      rim=new LinearGradient(box.left,box.top,box.right,box.bottom,rimColors,new float[]{0,.32f,.68f,1},Shader.TileMode.CLAMP);
    }
    void draw(Canvas c,Path path,RectF box,float edge,Bitmap refract,RectF target){
      draw(c,path,box,edge,refract,target,255);
    }
    void draw(Canvas c,Path path,RectF box,float edge,Bitmap refract,RectF target,int opacity){
      if(box.isEmpty()||path.isEmpty()||opacity<=0)return;prepare(box);
      p.setShader(null);p.setStyle(Paint.Style.STROKE);p.setStrokeJoin(Paint.Join.ROUND);p.setStrokeWidth(edge*outlineWidth);p.setColor(outlineColor());p.setAlpha((color==1?Math.max(180,outlineOpacity):outlineOpacity)*opacity/255);c.drawPath(path,p);
      p.setStyle(Paint.Style.FILL);p.setColor(Color.WHITE);p.setAlpha(opacity);p.setShader(face);c.drawPath(path,p);p.setShader(null);
      if(refract!=null&&!refract.isRecycled()&&target!=null){c.save();c.clipPath(path);p.setAlpha((color==1?38:color==2?62:82)*opacity/255);c.drawBitmap(refract,null,target,p);c.restore();p.setAlpha(opacity);p.setShader(gloss);c.drawPath(path,p);p.setShader(null);}
      p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(edge);p.setAlpha(opacity);p.setShader(rim);c.drawPath(path,p);p.setShader(null);
    }
  }
  private static final ThreadLocal<GlassBrush> COMPAT_BRUSH=new ThreadLocal<GlassBrush>(){@Override protected GlassBrush initialValue(){return new GlassBrush();}};
  private static final ThreadLocal<Paint> PATH_PAINT=new ThreadLocal<Paint>(){@Override protected Paint initialValue(){Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);p.setTypeface(CLOCK_FONT);return p;}};
  static void drawGlass(Canvas c,Path path,RectF box,float edge,Bitmap refract,RectF target){COMPAT_BRUSH.get().draw(c,path,box,edge,refract,target);}
  static void glyphPath(String text,float size,Path path,RectF bounds){
    Paint p=PATH_PAINT.get();p.setTextSize(size);
    path.reset();p.getTextPath(text,0,text.length(),0,0,path);path.computeBounds(bounds,true);
  }
}
