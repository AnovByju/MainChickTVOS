# muhahahOS

A lightweight Android TV launcher with a tvOS-inspired glass interface, designed and tested on a Hisense Android 11 TV. This is the V4 snapshot of the user's original Ansub TVHome project.

## Features

- Bottom-aligned dock, V4 glass controls, long-press app menu, and date above the reflective clock.
- Nine shared clock fonts, 12/24-hour format and independent Home-clock size; fixed digit slots and changed-digit-only fades.
- Standby follows the current wallpaper, uses a rotating glass album cover, reveals playback controls on selection, auto-hides them after five seconds, and supports dismissing media until the next Standby. The intended idle stages are 6 minutes to Standby, 12 minutes to a black background with widgets, and 15 minutes to sleep, subject to Android power policy.
- Media popover with live album art, previous/play/pause/next, and Open App; rotating Home media icon.
- Favorites / News app with big remote-friendly 16:9 thumbnails, editable names and YouTube links, SmartTube deep linking, and customizable horizontal app icon, wordmark and color scheme. The curated sample links are in favorites.json.
- Native AirPlay integration on the tested Hisense: a strictly scoped TV-channel intent handler hosts the vendor AirPlay TV-input session in Android TvView. Native AirPlay settings and session creation were verified; full sender-to-TV playback requires a local casting test.
- Consistent V4 directional glass rims and low-sheen frosted Favorites popups, clock settings, and wallpaper galleries.
- Offline gallery plus a continuously scrolling Wikimedia Commons photo gallery and 42 Mac wallpapers, with low-resolution previews and a separate high-quality download.
- 11 dynamic Mac wallpaper sets driven by local time; keeps current phases and cleans unused app-managed wallpaper downloads after three minutes.
- Lightweight selection, click and volume-step sounds; no audio-focus requests or automatic volume changes.
- Calibrated Hisense-only glass volume HUD overlays the existing bar visually, retaining native remote/HDMI-CEC handling. Other display configurations use the native HUD.
- Cached glass textures, bounded bitmap decoding, no repeated GPU readback for Control Center, and lightweight artwork rotation.

## Install the verified APK

The current signed build is at [release/muhahahOS-V4.apk](release/muhahahOS-V4.apk).

On an Android TV with developer options and ADB enabled, connect to the TV and run:

```
adb install -r release/muhahahOS-V4.apk
adb shell am start -n com.ansub.tvtest/.MainActivity
```

The package name remains com.ansub.tvtest for compatibility with existing installs and preferences. If Android does not honor a selected Home app, the existing Home Button accessibility service can be enabled manually after reviewing its permission. On the tested device, the existing Google Home package had higher HOME priority; temporarily disabling the stock launcher (without uninstalling it) and choosing muhahahOS solved that device-specific issue. This is a reversible device setting, not part of APK installation. Do not disable a stock launcher without a working alternative and a recovery path. The Ambient Clock is available as a system screensaver on compatible Android TV devices.

**AdGuard** is separately installed; it is not bundled or built into muhahahOS. Its Always-on VPN and boot behavior depend on device and AdGuard settings. Android TV cannot guarantee blocking all in-stream YouTube or Prime Video ads.

## Build from source

This is an APK reconstruction project: original smali and resource APK plus Java extensions, assembled into the existing compatible package. It does not require Gradle. Use Windows PowerShell, Java/JDK 17+, Python 3, Android SDK API 34 and build tools 34, and JADX headless MCP 0.8.0's all-in-one JAR containing D8 and smali/baksmali.

Set these local environment variables or pass equivalent parameters:

```powershell
$env:MUHAHAHOS_TOOLS_JAR = 'C:\path\to\jadx-headless-mcp-0.8.0-all.jar'
$env:MUHAHAHOS_ANDROID_JAR = 'C:\path\to\android-34\android.jar'
$env:MUHAHAHOS_BUILD_TOOLS = 'C:\path\to\build-tools\34.0.0'
.\build.ps1 -SkipSign
```

The build writes v4-aligned.apk. To sign for an existing install, use the same local signing key as that install (a different key will be rejected by Android); supply the signing key path and password environment variables locally. The signing key, passwords and device-specific data are deliberately excluded.

The repo contains the original APK needed for resource reconstruction, smali-original/, module/*.java, patch.py, its helper patches, dream_manifest.py, favorites.json and DexPatch.java. Generated smali, class files, intermediate APKs, SDKs, screen captures and local backups are excluded.

## Photo credits

See [wallpaper-assets/CREDITS.txt](wallpaper-assets/CREDITS.txt) for credit, source and license of each photograph. The derived thumbnails retain the corresponding image license. Mac wallpaper previews and links are from [512 Pixels](https://512pixels.net/projects/default-mac-wallpapers-in-5k/); original image rights remain with Apple and respective owners. The private personal-use build includes only tiny previews, not the full original Mac wallpaper files. Full versions download only on selection. These photo licenses are separate from the launcher source.

## Latest verified performance

Six identical Control Center open/close cycles on the Hisense test TV (Android 11, 1080p UI):

| Measure | Before | Optimized |
| --- | ---: | ---: |
| Janky frames | 92.14% | 25.58% |
| Median frame | 42 ms | 8 ms |
| 90th percentile | 77 ms | 40 ms |

A separate five-second idle rotation sample showed 1 of 62 frames janky (1.61%) and a 7 ms median. These are local device samples, not a universal performance guarantee. 264 hourly schedule cases passed; the Big Sur dynamic day/night pair and three-minute unused-download cleanup were also verified on the TV.

Now Playing reads only active media-session metadata through the explicitly enabled notification-listener service; notification contents are not read. Internet access is used by the wallpaper catalog, on-demand downloads, and public YouTube thumbnail fetches for selected favorites. No signing passwords, keys, screenshots, device IPs or personal media data are committed.
