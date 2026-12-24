# MainChickTVOS

A lightweight Android TV launcher with a tvOS-inspired glass interface, designed and tested on a Hisense Android 11 TV. This is the MainChickTVOS V4.2.3 preview release.

## Features

- Bottom-aligned dock, V4 glass controls, long-press app menu, and date above the reflective clock.
- Gentle repeated bounce only on the focused Home/Favorites tile, with no extra appearance toggle. All Control Center widgets gently bounce only while editing.
- Nine shared clock fonts, 12/24-hour format without AM/PM, fixed date-to-clock spacing, a Home-only size slider and white/black/gray Home clock colors, and changed-digit-only fades. Changes save immediately.
- Standby follows the current wallpaper, uses a rotating glass album cover, reveals playback controls on selection, auto-hides them after five seconds, and uses four playback/open-app controls without a dismiss button. Opening and closing the manual Standby preview uses a layered 600 ms fade: Home foreground controls first, then Standby wallpaper/scene; reverse on close. Android-managed automatic screensaver transitions remain OS-controlled. The intended idle stages are 6 minutes to Standby, 12 minutes to a black background with widgets, and 15 minutes to sleep, subject to Android power policy.
- Media popover with live album art, previous/play/pause/next, and Open App; rotating Home media icon appears when active or paused media is available and hides when there is no media session. Artwork changes crossfade over one second on Home, Now Playing and Standby.
- Favorites / News app with big remote-friendly 16:9 thumbnails, editable names and YouTube links in one direct edit list (Add URL embedded), SmartTube deep linking, and customizable horizontal icon, wordmark and colors from holding the Favorites Home tile. Fresh installs start with five sample Favorites: NASA Space Station, Monterey Bay Aquarium Jellyfish Cam, African Wildlife, Northern Lights and Gift from the Creator. Existing saved lists are preserved. Stream URLs can change; edit any expired stream in Favorites. The sample links are in favorites.json.
- Native AirPlay integration on the tested Hisense: a strictly scoped TV-channel intent handler hosts the vendor AirPlay TV-input session in Android TvView. Native AirPlay settings and session creation were verified; full sender-to-TV playback requires a local casting test.
- Consistent V4 directional glass rims and low-sheen frosted Favorites popups, clock settings, and wallpaper galleries.
- Offline gallery plus a continuously scrolling Wikimedia Commons photo gallery and 42 Mac wallpapers, with inexpensive on-demand previews in the public build, bounded persistent gallery caching, bounded/cancellable thumbnail workers, prioritized selected high-quality downloads and a fast preview-to-full-resolution wallpaper path.
- 11 dynamic Mac wallpaper sets driven by local time; Big Sur Dynamic (photographic light/dark) is the default for fresh profiles, while existing selected wallpapers are retained; keeps current phases and cleans unused app-managed wallpaper downloads after three minutes.
- Lightweight selection, click and volume-step sounds; no audio-focus requests or automatic volume changes.
- Calibrated Hisense-only glass volume HUD overlays the existing bar visually, retaining native remote/HDMI-CEC handling. Other display configurations use the native HUD.
- Cached glass textures, bounded bitmap decoding, no repeated GPU readback for Control Center, and lightweight artwork rotation.

## Screenshots

Captured directly from the Hisense Android TV (1920 x 1080), not mockups. Some captures predate V4.2, so their labels and controls may differ.

### Home screen

![Home with glass clock](screenshots/home.png)

Date and adjustable glass clock, a bottom-aligned dock with large app tiles, a rotating Now Playing shortcut and a compact Control Center. The focused app can gently bounce for clearer remote navigation.

### Control Center

![Control Center](screenshots/control-center.png)

