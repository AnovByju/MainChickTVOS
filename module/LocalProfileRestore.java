package com.ansub.tvhome;

import android.app.Activity;
import android.content.SharedPreferences;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;

/** Applies a user-authorized, locally bundled profile once; public APKs contain no profile asset. */
final class LocalProfileRestore {
    private static final String ASSET="local-profile-restore.json";
    private static final String DONE="local_profile_restored_v422";
    static boolean apply(Activity host) {
        SharedPreferences config=host.getSharedPreferences("config",0);
        if(config.getBoolean(DONE,false))return false;
        try(InputStream in=host.getAssets().open(ASSET);ByteArrayOutputStream out=new ByteArrayOutputStream()){
            byte[] buf=new byte[1024];int n,total=0;
            while((n=in.read(buf))!=-1){total+=n;if(total>65536)return false;out.write(buf,0,n);}
            JSONObject profile=new JSONObject(out.toString("UTF-8"));
            if(!profile.optBoolean("restore",false))return false;
            SharedPreferences fav=host.getSharedPreferences("family_favorites",0);
            JSONArray old=new JSONArray(fav.getString("videos","[]")),source=profile.optJSONArray("videos"),merged=new JSONArray();
            HashSet<String> ids=new HashSet<>();
            if(source!=null)for(int i=0;i<source.length();i++){JSONObject v=source.optJSONObject(i);if(v!=null&&v.optString("id").matches("[A-Za-z0-9_-]{11}")&&ids.add(v.optString("id")))merged.put(v);}
            for(int i=0;i<old.length();i++){JSONObject v=old.optJSONObject(i);if(v!=null&&ids.add(v.optString("id")))merged.put(v);}
            SharedPreferences.Editor back=host.getSharedPreferences("profile_migration_backup",0).edit();
            back.putString("previous_videos",fav.getString("videos","[]")).putString("previous_name",fav.getString("app_name","Favorites"))
                .putInt("previous_icon",fav.getInt("app_icon",0)).putInt("previous_color",fav.getInt("app_color",0))
                .putInt("previous_glyph",fav.getInt("app_glyph",0)).putInt("previous_text",fav.getInt("app_text",0))
                .putString("previous_wallpaper",config.getString("wallpaper","")).putInt("previous_dynamic_group",config.getInt("macDynamicGroup",-1)).putInt("previous_clock_size",config.getInt("clockHomeSize",100)).commit();
            fav.edit().putString("app_name",profile.optString("app_name","Favorites")).putInt("app_icon",profile.optInt("app_icon",0))
              .putInt("app_color",profile.optInt("app_color",0)).putInt("app_glyph",profile.optInt("app_glyph",0))
              .putInt("app_text",profile.optInt("app_text",0)).putString("videos",merged.toString()).commit();
            config.edit().putString("wallpaper",MacDynamicWallpapers.NAME).putInt("macDynamicGroup",1)
              .putInt("clockHomeSize",Math.max(70,Math.min(150,profile.optInt("clockHomeSize",100)))).putBoolean(DONE,true).commit();
            android.util.Log.i("MainChickProfile","Local profile restored, original app untouched");
            return true;
        }catch(Exception ignored){return false;}
    }
}
