package com.ansub.tvhome;
/** Clock-based wallpaper schedule. Uses local device time, not fixed UTC. */
final class MacWallpaperSchedule {
  static final String[] TITLES={"Tahoe Beach","Big Sur","Catalina","Mojave","Golden Gate","Tahoe","Sequoia","Sonoma","Ventura","Monterey","Big Sur Color"};
  static final int[][] VARIANTS={{5,6,7,8},{21,22},{23,24},{25,26},{1,2},{3,4},{9,10},{12,13},{15,16},{17,18},{19,20}};
  static boolean valid(int group){return group>=0&&group<VARIANTS.length;}
  static int phaseAtHour(int group,int hour){
    if(!valid(group))return -1;
    int[] v=VARIANTS[group];if(v.length==4)return v[hour>=5&&hour<9?0:hour>=9&&hour<17?1:hour>=17&&hour<20?2:3];
    return v[hour>=6&&hour<18?0:1];
  }
}