Quick access to Wi-Fi, Bluetooth, Picture Mode, Standby, sleep timer, memory cleaning, audio, TV inputs, wallpapers, brightness, apps and settings. Hold OK on the Control Center logo to edit. Select controls to add/remove them; changes save immediately, and Back closes the editor. Hold OK on the large widget to replace it with a compatible control not currently shown, including Now Playing or Screen Mirroring. Reset restores the default arrangement. All widgets gently bounce while editing. Wi-Fi works with Location off: the compact popup shows connection status and opens the native network chooser; Android permits cached nearby-network names only when Location is already enabled and granted. Bluetooth opens its compact selection panel. Hold OK for native settings. Picture Mode opens the TV's native preset selector; hold OK for full picture settings. Hisense's current picture-mode name is not available via ordinary Android APIs, so the button does not display a guessed value. Hold OK on Standby for launcher appearance settings. Brightness uses the Android system slider on supported hardware with optional Modify system settings access; tested Hisense opens its native backlight settings instead.

### Wallpaper gallery

![Wallpaper gallery](screenshots/wallpaper-gallery.png)

Browse categories, scroll through online photographs, choose built-in stills or Mac time-of-day collections. Small previews load independently; obsolete requests are canceled, selected full-resolution downloads are prioritized, and source credits remain available in the gallery rather than appearing on Home or Standby.

### Standby

![Standby with live media](screenshots/standby.png)

Full-screen wallpaper with a centered glass clock and date. When a supported app is playing media, its album cover rotates beside track information. Select the media widget to reveal playback controls; they automatically hide after five seconds.

### Now Playing

![Now Playing popup with album artwork](screenshots/now-playing.png)

Select the media shortcut next to Control Center to open a glass popover displaying album artwork, the current song, artist, playback progress, previous/play/pause/next, and Open App. The cover crossfades over one second when artwork changes, including artwork that becomes available after the initial track update. The shortcut remains visible while media is paused and is hidden when no media session is available.

### Launcher appearance settings

![Standby and Home appearance editor](screenshots/standby-edit.png)

Hold OK on Standby to select one of nine clock styles, change Home clock size using Left/Right on the slider, select white/black/gray Home clock color, or switch 12/24-hour time. Selections save instantly; Back closes the panel. Font style and time format are shared; color only changes Home, so Standby keeps its white glass clock.

### Favorites

![Customized Favorites on TV](screenshots/favorites-custom.png)

Large thumbnail cards make it easy to jump directly to saved YouTube videos or livestreams through SmartTube. Select Edit to add a URL or edit/remove saved videos; hold OK on the Favorites Home icon to edit its logo and colors. This screenshot shows a customized existing News list, not the five sample Favorites included on fresh installations.

## Install MainChickTVOS on your TV

