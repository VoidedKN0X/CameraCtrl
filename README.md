# CameraCtrl

**A private, offline camera that saves the sensor's own RAW data, on every lens your phone lets apps use.**

[![Latest release](https://img.shields.io/github/v/release/VoidedKN0X/CameraCtrl?label=download)](https://github.com/VoidedKN0X/CameraCtrl/releases/latest) ![Android 15+](https://img.shields.io/badge/Android-15%2B-3DDC84?logo=android&logoColor=white) [![License: GPL-3.0](https://img.shields.io/badge/license-GPL--3.0-blue)](LICENSE) ![Telemetry-free](https://img.shields.io/badge/telemetry-none-brightgreen) ![Offline](https://img.shields.io/badge/internet-none-brightgreen) [![Sponsor](https://img.shields.io/badge/sponsor-GitHub-ea4aaa?logo=githubsponsors&logoColor=white)](https://github.com/sponsors/VoidedKN0X)

CameraCtrl is a camera app for people who want the real sensor data. It asks your phone which camera modes it offers, lens by lens, and lets you shoot RAW (DNG) on every lens that has it, alongside or instead of JPEG. It has no internet permission and no location access, so nothing leaves your phone and no photo ever carries your position.

Part of the [Ctrl series](#the-ctrl-series) by VKNXWorks.

<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/VoidedKN0X/CameraCtrl"><img src=".github/assets/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a>

## Screenshots

<p>
<img src=".github/assets/screenshots/1-photo.png" width="200" alt="Photo">
<img src=".github/assets/screenshots/2-pro.png" width="200" alt="Pro">
<img src=".github/assets/screenshots/3-video.png" width="200" alt="Video">
<img src=".github/assets/screenshots/4-night.png" width="200" alt="Night">
</p>

## Features

- **RAW from the sensor:** saves DNG files with the sensor's own data, before the phone's processing. Open them in [LumenCtrl](https://github.com/VoidedKN0X/LumenCtrl) or any RAW editor
- **Every RAW profile, detected on your phone:** RAW16, RAW12 and RAW10 are all turned into DNG; RAW_PRIVATE is listed when a lens has it. Nothing is hard-coded per phone model
- **Maximum resolution mode:** on lenses where Android offers it (its "ultra high resolution sensor" mode), CameraCtrl shoots the sensor's full pixel count, for example 50 or 200 MP, in RAW or JPEG
- **Every lens:** the phone's AUTO multi-camera with pinch zoom, plus each physical lens on its own (ultra-wide, main, telephoto, front) where the phone allows it
- **Camera modes page:** everything your phone reports for each lens: sensor size and pixel count, colour filter, RAW profiles and sizes, maximum resolution mode, JPEG and video sizes, 10-bit HDR, ISO and shutter ranges, closest focus, whether close-up switching can use the lens, and Camera2 level
- **Pro controls:** manual ISO and shutter speed (down to the lens's longest exposure), manual focus, white balance presets and exposure compensation
- **Tap to focus**, rule-of-thirds grid, self-timer (3 or 10 s), torch
- **Flash for photos:** off, automatic or on, on lenses with a flash. With automatic exposure the camera measures with a pre-flash first; with manual exposure the flash fires once in the photo
- **Volume keys as the shutter:** either volume key takes a photo, or starts and stops a video, while the viewfinder is open (can be turned off)
- **Exposure bracketing:** 3 photos ±1 or ±2 EV, or 5 photos ±1 EV, in one press (the **BKT** chip), on lenses with manual exposure. The shutter speed changes first; ISO takes over past a quarter second
- **Histogram, focus peaking and a level:** a live brightness histogram, violet edges on what's sharp while you focus by hand, and a horizon line that turns violet when the phone is straight
- **Zero shutter lag and Ultra HDR photos**, on lenses that offer them: the camera can save the moment you pressed, and JPEGs can carry an HDR gain map for brighter highlights on HDR screens
- **Automatic lens switching for close-ups (macro):** in AUTO and on a lens CameraCtrl picked itself, when the subject is closer than the lens in use can focus, CameraCtrl switches to a lens that focuses closer (or, if the phone doesn't let apps open that lens, zooms AUTO out to its widest lens) and back again when the subject is farther away. A **MACRO** pill shows while it's switched; tap it to go back. It goes only by what your phone reports for each lens (closest focus, whether that's in real units, focal length), nothing per phone model; the camera modes page says per lens whether it can be used and why not
- **Night mode:** takes a burst of 6 (handheld) or 8 (tripod) photos, lines them up and merges them into one JPEG with much less noise. It's a multi-frame merge, not one long exposure, and the app says so; RAW stays in Photo mode
- **Interval shooting and timelapses:** a photo every 1 s to 10 min, for a number of shots, a length of time or until you stop. Keep every photo, or let CameraCtrl build a timelapse video (30 fps, HEVC or H.264) on the phone. The run goes on with the screen dimmed or off
- **QR code and barcode scanner:** reads QR, Data Matrix, Aztec, PDF417 and the common barcodes on the phone. Copy or share what it says; links open only when you tap Open, with the full address shown; Wi-Fi codes open Android's own add-network screen (or copy the password)
- **Video** in 4K or 1080p, HEVC or H.264, with sound if you allow the microphone. **24, 30 or 60 fps**, **stabilisation** and **10-bit HDR (HLG)**, each where the lens offers it at that resolution; the line under the viewfinder shows what is used
- **A photo for other apps:** when a chat, form or other app asks for "take a photo", CameraCtrl takes it, lets you check it (Use photo or Retake) and hands it to that app only; it isn't saved in your library
- **From the lock screen without unlocking:** the lock-screen camera (for example a double press of the power key) opens CameraCtrl over the lock screen with only the viewfinder and the photos you take then. Settings, the camera modes page, QR scanning, interval shooting and your older photos need the phone unlocked
- **Settings export and import:** save your photo, viewfinder and video settings to a file and use it again later or on another phone. The app lock and privacy settings are never in it
- **Formats:** RAW + JPEG, RAW only or JPEG only, with JPEG quality 90 to 100 %
- **No location, ever:** CameraCtrl doesn't have the location permission
- **App lock** with its own PIN and optional fingerprint unlock, and **Hide in screenshots** / **Hide in recent apps** (all off until you turn them on)
- **English, Dutch, French and German:** CameraCtrl follows your phone's language (Dutch, French or German when your phone is set to one of them, English otherwise); you can also pick one for CameraCtrl alone in Android's per-app language setting (Settings > System > Languages > App languages)
- **Ctrl / Pulse look**, shared by every Ctrl app: dark and light, high contrast, one accent colour per app (or your wallpaper's), your phone's own font and JetBrains Mono

## What your phone allows

Android lets each phone maker decide which camera modes other apps may use. CameraCtrl uses every standard Android mode your phone offers, and only those. Phone makers often keep their own extra modes (such as a 200 MP mode, night mode or their own colour processing) for their own camera app. CameraCtrl doesn't use those private modes. **Camera modes** (the info button in the viewfinder) shows exactly what your phone offers.

## Requirements

- Android 15 or newer, on a 64-bit ARM phone (nearly every phone from the last several years)
- Works on any Android ROM as a normal app: stock Android, LineageOS, GrapheneOS, CalyxOS, /e/OS and the phone makers' own systems. It doesn't need root.
- **Google-free and de-Googled:** no Google Play services, Firebase or other Google libraries, and the app never contacts Google. (The QR scanner uses ZXing, an independent open-source library that only carries a com.google package name.)

## Install

1. Open the [latest release](https://github.com/VoidedKN0X/CameraCtrl/releases/latest) on your phone, scroll down to **Assets** and tap the file that ends in `.apk` (for example `CameraCtrl-v0.1.0.apk`). The "Source code" zip and tar.gz files are not the app; you don't need them.
2. Open it on your phone. Android may ask you to allow installing apps from your browser or file manager.
3. Updates install over the old version. Your settings are kept.

**Automatic updates:** on your phone, tap the Obtainium button above. Install [Obtainium](https://github.com/ImranR98/Obtainium) first; the button adds CameraCtrl and installs every new release for you. If the button doesn't open the app, add `https://github.com/VoidedKN0X/CameraCtrl` in Obtainium by hand.

## Is it safe to install?

- **Open source.** All of CameraCtrl's code is in this repo, under the GPL-3.0 licence. Anyone can read it.
- **Built by GitHub, not on a personal computer.** Every release on the Releases page is built by [the build workflow](.github/workflows/build.yml) on GitHub Actions, straight from the code in this repo. Each build also checks that the app has no network permission and no Google libraries. The signing key is kept away from the build: one job builds the APK without any secrets, and a separate job that runs no code from this repo signs it and checks the signature against the fingerprint below.
- **Always signed with the same key.** Android refuses to install an update signed with a different key over CameraCtrl. The SHA-256 fingerprint of CameraCtrl's signing certificate is:

  ```
  EC:F6:89:5F:2D:0F:7B:C9:1C:12:11:14:DB:3B:22:18:D5:8C:B4:04:48:F7:79:7D:A0:4C:5E:C5:1F:04:1A:1D
  ```

  Advanced users can check it with [AppVerifier](https://github.com/soupslurpr/AppVerifier).

**Check a download.** Every release is built and published by GitHub Actions, never on a personal computer:

- The release notes end with the APK's **SHA-256** checksum. Compare it with `sha256sum CameraCtrl-vX.Y.Z.apk` (or `Get-FileHash` on Windows).
- Each release APK has a signed **build provenance attestation**. With the [GitHub CLI](https://cli.github.com/), `gh attestation verify CameraCtrl-vX.Y.Z.apk -R VoidedKN0X/CameraCtrl` proves it was built by this repo's workflow from the tagged commit.
- The signing-certificate fingerprint above stays the same for every release.

**Permissions.** CameraCtrl has **no internet permission** and **no location permission**.

| Permission | What CameraCtrl uses it for |
| --- | --- |
| Camera | Taking photos and videos. |
| Record audio (optional) | Sound in videos. Asked for when you switch to Video; without it, videos are silent. |
| Use biometric hardware | Optional fingerprint unlock for the app lock. |
| Hide other apps' floating windows over the PIN screen | While the lock or PIN screen is showing, other apps' floating windows are hidden over it. |
| Run foreground service, of the camera type | Only while an interval run or timelapse you started is going: it keeps the camera working with the screen dimmed or off, and shows a notification (if notifications are allowed) with a Stop button. Nothing runs in the background otherwise. |
| App-internal broadcasts (`com.vknxworks.cameractrl.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`) | Added by AndroidX so that only CameraCtrl itself can send to its own internal receivers. |

See [Privacy](#privacy) for what happens to your data.

## Getting started

- **Shoot:** tap the shutter. The chip at the top left switches between RAW+JPEG, RAW and JPEG; **MAX RES** appears on lenses that have a maximum resolution mode.
- **Modes:** the row at the bottom: **PHOTO**, **NIGHT**, **VIDEO**, **INTERVAL** and **SCAN**. Night and Interval show their options above the shutter (handheld or tripod; interval, when to stop, photos or video). While an interval run is going, the screen shows the last shot and the progress instead of the preview; **Dim screen** turns it black until you tap it, and **Stop** ends the run (a timelapse video is then finished and saved).
- **Lenses:** the row above the shutter: **AUTO** is the phone's multi-camera (pinch to zoom), the numbers are the single lenses.
- **Pro:** tap **PRO** for ISO, shutter, focus, white balance and EV. **AUTO** gives exposure back to the camera.
- **Camera modes:** the info button at the top shows what each lens offers.
- **Flash:** the flash button at the top cycles off, automatic and on (Photo mode). **BKT** turns on exposure bracketing and picks how many photos.
- **Settings** (profile picture): format, RAW profile, maximum resolution, JPEG quality, timer, grid, shutter sound, volume keys, zero shutter lag, Ultra HDR, close-up switching, histogram, focus peaking, level, video resolution, frame rate, codec, stabilisation and HDR, the settings file, and privacy.

Photos are saved in **DCIM/CameraCtrl**, videos in **Movies/CameraCtrl**.

## App lock

Turn the app lock on under **Settings > Privacy and security > App lock**. It's off until you turn it on.

- **Its own app PIN** of at least 6 digits, separate from your phone's screen lock. Very obvious PINs such as 111111 or 123456 are refused.
- **Unlock with fingerprint** (optional) only accepts strong biometrics, checked by the phone's secure hardware. The PIN is still needed after the phone restarts and at least every 72 hours.
- **The PIN is never stored.** It's stretched with 600,000 rounds of PBKDF2 and mixed with a key held in the phone's secure hardware.
- **Wrong PINs:** after 5 tries you wait 30 seconds, doubling up to 15 minutes. Restarting the app or the phone, or changing the clock, doesn't skip the wait.
- **Forgot your PIN?** It can't be recovered. The lock screen offers to reset CameraCtrl's settings and turn the lock off, after you confirm with your phone's own screen lock (PIN, pattern, password or fingerprint) if it has one, so someone holding your unlocked phone can't simply reset it. Your photos and videos aren't touched.

## Privacy

**Telemetry-free.** CameraCtrl has no analytics, crash reporting, usage stats or tracking of any kind. It has **no internet permission**, works fully offline and never connects to the internet.

- Photos and videos are written straight into your library on the phone. CameraCtrl keeps no copies of its own.
- **No location** is ever saved in your photos: CameraCtrl can't read your location at all.
- The camera is only open while the viewfinder is on screen; it closes when you leave the app.
- The lock-screen camera has no app lock of its own because it shows nothing you took before: only the viewfinder and the photos from that visit. A photo opens in your gallery only after you unlock, and the lock-screen camera closes when the screen turns off. Everything else in CameraCtrl still asks for the app lock.
- A photo taken for another app goes only to that app (to the place it asked for, or as a small picture in the reply) and isn't saved in your library. The place it asks for must be one that app can write itself: Android refuses the request otherwise, and CameraCtrl never writes into the phone's media library or its own files for another app, so no app can make CameraCtrl overwrite a photo you took.
- A settings file holds only camera settings (no app lock, no privacy settings) and is saved only where you choose.
- The level uses the phone's motion sensor, which needs no permission, only while the level is on and the viewfinder is open. The one exception is an interval run you start yourself: it keeps the camera until the run ends or you stop it, with Android's foreground-service notice showing that the camera is in use.
- Night mode and the timelapse video are made on the phone. The QR scanner decodes codes on the phone with ZXing; nothing is looked up online, and a link only opens in your browser when you tap Open.
- Settings are in CameraCtrl's private storage. Android backups don't include them, and CameraCtrl is left out of Android's cloud backup and its phone-to-phone transfer.
- The Support, Report a bug, Source code and Licence links on the You page open in your browser, only when you tap them.

## Security

Found a security problem? Please don't open a public issue: [report it privately](https://github.com/VoidedKN0X/CameraCtrl/security/advisories/new). [SECURITY.md](SECURITY.md) says what counts, which versions get fixes and how releases are built and protected.

## How CameraCtrl is made

CameraCtrl is a one-person project by VoidedKN0X (VKNXWorks). Much of the code is written with the help of AI (Claude, by Anthropic). I decide what the app does, review the changes and use the app myself. Every change is listed in the [changelog](CHANGELOG.md), and you can read every line of code here.

## Build from source

You need [Android Studio](https://developer.android.com/studio), or JDK 17 or newer and the Android SDK.

1. Clone the repo:
   ```bash
   git clone https://github.com/VoidedKN0X/CameraCtrl.git
   cd CameraCtrl
   ```
2. Build the app:
   ```bash
   ./gradlew assembleDebug
   ```
   On Windows, use `gradlew.bat assembleDebug`.
3. The APK is in `app/build/outputs/apk/debug/`. Copy it to your phone and install it.

**Dependency verification.** Every library and build plugin download is checked against the sha256 checksums in `gradle/verification-metadata.xml`, and the build fails on any mismatch. When you change a dependency, a plugin or the Gradle version, run the **Dependency verification metadata** workflow (Actions tab, *Run workflow*), check the diff of the file it prints and commit it in the same push.

## Support the project

CameraCtrl is free and open source. If it's useful to you, you can support development on [GitHub Sponsors](https://github.com/sponsors/VoidedKN0X). Please report bugs and ideas with the [bug report and feature request forms](https://github.com/VoidedKN0X/CameraCtrl/issues/new/choose). Starring the repo helps too.

Found a security problem? Please don't open a public issue; see [SECURITY.md](SECURITY.md).

## The Ctrl series

Native apps for self-hosted services and everyday tools, all with the same design. Most of them exist for Android and for Linux phones (postmarketOS / Phosh). The Android apps install from their Releases page or the [CtrlF-Droid](https://github.com/VoidedKN0X/CtrlF-Droid) F-Droid repo, the Linux apps with apk from the [Ctrl apk repository](https://github.com/VoidedKN0X/ctrl-apk).

| App | What it's for | Android | Linux |
| --- | --- | --- | --- |
| AdCtrl | Control your AdGuard Home DNS server | [AdCtrl](https://github.com/VoidedKN0X/AdCtrl) | [AdCtrl-Linux](https://github.com/VoidedKN0X/AdCtrl-Linux) |
| ArrCtrl | Radarr, Sonarr, Prowlarr, Bazarr, qBittorrent, autobrr and Cleanuparr in one app | [ArrCtrl](https://github.com/VoidedKN0X/ArrCtrl) | [ArrCtrl-Linux](https://github.com/VoidedKN0X/ArrCtrl-Linux) |
| AskCtrl | Chat with Claude, OpenAI and your own AI servers, with your own keys | [AskCtrl](https://github.com/VoidedKN0X/AskCtrl) | [AskCtrl-Linux](https://github.com/VoidedKN0X/AskCtrl-Linux) |
| AuthCtrl | Offline two-factor authenticator with an encrypted vault | [AuthCtrl](https://github.com/VoidedKN0X/AuthCtrl) | [AuthCtrl-Linux](https://github.com/VoidedKN0X/AuthCtrl-Linux) |
| BeamCtrl | TV remote for phones with an IR blaster | [BeamCtrl](https://github.com/VoidedKN0X/BeamCtrl) | – |
| BinCtrl | Waste collection calendar for Belgium, with reminders | [BinCtrl](https://github.com/VoidedKN0X/BinCtrl) | [BinCtrl-Linux](https://github.com/VoidedKN0X/BinCtrl-Linux) |
| CallCtrl | Phone app: dialer, call history and in-call screen | [CallCtrl](https://github.com/VoidedKN0X/CallCtrl) | – |
| **CameraCtrl** (this app) | Private camera with RAW (DNG) on every lens | [CameraCtrl](https://github.com/VoidedKN0X/CameraCtrl) | [CameraCtrl-Linux](https://github.com/VoidedKN0X/CameraCtrl-Linux) |
| ChatCtrl | Matrix chat client for matrix.org and self-hosted Synapse | [ChatCtrl](https://github.com/VoidedKN0X/ChatCtrl) | [ChatCtrl-Linux](https://github.com/VoidedKN0X/ChatCtrl-Linux) |
| ClockCtrl | Alarms, timers, stopwatch and world clock | [ClockCtrl](https://github.com/VoidedKN0X/ClockCtrl) | [ClockCtrl-Linux](https://github.com/VoidedKN0X/ClockCtrl-Linux) |
| ContactCtrl | Contacts: browse, edit, import and export | [ContactCtrl](https://github.com/VoidedKN0X/ContactCtrl) | – |
| CordCtrl | Unofficial, native Discord client | [CordCtrl](https://github.com/VoidedKN0X/CordCtrl) | [CordCtrl-Linux](https://github.com/VoidedKN0X/CordCtrl-Linux) |
| CraftyCtrl | Manage Minecraft servers on Crafty Controller | [CraftyCtrl](https://github.com/VoidedKN0X/CraftyCtrl) | [CraftyCtrl-Linux](https://github.com/VoidedKN0X/CraftyCtrl-Linux) |
| DateCtrl | Calendar for the calendars on your phone and your accounts | [DateCtrl](https://github.com/VoidedKN0X/DateCtrl) | [DateCtrl-Linux](https://github.com/VoidedKN0X/DateCtrl-Linux) |
| DiagCtrl | Offline phone tests and reports | [DiagCtrl](https://github.com/VoidedKN0X/DiagCtrl) | – |
| DocCtrl | Private, offline viewer for PDFs, e-books and comics | [DocCtrl](https://github.com/VoidedKN0X/DocCtrl) | [DocCtrl-Linux](https://github.com/VoidedKN0X/DocCtrl-Linux) |
| FilesCtrl | File manager with NFS, SMB, SFTP, FTP and WebDAV | [FilesCtrl](https://github.com/VoidedKN0X/FilesCtrl) | [FilesCtrl-Linux](https://github.com/VoidedKN0X/FilesCtrl-Linux) |
| FluxCtrl | Native Fluxer chat client with voice and video calls | [FluxCtrl](https://github.com/VoidedKN0X/FluxCtrl) | [FluxCtrl-Linux](https://github.com/VoidedKN0X/FluxCtrl-Linux) |
| FrigateCtrl | Watch and review your Frigate NVR cameras | [FrigateCtrl](https://github.com/VoidedKN0X/FrigateCtrl) | [FrigateCtrl-Linux](https://github.com/VoidedKN0X/FrigateCtrl-Linux) |
| GalleryCtrl | Private, offline gallery with an encrypted vault | [GalleryCtrl](https://github.com/VoidedKN0X/GalleryCtrl) | [GalleryCtrl-Linux](https://github.com/VoidedKN0X/GalleryCtrl-Linux) |
| HomeCtrl | Native app for your Home Assistant | [HomeCtrl](https://github.com/VoidedKN0X/HomeCtrl) | [HomeCtrl-Linux](https://github.com/VoidedKN0X/HomeCtrl-Linux) |
| ImmichCtrl | Photos and backup for your Immich server | [ImmichCtrl](https://github.com/VoidedKN0X/ImmichCtrl) | [ImmichCtrl-Linux](https://github.com/VoidedKN0X/ImmichCtrl-Linux) |
| JellyCtrl | Movies, shows, music and Live TV from Jellyfin | [JellyCtrl](https://github.com/VoidedKN0X/JellyCtrl) | [JellyCtrl-Linux](https://github.com/VoidedKN0X/JellyCtrl-Linux) |
| LijnCtrl | Live De Lijn bus and tram departures | [LijnCtrl](https://github.com/VoidedKN0X/LijnCtrl) | [LijnCtrl-Linux](https://github.com/VoidedKN0X/LijnCtrl-Linux) |
| LinkCtrl | Connect your phone and computer (KDE Connect) | [LinkCtrl](https://github.com/VoidedKN0X/LinkCtrl) | [LinkCtrl-Linux](https://github.com/VoidedKN0X/LinkCtrl-Linux) |
| LumenCtrl | Private, offline photo and video editor | [LumenCtrl](https://github.com/VoidedKN0X/LumenCtrl) | [LumenCtrl-Linux](https://github.com/VoidedKN0X/LumenCtrl-Linux) |
| MailCtrl | Email for Gmail and Proton Mail | [MailCtrl](https://github.com/VoidedKN0X/MailCtrl) | [MailCtrl-Linux](https://github.com/VoidedKN0X/MailCtrl-Linux) |
| MapsCtrl | Private, offline maps and navigation | [MapsCtrl](https://github.com/VoidedKN0X/MapsCtrl) | [MapsCtrl-Linux](https://github.com/VoidedKN0X/MapsCtrl-Linux) |
| MemoCtrl | Notes on your Memos server | [MemoCtrl](https://github.com/VoidedKN0X/MemoCtrl) | [MemoCtrl-Linux](https://github.com/VoidedKN0X/MemoCtrl-Linux) |
| NaviCtrl | Music player for Navidrome servers | [NaviCtrl](https://github.com/VoidedKN0X/NaviCtrl) | [NaviCtrl-Linux](https://github.com/VoidedKN0X/NaviCtrl-Linux) |
| NtfyCtrl | Shared ntfy push service for the Ctrl apps, with topics and history | – | [NtfyCtrl-Linux](https://github.com/VoidedKN0X/NtfyCtrl-Linux) |
| PaperCtrl | Scan and browse documents on Paperless-ngx | [PaperCtrl](https://github.com/VoidedKN0X/PaperCtrl) | [PaperCtrl-Linux](https://github.com/VoidedKN0X/PaperCtrl-Linux) |
| PrintCtrl | Bambu Lab printers through Bambuddy, and Spoolman spools | [PrintCtrl](https://github.com/VoidedKN0X/PrintCtrl) | [PrintCtrl-Linux](https://github.com/VoidedKN0X/PrintCtrl-Linux) |
| ProxCtrl | Manage your Proxmox VE server | [ProxCtrl](https://github.com/VoidedKN0X/ProxCtrl) | [ProxCtrl-Linux](https://github.com/VoidedKN0X/ProxCtrl-Linux) |
| RecorderCtrl | Private, offline voice recorder | [RecorderCtrl](https://github.com/VoidedKN0X/RecorderCtrl) | [RecorderCtrl-Linux](https://github.com/VoidedKN0X/RecorderCtrl-Linux) |
| ReelCtrl | Video and music player for the files on your phone and network streams | [ReelCtrl](https://github.com/VoidedKN0X/ReelCtrl) | [ReelCtrl-Linux](https://github.com/VoidedKN0X/ReelCtrl-Linux) |
| RideCtrl | Offline maintenance, fuel and mod log for your vehicles | [RideCtrl](https://github.com/VoidedKN0X/RideCtrl) | [RideCtrl-Linux](https://github.com/VoidedKN0X/RideCtrl-Linux) |
| SeerrCtrl | Request movies and shows on Seerr / Jellyseerr | [SeerrCtrl](https://github.com/VoidedKN0X/SeerrCtrl) | [SeerrCtrl-Linux](https://github.com/VoidedKN0X/SeerrCtrl-Linux) |
| SendCtrl | Send files and text to nearby devices with LocalSend | [SendCtrl](https://github.com/VoidedKN0X/SendCtrl) | [SendCtrl-Linux](https://github.com/VoidedKN0X/SendCtrl-Linux) |
| ShutterCtrl | Remote control and photo transfer for Canon cameras | [ShutterCtrl](https://github.com/VoidedKN0X/ShutterCtrl) | – |
| SkyCtrl | Weather, air quality, pollen and warnings for your places | [SkyCtrl](https://github.com/VoidedKN0X/SkyCtrl) | [SkyCtrl-Linux](https://github.com/VoidedKN0X/SkyCtrl-Linux) |
| SoundCtrl | JBL headphones and speakers, without the account | [SoundCtrl](https://github.com/VoidedKN0X/SoundCtrl) | – |
| SumCtrl | Offline calculator, unit converter and work tools | [SumCtrl](https://github.com/VoidedKN0X/SumCtrl) | [SumCtrl-Linux](https://github.com/VoidedKN0X/SumCtrl-Linux) |
| SynapseCtrl | Administer your Matrix Synapse server | [SynapseCtrl](https://github.com/VoidedKN0X/SynapseCtrl) | [SynapseCtrl-Linux](https://github.com/VoidedKN0X/SynapseCtrl-Linux) |
| TalkCtrl | Cardo intercom settings, radio and updates | [TalkCtrl](https://github.com/VoidedKN0X/TalkCtrl) | – |
| TapoCtrl | Tapo plugs, bulbs and cameras on your home network | [TapoCtrl](https://github.com/VoidedKN0X/TapoCtrl) | [TapoCtrl-Linux](https://github.com/VoidedKN0X/TapoCtrl-Linux) |
| TextCtrl | Private SMS and MMS messaging | [TextCtrl](https://github.com/VoidedKN0X/TextCtrl) | – |
| TrueCtrl | Monitor and manage your TrueNAS server | [TrueCtrl](https://github.com/VoidedKN0X/TrueCtrl) | [TrueCtrl-Linux](https://github.com/VoidedKN0X/TrueCtrl-Linux) |
| TubeCtrl | YouTube without ads, with SponsorBlock, Return YouTube Dislike and DeArrow | [TubeCtrl](https://github.com/VoidedKN0X/TubeCtrl) | [TubeCtrl-Linux](https://github.com/VoidedKN0X/TubeCtrl-Linux) |
| VaultCtrl | Bitwarden and Vaultwarden password manager | [VaultCtrl](https://github.com/VoidedKN0X/VaultCtrl) | [VaultCtrl-Linux](https://github.com/VoidedKN0X/VaultCtrl-Linux) |
| WakeCtrl | Keep the screen awake, per app or while charging | [WakeCtrl](https://github.com/VoidedKN0X/WakeCtrl) | – |
| WrtCtrl | Manage your OpenWrt router | [WrtCtrl](https://github.com/VoidedKN0X/WrtCtrl) | [WrtCtrl-Linux](https://github.com/VoidedKN0X/WrtCtrl-Linux) |

## License

CameraCtrl is licensed under the [GNU General Public License v3.0](LICENSE). © VKNXWorks

QR codes and barcodes are decoded with [ZXing](https://github.com/zxing/zxing) core, under the Apache License 2.0.

Font, bundled in the app (nothing is downloaded): [JetBrains Mono](https://github.com/JetBrains/JetBrainsMono), under the SIL Open Font License 1.1 ([FONT-LICENSE-JetBrainsMono.txt](FONT-LICENSE-JetBrainsMono.txt)). Everything else uses your phone's own font.
