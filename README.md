# muhahahOS

A lightweight Android TV launcher with a tvOS-inspired glass interface, designed and tested on a Hisense Android 11 TV. This is the V4 snapshot of the user's original Ansub TVHome project.

## Features

- Bottom-aligned application dock and matching app artwork
- Reflective glass clock, Control Center, quick controls, and a full-screen ambient clock/screensaver
- 26 selectable wallpapers across seven categories, including rotating aerial stills, time-of-day photos, and procedural gradients
- Instant wallpaper selection and cached, small thumbnail files
- Fast popup transitions, lightweight photo buffers, and efficient sliding-window glass blur
- Wi-Fi default focus, direct speaker/audio settings, and memory cleaning that excludes AdGuard

## Install the verified APK

The current signed build is at [release/muhahahOS-V4.apk](release/muhahahOS-V4.apk).

On an Android TV with developer options and ADB enabled, connect to the TV and run:

```
adb install -r release/muhahahOS-V4.apk
adb shell am start -n com.ansub.tvtest/.MainActivity
```

The package name remains com.ansub.tvtest for compatibility with existing installs and preferences. If Android does not honor a selected Home app, the existing Home Button accessibility service can be enabled manually after reviewing its permission. The Ambient Clock is available as a system screensaver on compatible Android TV devices.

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

The repo contains the original APK needed for resource reconstruction, smali-original/, module/*.java, patch.py, dream_manifest.py and DexPatch.java. Generated smali, class files, intermediate APKs, SDKs, screen captures and local backups are excluded.

## Photo credits

See [wallpaper-assets/CREDITS.txt](wallpaper-assets/CREDITS.txt) for credit, source and license of each photograph. The derived thumbnails retain the corresponding image license. These photo licenses are separate from the launcher source.

## Latest verified performance

- On the test TV, wallpaper picker first-draw times of 32–53 ms with 8 cached thumbnails.
- Repeated popup open/close checks returned to one active window; no persistent dialog retention detected in that short test.
- Native 1080p photo decoding uses compact RGB565 buffers; 4K-capable devices can retain full ARGB buffers when memory permits.