**No root, factory reset, Android Studio or source build needed.** The signed [MainChickTVOS-V4.2.3.apk](release/MainChickTVOS-V4.2.3.apk) is ready to sideload if your Android TV permits ADB installs. Download the public signed APK from [GitHub Releases](https://github.com/AnovByju/MainChickTVOS/releases/tag/v4.2.3).

**Upgrade note:** V4.2.3 uses the V4.2 Preview Android package (`com.ansub.tvnext`) and signing identity. It updates V4.2, V4.2.1 and V4.2.2 in place; the original V4.1 release uses a different identity. It installs alongside V4.1 (`com.ansub.tvtest`) and does not automatically import its local settings or favorites. Keep your working launcher installed, test the preview, and choose it as Home only if you wish. [V4.1 remains available](https://github.com/AnovByju/MainChickTVOS/releases/tag/v4.1). Future updates to this package use the same signing identity.

Tested on a Hisense Android 11 TV at 1080p. Other Android TV / Google TV models may work, but are not yet verified. This is an Android launcher, not replacement firmware; Samsung Tizen, LG webOS and Apple TV are not supported. Manufacturer-specific features (especially native AirPlay and volume HUD) may not work on another model.

### Option A: Let an AI assistant install it

Open an AI coding assistant with access to your own computer's terminal (such as Codex), download the signed APK from this repository, and copy the whole prompt below. A normal chat-only assistant can guide you through the same steps but cannot run commands on your computer. The prompt also sets up SmartTube Stable for Favorites playback and official AdGuard for Android TV, unless you choose to skip either companion app.

```text
Help me safely install MainChickTVOS V4.2.3, SmartTube Stable, and official
AdGuard for Android TV on my own Android TV using ADB.
Repository: https://github.com/AnovByju/MainChickTVOS
Signed APK: https://github.com/AnovByju/MainChickTVOS/releases/download/v4.2.3/MainChickTVOS-V4.2.3.apk
Package: com.ansub.tvnext
Activity: com.ansub.tvnext/.MainActivity

1. Ask for my TV make/model, Android version, and TV IP address or
   wireless-debugging pairing/connection ports only if needed. Confirm
   that this is my own TV and both devices are on my local network.
2. Find ADB or help me download official Android SDK Platform-Tools from
   https://developer.android.com/tools/releases/platform-tools. Find the
   APK I downloaded; if the download is inaccessible, ask me
   for the APK rather than attempting to bypass access controls.
3. Show me how to enable Developer options and ADB/network debugging on
   my TV. For wireless pairing, let me enter the pairing code locally.
   Connect only to the TV I identify, verify adb devices -l and the
   device model/version, and use adb -s with that device's serial for
   EVERY subsequent device command. Stop if unauthorized or unclear.
4. Before changing Home, record the existing HOME component and confirm
   how to restore it. Install the signed APK using adb install -r (with
   the selected device), launch com.ansub.tvnext/.MainActivity, and let
   me test the remote, apps, Home, Settings and input/casting. Check that
   Hold OK on Standby opens launcher appearance settings; hold OK on
   the Control Center logo to customize its controls; changes save
   immediately. Hold OK on the large widget to choose a compatible
   control not currently shown; Back closes the editor. Short OK on
   Wi-Fi opens its status/chooser panel, usable with Location off;
   Bluetooth opens its quick panel. Picture Mode opens native presets.
   Holding Wi-Fi, Bluetooth or Picture Mode opens native settings.
   V4.2.3 upgrades V4.2, V4.2.1 or V4.2.2 and installs alongside V4.1. Never
   uninstall either to force an update. Keep the former Home app enabled.
   Android settings handles actual network connections and pairing.
5. If I have not opted out, automatically download and install both
   companion apps from their official publishers using the same ADB
   connection (skip any that are already installed and working):
   - SmartTube Stable: https://github.com/yuliskov/SmartTube/releases
     Follow the official stable download instructions at
     https://github.com/yuliskov/SmartTube#installation.
     Verify package org.smarttube.stable so Favorites can open videos.
   - AdGuard for Android TV: https://adguard.com/en/adguard-android-tv/overview.html
     Use the official TV APK from https://agrd.io/tvapk (the link is
     supplied by AdGuard). Open the installed app and guide me through
     its onboarding. Let me approve the VPN consent and choose whether
     to enable protection / automatic startup. Do not buy or activate
     a paid license without my explicit permission.
   Use only official downloads, verify their origin and compatible APK
   architecture, install with adb -s TV_SERIAL install -r APK_PATH,
   then confirm each app appears in the TV's app list. Never delete
   app data to work around a signature mismatch.
6. Only after I approve making it the default Home launcher, use
   Android's Home-app picker or cmd package set-home-activity on a
   supported device. Verify the HOME resolver and that the Home button
   opens MainChickTVOS. Keep the stock launcher installed and enabled.
7. Explain how to choose the old Home app again, safely uninstall
   MainChickTVOS if I wish, and turn off debugging when finished. Ask before
   enabling optional sensitive permissions (accessibility, notification
   access or Nearby devices). Wi-Fi remains usable with Location off
   through the native chooser; do not request Location or enable it.
   Nearby devices is needed on Android 12+ for Bluetooth details.
   Do not automatically grant it, change networks, or pair devices. If I want the
   brightness slider, explain Android's Modify system settings access
   and let me grant it myself only where supported; otherwise use native
   TV Picture/Backlight settings. On the tested Hisense Android 11
   model, use native settings directly because the generic Android
   brightness value does not control the actual panel.
   Do not change automatic brightness or grant settings access by ADB. Never root, factory-reset, uninstall or disable system apps,
   change VPN settings without my explicit consent, change input services,
   or erase any app data.
   If the stock launcher overrides the new one, stop and show me safer
   device-specific options instead of forcing it.

Work through the steps one at a time, verify each result, and tell me
what still needs my confirmation. Do not claim success until the TV
actually opens the app. Preserve all existing apps and settings. Big Sur Dynamic is the fresh-install wallpaper; never reset an existing user's chosen wallpaper on update.
```

### Option B: Manual installation (about 5–10 minutes)

#### 1. Get the two downloads

- [Android SDK Platform-Tools](https://developer.android.com/tools/releases/platform-tools): download for your computer (Windows, macOS or Linux) and extract the ZIP.
- [MainChickTVOS-V4.2.3.apk](release/MainChickTVOS-V4.2.3.apk): download it from [GitHub Releases](https://github.com/AnovByju/MainChickTVOS/releases/tag/v4.2.3), then copy it into the extracted platform-tools folder.

Open a terminal (PowerShell on Windows) **inside** that folder. Commands below use a local adb executable: on Windows replace every `adb` with `.\adb.exe`, on macOS/Linux use `./adb`. If adb is already on your PATH, the commands work as shown.

#### 2. Enable TV debugging

1. On the TV, open **Settings → Device Preferences / System → About**.
2. Press the Build or Android TV OS build entry seven times to unlock Developer options. Menu names vary by manufacturer.
3. In **Developer options**, enable USB/ADB debugging and, if present, Network debugging or Wireless debugging. Connect the computer and TV to the same trusted local network.
4. Find the TV's IP under Network settings. If your TV has no supported debugging option or is managed/restricted, stop; do not try to bypass its protections.

#### 3. Connect ADB

For a TV exposing legacy network debugging on TCP port 5555, replace the example IP with your TV's actual address:

```sh
adb connect 192.168.1.100:5555
adb devices -l
```

If instead your TV has **Wireless debugging → Pair device with pairing code**, use the address and pairing port displayed by the TV; then use its separately displayed connection port:

```sh
adb pair TV_IP:PAIRING_PORT
adb connect TV_IP:CONNECTION_PORT
adb devices -l
```

Enter the pairing code when prompted. Accept the authorization prompt on the TV only if you recognize your computer. Consult [Android's official ADB guide](https://developer.android.com/tools/adb) if needed. A USB data connection is another option where supported by the TV.

The device must appear with status **device**, not unauthorized or offline. In every command below, replace TV_SERIAL with the exact first-column serial from adb devices -l (for a network connection, usually IP:port). Do not type the placeholder literally.

```sh
adb -s TV_SERIAL shell getprop ro.product.model
adb -s TV_SERIAL shell getprop ro.build.version.release
adb -s TV_SERIAL shell cmd package resolve-activity --brief --user 0 -a android.intent.action.MAIN -c android.intent.category.HOME
```

Save the last command's original HOME component somewhere safe (for example, its package/activity line). You can use it to switch back later.

#### 4. Install and test the launcher

```sh
adb -s TV_SERIAL install -r MainChickTVOS-V4.2.3.apk
adb -s TV_SERIAL shell am start -n com.ansub.tvnext/.MainActivity
```

The install should report Success. V4.2.3 uses package com.ansub.tvnext and the same signing identity as V4.2 Preview, so it upgrades V4.2 in place. It installs alongside V4.1 rather than upgrading it; saved V4.1 preferences remain with the original app. For future preview updates, use the same signed package. Never uninstall an existing version just to bypass a signature error.

Test the remote's arrow/OK/Back buttons, open an app and return, open Control Center, and check that Settings and TV inputs still work. Hold OK on Standby for launcher appearance settings. Hold OK on the Control Center logo to edit controls; changes save immediately. Hold OK on the large widget to swap with a compatible control not currently displayed. Press Back to close. Press OK on Wi-Fi or Bluetooth to open the quick panel, or hold OK for native settings. Picture Mode opens the native preset selector directly. Wi-Fi works with Location off using the native chooser; Android may ask for Nearby devices only for Bluetooth details.

#### 5. (Optional) Make it the default launcher

If the TV offers a default Home-app picker, choose MainChickTVOS there. Alternatively, on compatible devices:

```sh
adb -s TV_SERIAL shell cmd package set-home-activity --user 0 com.ansub.tvnext/.MainActivity
adb -s TV_SERIAL shell cmd package resolve-activity --brief --user 0 -a android.intent.action.MAIN -c android.intent.category.HOME
```

The resolver should now show com.ansub.tvnext/.MainActivity. Press the physical remote's Home button to verify. Some Google TV firmware ignores third-party HOME selection. In that case, you can still open MainChickTVOS via the launch command; do not disable or uninstall your factory launcher just to force it.

On the tested Hisense, a separately enabled Home Button accessibility service and reversible stock-launcher configuration were used to handle manufacturer-specific behavior. Accessibility has broad permissions; enable only if you understand and need the feature. Keep a working recovery path. Do not blindly reproduce device-specific package commands on another TV.

#### 6. Install companion apps

Both apps are separately maintained, not bundled inside MainChickTVOS. The AI setup prompt installs them by default unless you opt out. For manual setup, obtain the compatible APK from each official publisher and copy it into the platform-tools folder.

- **[SmartTube Stable](https://github.com/yuliskov/SmartTube#installation)** ([official releases](https://github.com/yuliskov/SmartTube/releases)): required for direct Favorites playback. Use the Stable APK, not Beta or third-party mirrors.
- **[AdGuard for Android TV](https://adguard.com/en/adguard-android-tv/overview.html)** ([official TV APK download](https://agrd.io/tvapk)): optional device-level ad and tracker protection, subject to device and license limitations.

Rename the downloaded APKs locally to match these examples, and skip an app if it is already installed and working:

```sh
adb -s TV_SERIAL install -r smarttube-stable.apk
adb -s TV_SERIAL install -r adguard-android-tv.apk
adb -s TV_SERIAL shell pm path org.smarttube.stable
```

Both installations should report Success. Open SmartTube from the launcher, then test one Favorites card. Open AdGuard and follow the official onboarding; review the VPN permission before approving it and turn on protection/automatic startup only if you want those settings. AdGuard licensing is separate and paid features may require a license. Never use modified or cracked APKs. No ad blocker can guarantee removal of every in-stream video ad.

#### 7. Personalize (all optional)

- **Control Center:** wallpaper and sound. Hold OK on Standby to edit clock styles, size and time format. Hold OK on the Control Center logo to add, remove or swap widgets.
- **Favorites:** open the Favorites app and choose Edit to add or edit YouTube links; hold OK on its Home tile to customize its icon.
- **Now Playing:** allow notification access in Android settings if you want active-session media controls; review the permission before granting it. SmartTube Stable must be installed for Favorites playback (see step 6).
- **Standby:** choose MainChickTVOS Ambient Clock under system Screensaver settings, if available.
- **AdGuard:** a separate app, not bundled. VPN and boot behavior depend on the device and AdGuard's settings. There is no guarantee of blocking all in-stream video ads.

Once you have verified Home works, disable network/wireless debugging (and revoke debugging authorizations if no longer needed). Only reconnect on a trusted network for updates.

### Restore your original Home launcher

If you didn't change the default Home app, just press Home as usual. If you did, connect ADB again, choose the previous launcher in Android's Home-app picker, or use the original HOME component you saved:

```sh
adb -s TV_SERIAL shell cmd package set-home-activity --user 0 ORIGINAL_HOME_COMPONENT
adb -s TV_SERIAL shell cmd package resolve-activity --brief --user 0 -a android.intent.action.MAIN -c android.intent.category.HOME
```

Replace ORIGINAL_HOME_COMPONENT with the actual saved package/activity. Ensure the stock launcher is enabled before switching. Press Home and verify the original launcher works. Only then, if you no longer want MainChickTVOS, uninstall it via Settings → Apps or:

```sh
adb -s TV_SERIAL uninstall com.ansub.tvnext
```

Uninstalling removes MainChickTVOS's own local preferences and Favorites. It does not uninstall other apps. Turn off debugging after recovery. On firmware that does not support these commands, use the TV's Settings menus or manufacturer support rather than changing unknown system packages.

## Build from source

This is an APK reconstruction project: original smali and resource APK plus Java extensions, assembled into the existing compatible package. It does not require Gradle. Use Windows PowerShell, Java/JDK 17+, Python 3, Android SDK API 34 and build tools 34, and JADX headless MCP 0.8.0's all-in-one JAR containing D8 and smali/baksmali.

Set these local environment variables or pass equivalent parameters:

```powershell
$env:MAINCHICKTVOS_TOOLS_JAR = 'C:\path\to\jadx-headless-mcp-0.8.0-all.jar'
$env:MAINCHICKTVOS_ANDROID_JAR = 'C:\path\to\android-34\android.jar'
$env:MAINCHICKTVOS_BUILD_TOOLS = 'C:\path\to\build-tools\34.0.0'
.\build.ps1 -SkipSign
```

The build writes v4-aligned.apk. To sign for an existing install, use the same local signing key as that install (a different key will be rejected by Android); supply the signing key path and password environment variables locally. The signing key, passwords and device-specific data are deliberately excluded.

The repo contains the original APK needed for resource reconstruction, smali-original/, module/*.java, patch.py, its helper patches, dream_manifest.py, favorites.json and DexPatch.java. Generated smali, class files, intermediate APKs, SDKs, screen captures and local backups are excluded.

## Upstream attribution

MainChickTVOS is a modified launcher based on [TV Detox v1.5.7](https://github.com/Ansub/tv-detox/releases/tag/v1.5.7) by Ansub Khan. The original software is MIT-licensed; see [TV-Detox-MIT.txt](TV-Detox-MIT.txt). The original copyright and permission notice is also included inside the signed APK. Third-party artwork and other assets retain their separate rights.

## Photo credits

See [wallpaper-assets/CREDITS.txt](wallpaper-assets/CREDITS.txt) for credit, source and license of each photograph. The derived thumbnails retain the corresponding image license. Mac wallpaper previews and links are from [512 Pixels](https://512pixels.net/projects/default-mac-wallpapers-in-5k/); original image rights remain with Apple and respective owners. The public APK does not bundle the Apple previews or full-size images. Its Mac gallery loads previews remotely and downloads full versions only on selection; first-time previews may take longer. Previously committed thumbnail files are not required to build the public APK. These photo licenses are separate from the launcher source.

## Latest verified performance

Six identical Control Center open/close cycles on the Hisense test TV (Android 11, 1080p UI):

| Measure | Before | Optimized |
| --- | ---: | ---: |
| Janky frames | 92.14% | 25.58% |
| Median frame | 42 ms | 8 ms |
| 90th percentile | 77 ms | 40 ms |

A separate five-second idle rotation sample showed 1 of 62 frames janky (1.61%) and a 7 ms median. These are local device samples, not a universal performance guarantee. 264 hourly schedule cases passed; the Big Sur dynamic day/night pair and three-minute unused-download cleanup were also verified on the TV.

Now Playing reads only active media-session metadata through the explicitly enabled notification-listener service; notification contents are not read. Internet access is used by the wallpaper catalog, on-demand downloads, and public YouTube thumbnail fetches for selected favorites. No signing passwords, keys or device IPs are committed. The screenshots below are authorized captures of the actual launcher on the test TV; no viewing history or logs are included.
