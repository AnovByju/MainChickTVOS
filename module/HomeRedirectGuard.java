package com.ansub.tvhome;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;

/**
 * Protects explicit native input/cast handoffs without broadening the existing
 * accessibility package filter, reading windows, or capturing any keys.
 */
public final class HomeRedirectGuard {
    private HomeRedirectGuard() {}
    private static final long HANDOFF_QUIET_MS=1500L;
    private static final long EVENT_DEBOUNCE_MS=300L;
    // Only known explicit handoffs. Cleared the moment our Home resumes; never persisted.
    private static final long STANDBY_MAX_MS=4L*60*60*1000;
    private static long handoff=-1,lastAccepted=-1;
    private static boolean awaitingHome;

    /** Called only after a native handoff Activity has been successfully dispatched. */
    public static synchronized void noteExternalHandoff(){
        handoff=SystemClock.elapsedRealtime();awaitingHome=true;lastAccepted=-1;
    }

    private static boolean nativePackage(String name){
        return "com.vt.tv.input".equals(name)||"com.hisense.tv.hitvinput".equals(name)
          ||"com.google.android.tv.inputplayer".equals(name)||"com.mediatek.AirplayAPK".equals(name)
          ||"com.mediatek.partner.airplay".equals(name)||"com.vt.miracast".equals(name)
          ||"com.hisense.tv.dlna".equals(name);
    }

    /** Restrict to package/intent explicitly launched by our own Home; never inspect other foreground apps. */
    public static void noteLaunch(Intent intent){
        if(intent==null)return;
        ComponentName component=intent.getComponent();
        String name=component==null?intent.getPackage():component.getPackageName();
        if(nativePackage(name)){noteExternalHandoff();return;}
        Uri data=intent.getData();
        if(data!=null&&"android.media.tv".equals(data.getAuthority())&&
           data.getPath()!=null&&data.getPath().startsWith("/passthrough/"))noteExternalHandoff();
    }

    /** Deliberate/default Home remains normal outside the very short handoff quiet interval. */
    public static synchronized boolean shouldRedirect(){
        long now=SystemClock.elapsedRealtime();
        if(awaitingHome&&handoff>=0&&now-handoff<HANDOFF_QUIET_MS)return false;
        if(lastAccepted>=0&&now-lastAccepted<EVENT_DEBOUNCE_MS)return false;
        lastAccepted=now;return true;
    }

    public static synchronized void homeResumed(){
        awaitingHome=false;handoff=-1;lastAccepted=-1;
    }

    /** Fail closed only for our own screensaver during a bounded known native handoff. */
    public static synchronized boolean blockStandby(){
        long now=SystemClock.elapsedRealtime();
        if(awaitingHome&&handoff>=0&&now-handoff<STANDBY_MAX_MS)return true;
        awaitingHome=false;handoff=-1;return false;
    }
}
