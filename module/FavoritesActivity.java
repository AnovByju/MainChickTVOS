package com.ansub.tvhome;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.*;
import android.widget.*;
import org.json.*;
import java.net.*;
import java.io.*;
import java.util.*;
import java.util.concurrent.*;

public final class FavoritesActivity extends Activity {
  static final String KEY="com.ansub.tvhome.favorites";
  static final String PREF="family_favorites"; private static final String[] ICONS={"Favorites","News","Work","Personal","Music","Heart"};private static final String[] COLORS={"Royal","Indigo","Blue","Green","Amber","Pink","Black","Teal","Purple","Red","Orange","Lemon","White"};private static final int[][] PALETTES={{0xff3459e8,0xff233cc3},{0xff6448e8,0xff4530b8},{0xff238bff,0xff065ecf},{0xff15b968,0xff06964e},{0xffffb520,0xffee8b00},{0xfff7439d,0xffcd2177},{0xff222228,0xff141419},{0xff16bfc7,0xff0398a4},{0xffa346f1,0xff8534d1},{0xffff444b,0xffd9202c},{0xffff872b,0xffed6510},{0xffffe54d,0xffffcf12},{Color.WHITE,Color.WHITE}};private static final String[] GLYPHS={"Auto","White","Black","Gold","Blue","Green","Red","Pink","Purple","Cyan","Orange","Lemon"};private static final int[] GLYPH_COLORS={0,0xffffffff,0xff15171c,0xffffca24,0xff2494ff,0xff18cd67,0xffff3c49,0xffff46a7,0xffaa55ff,0xff15dae8,0xffff8823,0xffffe336};private static String appName="Favorites";private static int appIcon=0,appColor=0,appGlyph=0,appText=0;
  private final ExecutorService images=Executors.newFixedThreadPool(2);
  private final List<Video> videos=new ArrayList<>();
  private LinearLayout rows;
  private float scale=1;
  private boolean dead;private Bitmap wallpaperFrost;
  private static final class Video {
    final String id,title;final boolean live;
    Video(String i,String t){this(i,t,false);}Video(String i,String t,boolean l){id=i;title=cleanTitle(i,t);live=l;}
  }
  private static String cleanTitle(String id,String title){if("1wECsnGZcfc".equals(id)&&"24 News Live".equalsIgnoreCase(title))return "24 News";if("QIfh_CPLMyg".equals(id)&&"Asianet News Live".equalsIgnoreCase(title))return "Asianet News";if("0PkesFqaA5g".equals(id)&&"Mathrubhumi News Live".equalsIgnoreCase(title))return "Mathrubhumi News";return title;}
  public static void include(List<String> apps){if(!apps.contains(KEY))apps.add(Math.min(6,apps.size()),KEY);}
  public static Intent intent(String key){return KEY.equals(key)?new Intent().setClassName("com.ansub.tvhome","com.ansub.tvhome.FavoritesActivity"):null;}
  public static String label(String key,String original){return KEY.equals(key)?appName:original;}
  static void appearance(Activity a){android.content.SharedPreferences p=a.getSharedPreferences(PREF,0);appName=p.getString("app_name","Favorites");appIcon=Math.max(0,Math.min(ICONS.length-1,p.getInt("app_icon",0)));appColor=Math.max(0,Math.min(COLORS.length-1,p.getInt("app_color",0)));appGlyph=Math.max(0,Math.min(GLYPHS.length-1,p.getInt("app_glyph",0)));appText=Math.max(0,Math.min(GLYPHS.length-1,p.getInt("app_text",0)));}
  static void refreshTile(Activity home){appearance(home);try{for(Object o:(List<?>)HomeGlass.field(home,"tiles")){if(o instanceof ViewGroup&&KEY.equals(((View)o).getTag())){ViewGroup tile=(ViewGroup)o;tile.setContentDescription(appName);if(tile.getChildCount()>0&&tile.getChildAt(0) instanceof ImageView)((ImageView)tile.getChildAt(0)).setImageDrawable(bannerFor(appName,appIcon,appColor,appGlyph,appText));}}}catch(Exception ignored){}}
  public static Drawable banner(String key,Drawable original){return KEY.equals(key)?bannerFor(appName,appIcon,appColor,appGlyph,appText):original;}
  private static Drawable bannerFor(String name,int icon,int color,int glyph,int textColor){
    Bitmap b=Bitmap.createBitmap(512,288,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(b);Paint p=new Paint(3);
    p.setShader(new LinearGradient(0,0,512,288,PALETTES[color][0],PALETTES[color][1],Shader.TileMode.CLAMP));c.drawRect(0,0,512,288,p);p.setShader(null);p.setColor(glyph!=0?GLYPH_COLORS[glyph]:lightBg(color)?0xff202125:icon==0?0xffffcf37:Color.WHITE);float font=64f;p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));p.setTextSize(font);float textWidth=p.measureText(name);if(textWidth>326f){font*=326f/textWidth;p.setTextSize(font);textWidth=p.measureText(name);}float symbol=116f,gap=24f;float left=(512f-symbol-gap-textWidth)/2f;c.save();c.translate(left+symbol/2f-256f*.82f,144f-104f*.82f);c.scale(.82f,.82f);
    p.setStrokeWidth(8);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);p.setStyle(Paint.Style.STROKE);
    if(icon==0){p.setStyle(Paint.Style.FILL);c.drawPath(star(256,100,59,27),p);}
    else if(icon==1){c.drawRoundRect(187,47,325,155,12,12,p);c.drawLine(205,65,307,65,p);c.drawRect(205,82,245,119,p);for(int i=0;i<3;i++)c.drawLine(261,84+i*14,306,84+i*14,p);c.drawLine(205,137,306,137,p);}
    else if(icon==2){c.drawRoundRect(183,69,329,155,14,14,p);c.drawRoundRect(231,43,281,69,10,10,p);c.drawLine(183,103,329,103,p);c.drawRoundRect(247,99,265,113,3,3,p);}
    else if(icon==3){c.drawCircle(256,68,31,p);c.drawRoundRect(195,111,317,167,29,29,p);}
    else if(icon==4){c.drawLine(238,50,238,142,p);c.drawLine(238,50,306,37,p);c.drawLine(306,37,306,127,p);p.setStyle(Paint.Style.FILL);c.drawOval(195,125,241,158,p);c.drawOval(263,109,309,142,p);}
    else{p.setStyle(Paint.Style.FILL);Path heart=new Path();heart.moveTo(256,157);heart.cubicTo(181,111,178,56,220,51);heart.cubicTo(236,48,250,58,256,72);heart.cubicTo(262,58,277,48,292,51);heart.cubicTo(334,56,331,111,256,157);heart.close();c.drawPath(heart,p);}
    c.restore();p.setStyle(Paint.Style.FILL);p.setTypeface(Typeface.create("sans-serif",Typeface.BOLD));p.setTextSize(font);p.setTextAlign(Paint.Align.LEFT);p.setColor(textColor!=0?GLYPH_COLORS[textColor]:lightBg(color)?0xff202125:Color.WHITE);Paint.FontMetrics fm=p.getFontMetrics();c.drawText(name,left+symbol+gap,144-(fm.ascent+fm.descent)/2f,p);return new BitmapDrawable(null,b);
  }
  private static boolean lightBg(int color){return color==4||color==10||color==11||color==12;}
  static Path star(float x,float y,float r,float inner){Path p=new Path();for(int i=0;i<10;i++){double a=-Math.PI/2+i*Math.PI/5;float v=(i%2==0?r:inner);float px=x+(float)Math.cos(a)*v,py=y+(float)Math.sin(a)*v;if(i==0)p.moveTo(px,py);else p.lineTo(px,py);}p.close();return p;}
  @Override protected void onCreate(Bundle state){
    super.onCreate(state);scale=getResources().getDisplayMetrics().widthPixels/1920f;
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    getWindow().setWindowAnimations(android.R.style.Animation_Activity);
    appearance(this);wallpaperFrost=HomeGlass.favoritesBackdrop();load();render();
  }
  @Override protected void onResume(){super.onResume();FocusBounce.resume(this);}
  @Override protected void onPause(){FocusBounce.pause(this);super.onPause();}
  @Override protected void onDestroy(){FocusBounce.destroy(this);dead=true;images.shutdownNow();super.onDestroy();}
  int px(float v){return Math.max(1,Math.round(v*scale));}
  TextView text(String value,float size,int color,boolean bold){TextView t=new TextView(this);t.setText(value);t.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX,px(size));t.setTextColor(color);t.setTypeface(Typeface.create("sans-serif",bold?Typeface.BOLD:Typeface.NORMAL));return t;}
  GradientDrawable glass(boolean focused,float radius){
    GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{focused?0xef505e72:0xd9333d4c,focused?0xec384454:0xda242b35});d.setCornerRadius(px(radius));if(focused)d.setStroke(px(4),0xfff4faff);return d;
  }
  void styleFocus(View v,float radius){v.setFocusable(true);v.setClickable(true);v.setBackground(glass(false,radius));V4Edge.apply(v,radius);v.setOnFocusChangeListener((view,focused)->{view.setBackground(glass(focused,radius));view.animate().scaleX(focused?1.025f:1f).scaleY(focused?1.025f:1f).setDuration(140).start();view.setElevation(px(focused?14:2));});}
  void render(){
    FocusBounce.destroy(this);java.util.ArrayList<View> bounceCards=new java.util.ArrayList<>();
    LinearLayout shell=new LinearLayout(this);shell.setOrientation(LinearLayout.VERTICAL);shell.setClipChildren(false);shell.setClipToPadding(false);shell.setPadding(px(76),px(46),px(76),px(40));
    GradientDrawable shade=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xba0b131e,0xe20a101a,0xc01d2531});if(wallpaperFrost!=null&&!wallpaperFrost.isRecycled()){BitmapDrawable bg=new BitmapDrawable(getResources(),wallpaperFrost);bg.setGravity(Gravity.FILL);bg.setFilterBitmap(true);shell.setBackground(new LayerDrawable(new Drawable[]{bg,shade}));}else shell.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff162335,0xff0b101b,0xff1f2534}));
    LinearLayout top=new LinearLayout(this);top.setGravity(Gravity.CENTER_VERTICAL);top.setOrientation(LinearLayout.HORIZONTAL);
    TextView back=text("‹  Home",32,Color.WHITE,true);back.setGravity(Gravity.CENTER);styleFocus(back,26);back.setOnClickListener(v->finish());top.addView(back,new LinearLayout.LayoutParams(px(196),px(74)));
    LinearLayout heading=new LinearLayout(this);heading.setOrientation(LinearLayout.VERTICAL);heading.setPadding(px(30),0,px(20),0);heading.addView(text(appName.equals("Favorites")?"Favorite Videos":appName,64,Color.WHITE,true));top.addView(heading,new LinearLayout.LayoutParams(0,-2,1));
    TextView add=text("Edit",31,Color.WHITE,true);add.setGravity(Gravity.CENTER);styleFocus(add,26);add.setOnClickListener(v->showEditor());top.addView(add,new LinearLayout.LayoutParams(px(250),px(74)));
    shell.addView(top,new LinearLayout.LayoutParams(-1,-2));
    ScrollView scroll=new ScrollView(this);scroll.setFillViewport(false);scroll.setVerticalScrollBarEnabled(false);scroll.setClipToPadding(false);scroll.setClipChildren(false);scroll.setPadding(px(6),px(44),px(6),px(35));rows=new LinearLayout(this);rows.setOrientation(LinearLayout.VERTICAL);rows.setClipChildren(false);rows.setClipToPadding(false);scroll.addView(rows,new ScrollView.LayoutParams(-1,-2));shell.addView(scroll,new LinearLayout.LayoutParams(-1,0,1));setContentView(shell);
    if(videos.isEmpty()){
      LinearLayout empty=new LinearLayout(this);empty.setOrientation(LinearLayout.VERTICAL);empty.setGravity(Gravity.CENTER);empty.setPadding(px(36),px(36),px(36),px(36));empty.setBackground(glass(false,40));
      TextView star=text("★",105,0xffffd679,true);star.setGravity(Gravity.CENTER);empty.addView(star);
      TextView headline=text("Your favorite videos go here",48,Color.WHITE,true);headline.setGravity(Gravity.CENTER);empty.addView(headline);
      TextView hint=text("Add a YouTube video once, then simply select it to watch.",32,0xffdbe5f3,false);hint.setGravity(Gravity.CENTER);empty.addView(hint);
      LinearLayout.LayoutParams ep=new LinearLayout.LayoutParams(-1,px(510));ep.topMargin=px(34);rows.addView(empty,ep);add.requestFocus();return;
    }
    View first=null;
    for(int i=0;i<videos.size();i+=3){
      LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);row.setClipChildren(false);row.setClipToPadding(false);LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,-2);rp.bottomMargin=px(25);rows.addView(row,rp);
      for(int j=0;j<3;j++){
        if(i+j>=videos.size()){LinearLayout.LayoutParams blank=new LinearLayout.LayoutParams(0,px(1),1);blank.leftMargin=px(10);blank.rightMargin=px(10);row.addView(new View(this),blank);continue;}
        Video v=videos.get(i+j);View card=card(v);bounceCards.add(card);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(0,-2,1);cp.leftMargin=px(10);cp.rightMargin=px(10);row.addView(card,cp);if(first==null)first=card;
      }
    }
    FocusBounce.install(this,bounceCards);if(first!=null)first.requestFocus();
  }
  View card(Video v){
    LinearLayout card=new LinearLayout(this);card.setOrientation(LinearLayout.VERTICAL);card.setPadding(px(12),px(12),px(12),px(9));card.setClipToOutline(true);styleFocus(card,30);card.setContentDescription(v.title+", play video");card.setOnClickListener(x->play(v));card.setOnLongClickListener(x->{edit(v);return true;});
    FrameLayout photo=new FrameLayout(this);GradientDrawable photoBg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff596579,0xff28303f});photoBg.setCornerRadius(px(19));photo.setBackground(photoBg);photo.setClipToOutline(true);
    ImageView cover=new ImageView(this);cover.setScaleType(ImageView.ScaleType.FIT_CENTER);photo.addView(cover,new FrameLayout.LayoutParams(-1,-1));

    int photoHeight=Math.round((getResources().getDisplayMetrics().widthPixels-px(296))/3f*9f/16f);card.addView(photo,new LinearLayout.LayoutParams(-1,photoHeight));TextView title=text(v.title,37,Color.WHITE,true);title.setMaxLines(2);title.setEllipsize(android.text.TextUtils.TruncateAt.END);title.setPadding(px(9),px(10),px(9),px(3));card.addView(title,new LinearLayout.LayoutParams(-1,-2));if("dQw4w9WgXcQ".equals(v.id)&&("Gift from the Creator".equals(v.title)||"Surprise".equals(v.title)))cover.setImageBitmap(mysteryArt());else thumbnail(cover,v.id);return card;
  }
  private static Bitmap surpriseCover;
  private static Bitmap mysteryArt(){
    if(surpriseCover!=null&&!surpriseCover.isRecycled())return surpriseCover;
    Bitmap b=Bitmap.createBitmap(512,288,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(b);Paint p=new Paint(3);
    p.setShader(new LinearGradient(0,0,512,288,new int[]{0xff425270,0xff26364e,0xff263041},null,Shader.TileMode.CLAMP));c.drawRect(0,0,512,288,p);p.setShader(null);
    p.setColor(0x346f9ecf);c.drawCircle(256,144,90,p);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(2.4f);p.setColor(0x80d5e4ef);c.drawCircle(256,144,89,p);p.setStyle(Paint.Style.FILL);
    p.setColor(0xffe4edf6);p.setStyle(Paint.Style.FILL);c.drawRoundRect(202,137,310,202,9,9,p);c.drawRoundRect(192,112,320,144,8,8,p);
    p.setColor(0xff557fa8);c.drawRect(249,112,263,202,p);
    p.setColor(0xfff6faff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(8);p.setStrokeCap(Paint.Cap.ROUND);p.setStrokeJoin(Paint.Join.ROUND);Path bow=new Path();bow.moveTo(256,112);bow.cubicTo(200,110,209,73,230,83);bow.cubicTo(248,90,251,104,256,112);bow.cubicTo(261,104,264,90,282,83);bow.cubicTo(303,73,312,110,256,112);c.drawPath(bow,p);
    surpriseCover=b;return b;
  }
  void thumbnail(ImageView view,String id){images.execute(()->{Bitmap b=null;try{
      File f=new File(getCacheDir(),"fav-wide-"+id+".jpg");if(f.isFile())b=BitmapFactory.decodeFile(f.getAbsolutePath());
      if(b==null){URLConnection conn=new URL("https://i.ytimg.com/vi/"+id+"/mqdefault.jpg").openConnection();conn.setConnectTimeout(5000);conn.setReadTimeout(5000);try(InputStream in=conn.getInputStream()){b=BitmapFactory.decodeStream(in);}if(b!=null)try(FileOutputStream out=new FileOutputStream(f)){b.compress(Bitmap.CompressFormat.JPEG,86,out);}}
    }catch(Exception ignored){}final Bitmap img=b;if(img!=null&&!dead)runOnUiThread(()->{if(!dead)view.setImageBitmap(img);});});}
  void play(Video v){try{Intent i=new Intent(Intent.ACTION_VIEW,Uri.parse("https://www.youtube.com/watch?v="+v.id)).setPackage("org.smarttube.stable");startActivity(i);}catch(RuntimeException e){Toast.makeText(this,"SmartTube could not open this video",Toast.LENGTH_LONG).show();}}
  static String idOf(String input){try{String val=input.trim();if(val.matches("[A-Za-z0-9_-]{11}"))return val;Uri u=Uri.parse(val);String h=u.getHost();if(h==null)return null;String id=null;if(h.equalsIgnoreCase("youtu.be"))id=u.getLastPathSegment();else if(h.equalsIgnoreCase("youtube.com")||h.toLowerCase(Locale.ROOT).endsWith(".youtube.com")){id=u.getQueryParameter("v");if(id==null&&u.getPathSegments().size()==2&&Arrays.asList("shorts","live","embed").contains(u.getPathSegments().get(0)))id=u.getLastPathSegment();}return id!=null&&id.matches("[A-Za-z0-9_-]{11}")?id:null;}catch(Exception e){return null;}}
  private TextView dialogButton(String label,Runnable click){TextView t=text(label,33,Color.WHITE,true);t.setGravity(Gravity.CENTER);styleFocus(t,25);t.setOnClickListener(v->click.run());return t;}
  /** V4 glass: blur this Activity only, tint softly, thin lit rim and dark side edges. */
  private final class FrostedPane extends Drawable {
    final View view;final Bitmap blur;final Paint p=new Paint(3);final int[] loc=new int[2];final float radius;
    FrostedPane(View v,float r){view=v;radius=px(r);Bitmap b=null;try{View content=getWindow().getDecorView();int w=content.getWidth(),h=content.getHeight();if(w>0&&h>0){b=Bitmap.createBitmap(240,135,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(b);c.scale(240f/w,135f/h);content.draw(c);FastGlassBlur.apply(b,4);}}catch(RuntimeException ignored){}blur=b;}
    @Override public void draw(Canvas c){RectF b=new RectF(getBounds());if(b.isEmpty())return;Path clip=new Path();clip.addRoundRect(b,radius,radius,Path.Direction.CW);int save=c.save();c.clipPath(clip);
      p.setShader(null);p.setStyle(Paint.Style.FILL);p.setColor(0xff18222e);c.drawRect(b,p);
      if(blur!=null){view.getLocationOnScreen(loc);p.setFilterBitmap(true);int w=getResources().getDisplayMetrics().widthPixels,h=getResources().getDisplayMetrics().heightPixels;c.drawBitmap(blur,null,new RectF(-loc[0],-loc[1],w-loc[0],h-loc[1]),p);}
      p.setShader(new LinearGradient(0,b.top,0,b.bottom,new int[]{0xc7333d4c,0xd1232c38,0xc92a3442},null,Shader.TileMode.CLAMP));c.drawRect(b,p);
      p.setShader(new LinearGradient(b.left,0,b.right,0,new int[]{0x3f000000,0x00000000,0x00000000,0x3f000000},new float[]{0,.07f,.93f,1},Shader.TileMode.CLAMP));c.drawRect(b,p);p.setShader(null);c.restoreToCount(save);
      b.inset(px(1),px(1));V4Edge.drawRim(c,b,radius,scale);
    }
    @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}@Override public void setAlpha(int a){}@Override public void setColorFilter(ColorFilter f){}
  }
  private final class GlassPopup extends android.app.Dialog{
    final View body;boolean closing;Runnable next;
    GlassPopup(View v){super(FavoritesActivity.this);body=v;requestWindowFeature(Window.FEATURE_NO_TITLE);}
    @Override public void dismiss(){if(closing)return;closing=true;if(!isShowing()||!body.isAttachedToWindow()){super.dismiss();if(next!=null)next.run();return;}body.animate().cancel();body.animate().alpha(0f).scaleX(.94f).scaleY(.94f).setDuration(165).setInterpolator(new android.view.animation.AccelerateInterpolator(1.2f)).withEndAction(()->{GlassPopup.super.dismiss();if(next!=null)next.run();}).start();}
    void dismissThen(Runnable task){next=task;dismiss();}
  }
  private void transition(android.app.Dialog d,Runnable next){if(d instanceof GlassPopup)((GlassPopup)d).dismissThen(next);else{d.dismiss();next.run();}}
  private android.app.Dialog pane(LinearLayout body,int width){
    GlassPopup d=new GlassPopup(body);body.setBackground(new FrostedPane(body,38));body.setPadding(px(35),px(28),px(35),px(30));body.setClipChildren(false);body.setClipToPadding(false);d.setContentView(body);
    Window w=d.getWindow();if(w!=null){w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));w.setWindowAnimations(0);w.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);w.setDimAmount(.37f);w.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN|WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);}
    body.setAlpha(.15f);body.setScaleX(.92f);body.setScaleY(.92f);d.show();UiSound.attach(d);if(w!=null)w.setLayout(px(width),-2);d.setOnKeyListener((q,k,e)->{if(k==KeyEvent.KEYCODE_BACK){if(e.getAction()==KeyEvent.ACTION_UP)d.dismiss();return true;}return d.closing;});
    body.animate().alpha(1).scaleX(1).scaleY(1).setDuration(250).setInterpolator(new android.view.animation.OvershootInterpolator(.55f)).start();return d;
  }
  private void showEditor(){
    LinearLayout list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);TextView editTitle=text("Edit Favorites",41,Color.WHITE,true);editTitle.setGravity(Gravity.CENTER);LinearLayout.LayoutParams headingParams=new LinearLayout.LayoutParams(-1,px(56));list.addView(editTitle,headingParams);final android.app.Dialog[] d={null};
    for(String label:new String[]{"Add URL","Edit app logo","Edit or remove videos","Cancel"}){
      TextView button=dialogButton(label,()->transition(d[0],()->{if(label.equals("Add URL"))edit(null);else if(label.equals("Edit app logo"))logoEditor();else if(label.equals("Edit or remove videos"))chooseVideo();}));
      LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,px(82));lp.topMargin=px(14);list.addView(button,lp);
    }d[0]=pane(list,640);list.getChildAt(1).requestFocus();
  }
  private void chooseVideo(){
    if(videos.isEmpty()){Toast.makeText(this,"No videos to edit",Toast.LENGTH_SHORT).show();return;}
    LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);TextView header=text("Edit Favorites",42,Color.WHITE,true);header.setGravity(Gravity.CENTER);box.addView(header,new LinearLayout.LayoutParams(-1,px(60)));
    ScrollView scroll=new ScrollView(this);scroll.setVerticalScrollBarEnabled(false);LinearLayout list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);scroll.addView(list);final android.app.Dialog[] d={null};
    for(Video video:videos){TextView button=dialogButton(video.title,()->transition(d[0],()->edit(video)));button.setGravity(Gravity.CENTER_VERTICAL|Gravity.LEFT);button.setPadding(px(22),0,px(22),0);button.setSingleLine(true);button.setEllipsize(android.text.TextUtils.TruncateAt.END);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,px(76));lp.topMargin=px(12);list.addView(button,lp);}
    box.addView(scroll,new LinearLayout.LayoutParams(-1,px(Math.min(5,videos.size())*88+6)));TextView cancel=dialogButton("Cancel",()->d[0].dismiss());LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,px(76));cp.topMargin=px(15);box.addView(cancel,cp);d[0]=pane(box,860);list.getChildAt(0).requestFocus();
  }
  private GradientDrawable optionBg(boolean selected,boolean focused,int group,int i){
    GradientDrawable d=group==1?new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,PALETTES[i]):glass(focused,17);d.setCornerRadius(px(17));d.setStroke(px(focused?4:selected?3:1),focused?Color.WHITE:selected?0xffffd679:0x66bfd0e3);return d;
  }
  private interface EntryDone{void done(String value);}
  private void inputField(String label,String original,boolean url,EntryDone done){
    EditText input=new EditText(this);input.setSingleLine(true);input.setText(original);input.setSelection(original.length());input.setTextSize(23);input.setInputType(InputType.TYPE_CLASS_TEXT|(url?InputType.TYPE_TEXT_VARIATION_URI:0));if(!url)input.setFilters(new android.text.InputFilter[]{new android.text.InputFilter.LengthFilter(label.equals("App name")?22:100)});
    LinearLayout form=new LinearLayout(this);form.setPadding(px(24),0,px(24),0);form.addView(input,new LinearLayout.LayoutParams(-1,px(70)));
    AlertDialog enter=new AlertDialog.Builder(this).setTitle(label).setView(form).setNegativeButton("Cancel",null).setPositiveButton("Done",null).create();
    if(enter.getWindow()!=null)enter.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE|WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
    PopupMotion.show(enter);if(enter.getWindow()!=null)enter.getWindow().setBackgroundDrawable(glass(false,30));enter.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.WHITE);enter.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(0xffdbe5f3);input.requestFocus();enter.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(b->{String value=input.getText().toString().trim();if(value.isEmpty()||(url&&idOf(value)==null)){input.setError(url?"Enter a valid YouTube URL":"Enter a name");return;}done.done(value);enter.dismiss();});
  }
  private void logoEditor(){
    final int[] selected={appIcon,appColor,appGlyph,appText};final String[] title={appName};final android.app.Dialog[] d={null};
    LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setClipChildren(false);box.setClipToPadding(false);
    box.addView(text("Customize app logo",38,Color.WHITE,true));
    ImageView preview=new ImageView(this);preview.setScaleType(ImageView.ScaleType.FIT_CENTER);LinearLayout.LayoutParams iv=new LinearLayout.LayoutParams(-1,px(110));iv.topMargin=px(3);iv.bottomMargin=px(5);box.addView(preview,iv);
    Runnable update=()->preview.setImageDrawable(bannerFor(title[0],selected[0],selected[1],selected[2],selected[3]));
    final TextView name=dialogButton("Name: "+title[0],()->{});name.setOnClickListener(v->inputField("App name",title[0],false,value->{title[0]=value;name.setText("Name: "+value);update.run();name.requestFocus();}));name.setId(View.generateViewId());LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(-1,px(58));np.bottomMargin=px(10);box.addView(name,np);
    String[][] labels={ICONS,COLORS,GLYPHS,GLYPHS};TextView[][] buttons={new TextView[ICONS.length],new TextView[COLORS.length],new TextView[GLYPHS.length],new TextView[GLYPHS.length]};ArrayList<TextView[]> nav=new ArrayList<>();
    Runnable refresh=()->{
      for(int group=0;group<4;group++)for(int i=0;i<buttons[group].length;i++){TextView b=buttons[group][i];if(b==null)continue;boolean chosen=selected[group]==i;b.setBackground(optionBg(chosen,b.isFocused(),group,i));V4Edge.apply(b,17);b.setText((chosen?"✓ ":"")+labels[group][i]);b.setTextColor(group==1&&lightBg(i)?0xff1d1d20:group>=2&&i>1&&i!=2?GLYPH_COLORS[i]:Color.WHITE);b.setContentDescription(labels[group][i]+(chosen?", selected":""));}
      update.run();
    };
    for(int group=0;group<4;group++){
      final int g=group;box.addView(text(group==0?"Icon":group==1?"Background color":group==2?"Logo color":"Text color",25,0xffdbe5f3,true));
      for(int offset=0;offset<labels[g].length;offset+=7){
        LinearLayout row=new LinearLayout(this);row.setOrientation(LinearLayout.HORIZONTAL);TextView[] line=new TextView[Math.min(7,labels[g].length-offset)];nav.add(line);
        for(int j=0;j<line.length;j++){final int pos=offset+j;TextView b=text(labels[g][pos],25,Color.WHITE,true);b.setId(View.generateViewId());b.setFocusable(true);b.setFocusableInTouchMode(true);b.setClickable(true);b.setGravity(Gravity.CENTER);b.setMaxLines(1);b.setOnFocusChangeListener((v,f)->refresh.run());b.setOnClickListener(v->{selected[g]=pos;refresh.run();});buttons[g][pos]=b;line[j]=b;LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(0,px(48),1);lp.leftMargin=px(4);lp.rightMargin=px(4);row.addView(b,lp);}
        LinearLayout.LayoutParams rp=new LinearLayout.LayoutParams(-1,-2);rp.topMargin=px(3);rp.bottomMargin=px(3);box.addView(row,rp);
      }
    }
    LinearLayout actions=new LinearLayout(this);actions.setOrientation(LinearLayout.HORIZONTAL);
    TextView cancel=dialogButton("Cancel",()->d[0].dismiss());cancel.setId(View.generateViewId());
    TextView save=dialogButton("Save",()->{getSharedPreferences(PREF,0).edit().putString("app_name",title[0]).putInt("app_icon",selected[0]).putInt("app_color",selected[1]).putInt("app_glyph",selected[2]).putInt("app_text",selected[3]).apply();appearance(this);d[0].dismiss();render();});save.setId(View.generateViewId());
    LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(0,px(63),1);cp.rightMargin=px(16);actions.addView(cancel,cp);actions.addView(save,new LinearLayout.LayoutParams(0,px(63),1));LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(-1,-2);ap.topMargin=px(8);box.addView(actions,ap);
    for(int row=0;row<nav.size();row++){TextView[] line=nav.get(row);for(int i=0;i<line.length;i++){TextView b=line[i];b.setNextFocusLeftId(line[Math.max(0,i-1)].getId());b.setNextFocusRightId(line[Math.min(line.length-1,i+1)].getId());b.setNextFocusUpId(row==0?name.getId():nav.get(row-1)[Math.min(i,nav.get(row-1).length-1)].getId());b.setNextFocusDownId(row==nav.size()-1?(i<3?cancel:save).getId():nav.get(row+1)[Math.min(i,nav.get(row+1).length-1)].getId());}}
    name.setNextFocusDownId(buttons[0][selected[0]].getId());cancel.setNextFocusUpId(nav.get(nav.size()-1)[1].getId());save.setNextFocusUpId(nav.get(nav.size()-1)[4].getId());cancel.setNextFocusRightId(save.getId());save.setNextFocusLeftId(cancel.getId());
    refresh.run();d[0]=pane(box,1360);if(d[0].getWindow()!=null)d[0].getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);buttons[0][selected[0]].requestFocus();
  }
  void edit(Video existing){
    final String[] value={existing==null?"":existing.title,existing==null?"":"https://www.youtube.com/watch?v="+existing.id};final boolean[] live={existing!=null&&existing.live};final android.app.Dialog[] d={null};
    LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.addView(text(existing==null?"Add a favorite":"Edit favorite",42,Color.WHITE,true));
    TextView title=dialogButton(value[0].isEmpty()?"Set video title":"Title: "+value[0],()->{});title.setSingleLine(true);title.setEllipsize(android.text.TextUtils.TruncateAt.END);title.setOnClickListener(v->inputField("Video title",value[0],false,x->{value[0]=x;title.setText("Title: "+x);title.requestFocus();}));
    TextView url=dialogButton(value[1].isEmpty()?"Enter YouTube URL":"URL: "+value[1],()->{});url.setSingleLine(true);url.setEllipsize(android.text.TextUtils.TruncateAt.END);url.setOnClickListener(v->inputField("YouTube URL",value[1],true,x->{value[1]=x;url.setText("URL: "+x);url.requestFocus();}));
    TextView liveBtn=dialogButton(live[0]?"Live stream: On":"Live stream: Off",()->{});liveBtn.setOnClickListener(v->{live[0]=!live[0];liveBtn.setText(live[0]?"Live stream: On":"Live stream: Off");});
    for(View v:new View[]{title,url}){LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,px(76));lp.topMargin=px(13);box.addView(v,lp);}
    LinearLayout buttons=new LinearLayout(this);buttons.setOrientation(LinearLayout.HORIZONTAL);TextView cancel=dialogButton("Cancel",()->d[0].dismiss());buttons.addView(cancel,new LinearLayout.LayoutParams(0,px(76),1));
    if(existing!=null){TextView remove=dialogButton("Remove",()->{d[0].dismiss();videos.remove(existing);save();render();});LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(0,px(76),1);mp.leftMargin=px(14);buttons.addView(remove,mp);}
    TextView save=dialogButton("Save",()->{String id=idOf(value[1]);if(id==null||value[0].trim().isEmpty()){Toast.makeText(this,id==null?"Enter a YouTube URL":"Enter a video title",Toast.LENGTH_LONG).show();return;}for(Video old:videos)if(old!=existing&&old.id.equals(id)){Toast.makeText(this,"Already in favorites",Toast.LENGTH_SHORT).show();return;}Video v=new Video(id,value[0].trim(),live[0]);if(existing==null)videos.add(v);else videos.set(videos.indexOf(existing),v);save();d[0].dismiss();render();});LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(0,px(76),1);sp.leftMargin=px(14);buttons.addView(save,sp);LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,-2);bp.topMargin=px(16);box.addView(buttons,bp);
    d[0]=pane(box,1050);title.requestFocus();
  }
  void load(){try{
    android.content.SharedPreferences prefs=getSharedPreferences(PREF,0);
    String stored=prefs.getString("videos",null);if(stored!=null)read(new JSONArray(stored));
    Set<String> seeded=new HashSet<>(prefs.getStringSet("seeded_ids",Collections.emptySet()));
    // Starter channels are for fresh profiles only; never inject new defaults into saved personal lists.
    if(stored!=null||!seeded.isEmpty())return;
    JSONArray arr;
    try(InputStream in=getAssets().open("favorites.json");ByteArrayOutputStream out=new ByteArrayOutputStream()){
      byte[] buf=new byte[2048];int n;while((n=in.read(buf))!=-1)out.write(buf,0,n);arr=new JSONArray(out.toString("UTF-8"));
    }catch(Exception unavailable){arr=new JSONArray();String[][] defaults={{"zY-ep8L9KGQ","NASA Space Station","true"},{"m1XcdxjVGos","Jellyfish Cam","true"},{"PsJplltf9n8","African Wildlife","true"},{"ccTVAhJU5lg","Northern Lights","true"},{"dQw4w9WgXcQ","Gift from the Creator","false"}};for(String[] entry:defaults)arr.put(new JSONObject().put("id",entry[0]).put("title",entry[1]).put("live",Boolean.parseBoolean(entry[2])));}
    {
      boolean changed=false;
      for(int i=0;i<arr.length();i++){JSONObject o=arr.optJSONObject(i);if(o==null)continue;String id=idOf(o.optString("id")),title=o.optString("title");if(id==null||title.trim().isEmpty()||seeded.contains(id))continue;boolean exists=false;for(Video v:videos)if(v.id.equals(id)){exists=true;break;}if(!exists){videos.add(new Video(id,title,o.optBoolean("live")));changed=true;}seeded.add(id);}
      if(changed||stored==null){JSONArray a=new JSONArray();for(Video v:videos)a.put(new JSONObject().put("id",v.id).put("title",v.title).put("live",v.live));prefs.edit().putString("videos",a.toString()).putStringSet("seeded_ids",seeded).apply();}else prefs.edit().putStringSet("seeded_ids",seeded).apply();
    }
  }catch(Exception ignored){}}
  void read(JSONArray a){for(int i=0;i<a.length();i++){JSONObject o=a.optJSONObject(i);if(o==null)continue;String id=idOf(o.optString("id")),title=o.optString("title");if(id!=null&&!title.trim().isEmpty())videos.add(new Video(id,title,o.optBoolean("live")));}}
  void save(){JSONArray a=new JSONArray();for(Video v:videos){try{JSONObject o=new JSONObject();o.put("id",v.id);o.put("title",v.title);o.put("live",v.live);a.put(o);}catch(Exception ignored){}}getSharedPreferences(PREF,0).edit().putString("videos",a.toString()).apply();}
}
