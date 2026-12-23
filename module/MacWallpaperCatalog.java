package com.ansub.tvhome;
import java.util.ArrayList;
/** Personal-use, on-demand original wallpaper links. Preview source: 512 Pixels. */
final class MacWallpaperCatalog {
  static final String SOURCE="https://512pixels.net/projects/default-mac-wallpapers-in-5k/";
  private static final String[][] ROWS={
    {"Golden Gate Bridge","mac-0","https://media.512pixels.net/downloads/macos-wallpapers-6k/27-Golden-Gate-Bridge.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/27-Golden-Gate-Bridge-thumb.jpg"},
    {"Golden Gate Light","mac-1","https://media.512pixels.net/downloads/macos-wallpapers-6k/27-Golden-Gate.png","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/27-Golden-Gate-thumb.jpg"},
    {"Golden Gate Dark","mac-2","https://media.512pixels.net/downloads/macos-wallpapers-6k/27-Golden-Gate-Dark.png","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/27-Golden-Gate-thumb-dark.png"},
    {"Tahoe Light","mac-3","https://media.512pixels.net/downloads/macos-wallpapers-6k/26-Tahoe-Light-6K.png","https://media.512pixels.net/wp-content/uploads/2025/06/26-Tahoe-Light-6K-thumb.jpeg"},
    {"Tahoe Dark","mac-4","https://media.512pixels.net/downloads/macos-wallpapers-6k/26-Tahoe-Dark-6K.png","https://media.512pixels.net/wp-content/uploads/2025/06/26-Tahoe-Dark-6K-thumb.jpeg"},
    {"Tahoe Beach - Dawn","mac-5","https://media.512pixels.net/downloads/macos-wallpapers-6k/26-Tahoe-Beach-Dawn.png","https://media.512pixels.net/wp-content/uploads/2025/08/26-Tahoe-Beach-Dawn-thumb.jpeg"},
    {"Tahoe Beach - Day","mac-6","https://media.512pixels.net/downloads/macos-wallpapers-6k/26-Tahoe-Beach-Day.png","https://media.512pixels.net/wp-content/uploads/2025/08/26-Tahoe-Beach-Day-thumb.jpeg"},
    {"Tahoe Beach - Dusk","mac-7","https://media.512pixels.net/downloads/macos-wallpapers-6k/26-Tahoe-Beach-Dusk.png","https://media.512pixels.net/wp-content/uploads/2025/08/26-Tahoe-Beach-Dusk-thumb.jpeg"},
    {"Tahoe Beach - Night","mac-8","https://media.512pixels.net/downloads/macos-wallpapers-6k/26-Tahoe-Beach-Night.png","https://media.512pixels.net/wp-content/uploads/2025/08/26-Tahoe-Beach-Night-thumb.jpeg"},
    {"Sequoia Light","mac-9","https://media.512pixels.net/downloads/macos-wallpapers-6k/15-Sequoia-Light-6K.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/15-Sequoia-Light-thumbnail.jpg"},
    {"Sequoia Dark","mac-10","https://media.512pixels.net/downloads/macos-wallpapers-6k/15-Sequoia-Dark-6K.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/15-Sequoia-Dark-thumbnail.jpg"},
    {"Sequoia Sunrise","mac-11","https://media.512pixels.net/downloads/macos-wallpapers-6k/15-Sequoia-Sunrise.png","https://media.512pixels.net/downloads/macos-wallpapers-6k/15-Sequoia-Sunrise.png"},
    {"Sonoma Light","mac-12","https://media.512pixels.net/downloads/macos-wallpapers-6k/14-Sonoma-Light.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/14-Sonoma-Light-thumb.jpg"},
    {"Sonoma Dark","mac-13","https://media.512pixels.net/downloads/macos-wallpapers-6k/14-Sonoma-Dark.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/14-Sonoma-Dark-thumb.jpg"},
    {"Sonoma Horizon","mac-14","https://media.512pixels.net/downloads/macos-wallpapers-6k/14-Sonoma-Horizon.png","https://media.512pixels.net/wp-content/uploads/2025/06/14-Sonoma-Horizon-thumb.jpeg"},
    {"Ventura Light","mac-15","https://media.512pixels.net/downloads/macos-wallpapers-6k/13-Ventura-Light.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/13-Ventura-Light-thumb.jpg"},
    {"Ventura Dark","mac-16","https://media.512pixels.net/downloads/macos-wallpapers-6k/13-Ventura-Dark.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/13-Ventura-Dark-thumb.jpg"},
    {"Monterey Light","mac-17","https://media.512pixels.net/downloads/macos-wallpapers-6k/12-Monterey-Light.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/12-Light-thumbnail.jpg"},
    {"Monterey Dark","mac-18","https://media.512pixels.net/downloads/macos-wallpapers-6k/12-Monterey-Dark.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/12-Dark-thumbnail.jpg"},
    {"Big Sur Colorful Day","mac-19","https://media.512pixels.net/downloads/macos-wallpapers-6k/11-Big-Sur-Color-Day-6k.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/11-0-Color-Day-thumbnails.jpg"},
    {"Big Sur Colorful Night","mac-20","https://media.512pixels.net/downloads/macos-wallpapers-6k/11-Big-Sur-Color-Night-6k.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/11-0-Color-Night-thumbnails.jpg"},
    {"Big Sur Day","mac-21","https://media.512pixels.net/downloads/macos-wallpapers-6k/11-Big-Sur-Day-6k.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/11-0-Day-thumbnail.jpg"},
    {"Big Sur Night","mac-22","https://media.512pixels.net/downloads/macos-wallpapers-6k/11-Big-Sur-Night-6k.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/11-0-Night-thumbnail.jpg"},
    {"Catalina Day","mac-23","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-15-Day-6k.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/10-15-Day-thumb.jpg"},
    {"Catalina Night","mac-24","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-15-Night-6k.jpg","https://media.512pixels.net/wp-content/uploads/2025/06/10-15-Night-thumb.jpg"},
    {"Mojave Day","mac-25","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-14-Day-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-14-Day-Thumb.jpg"},
    {"Mojave Night","mac-26","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-14-Night-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-14-Night-Thumb.jpg"},
    {"High Sierra","mac-27","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-13-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-13--thumb.jpg"},
    {"Sierra","mac-28","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-12-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-12--thumb.jpg"},
    {"El Capitan","mac-29","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-11-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-11--thumb.jpg"},
    {"Yosemite","mac-30","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-10-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-10--thumb.jpg"},
    {"Mavericks","mac-31","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-9-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-9--thumb.jpg"},
    {"Mountain Lion","mac-32","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-8-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-8--thumb.jpg"},
    {"Lion","mac-33","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-7-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-7--thumb.png"},
    {"Snow Leopard","mac-34","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-6-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-6--thumb.png"},
    {"Snow Leopard Server","mac-35","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-6-Server-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-6-Server-thumb.jpg"},
    {"Leopard","mac-36","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-5-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-5--thumb.png"},
    {"Leopard Server","mac-37","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-5-Server-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-5-Server-thumb.jpg"},
    {"Tiger","mac-38","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-4-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-4--thumb.png"},
    {"Panther","mac-39","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-3-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-3--thumb.png"},
    {"Jaguar","mac-40","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-2-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-2--thumb.png"},
    {"Cheetah & Puma","mac-41","https://media.512pixels.net/downloads/macos-wallpapers-6k/10-0_10-1-6k.jpg","https://media.512pixels.net/downloads/macos-wallpapers-thumbs/10-0_10.1--thumb.png"}
  };
  static int size(){return ROWS.length;}
  static ArrayList<OnlineWallpaperGallery.Photo> photos(int start,int count){
    ArrayList<OnlineWallpaperGallery.Photo> result=new ArrayList<>();
    for (int i=start;i<Math.min(ROWS.length,start+count);i++){
      String[] row=ROWS[i];OnlineWallpaperGallery.Photo p=new OnlineWallpaperGallery.Photo();
      p.title=row[0];p.id=row[1];p.full=row[2];p.thumb="asset:mac-wallpapers/"+row[1]+".jpg";p.thumbRemote=row[3];p.credit="Apple / 512 Pixels";p.source=SOURCE;p.licenseUrl="";result.add(p);
    }return result;
  }
}
