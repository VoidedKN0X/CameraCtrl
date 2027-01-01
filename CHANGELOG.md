# Changelog

What changed in each CameraCtrl release. Every release on the [Releases page](https://github.com/VoidedKN0X/CameraCtrl/releases) also lists the exact changes in that build.

To publish a new version: bump `versionCode` and `versionName` in `app/build.gradle.kts`, add a section here, and push to `main`. Pushes without a version bump only build; they don't make a release.

## v0.11.10 (2027-01-01)

Checked before this release was published, with builds shrunk like the released one, without internet, and without a crash. **On a Samsung Galaxy S9:** updated from 0.11.9 with the app lock on, where a wrong PIN was refused and the right one opened the app; a new PIN, with Back tapped twice while it was being saved; the lock off and on again, with restarts; and 23 settings changed, which were kept after a restart. **On an Android emulator:** its tallest panel, the choice of the RAW format, in six text sizes on its side and in three upright: opened, an entry tapped, scrolled to its last line and closed with Back. **Not tried:** a real camera, taking a photo or a video, and a real fingerprint; nothing in them changed.

### Fixed
- **A panel that fills almost the whole screen reacts to taps.** In two of the Ctrl apps, such a panel took no tap and didn't close with Back, with the phone on its side or with large text. CameraCtrl has the same kind of panel; a narrow strip above it stays free now.

## v0.11.9 (2026-12-29)

Checked before this release was published, on a Samsung Galaxy S9, with test builds shrunk like the released ones, without internet, and without a crash. **The real camera was never opened:** a drawn, numbered picture took its place. **The camera page:** the white ring was there each time after going from Interval, Night and Video back to Photo; with PRO on, Night and Interval showed their own options, in English and German at normal, large and the largest text; the options scrolled, and the picture, the shutter button and the row of modes kept their place; the last choices in every row could be reached. An interval with a fixed ISO was started up to the point where the camera would open. **Without a camera:** a test build that finds none showed the button at the top, and it opened the page with the settings; also seen in the light theme, with large text, and in German with the phone on its side. **Last, on the final code:** "Import settings?" in German with the largest text and the phone on its side, with nearly every setting changed, could be read to its last word; after updating from 0.11.8 with the app lock on, the PIN still worked and a wrong one was refused; the lock off and on again, each with a restart. **On an Android emulator without a camera,** on the final code: Cancel and Back tapped while the PIN was being saved; the PIN page on its side in Dutch and German with large text, where digits already typed stayed; the fingerprint with a made-up finger (a finger nobody saved was refused, the right one opened the app, and turning it on asked for the PIN); and "Forgot PIN?" in German and French at the largest text, on its side read to its last word, with its buttons apart from each other. The lock was not reset there. **Not tried again,** because nothing in them changed: writing the settings file. **Not tried:** a real camera, and taking a photo or a video.

### Fixed
- The shutter button's white ring no longer disappears in Photo.
- With PRO on, Night and Interval keep their own options. Before, they were gone until you turned PRO off.
- With large text or a small screen, these controls scroll. The picture and the shutter button keep their place.
- With the largest text, white balance and exposure in PRO are no longer squeezed or missing, and the words beside the interval's choices aren't broken in two.
- On a phone without a camera, there is a way to the settings.
- With large text, the words of a question can be scrolled. Before, their end was cut off: "Import settings?" didn't show every setting that would change. With the phone on its side the question is also wider. Long buttons no longer touch each other.

## v0.11.8 (2026-12-27)

Checked before this release was published, with test builds shrunk like the released ones, without internet, and without a crash. **The real camera was never opened:** a drawn, numbered picture took its place. **On a Samsung Galaxy S9:** after updating from 0.11.7 with the app lock on, the PIN still worked and a wrong one was refused. **The picture:** in Photo it had the same place and size as in 0.11.7; in Pro and Video it stayed in the middle and clear of the top bar and the buttons, where 0.11.7 covered them; tapping to focus pointed at the square that was tapped, in all three; Photo and Video also with large text. **App lock:** off and on again, each with a restart; Cancel and Back tapped while it was being saved; the PIN page with the phone on its side, in Dutch and German with large text, where digits already typed stayed; "Forgot PIN?" to the end. **With CameraCtrl ended by Android while the file page was open:** the settings were saved whole, also over an earlier, longer file; and when they couldn't be read, no new file was left and an earlier one stayed as it was. **Looks:** the pages in the light theme and with large and the largest text, and the first page in Dutch, German and French. Turning on the fingerprint asked for the PIN first and stayed off after a wrong PIN and Back, with a stand-in for the finger. **Not tried:** a real camera, taking a photo or a video, and a real finger.

### Changed
- **Turning on fingerprint unlock asks for your PIN first.** That way nobody can add their own finger while the app happens to be open. If it is on already, nothing changes.

### Fixed
- **The camera picture no longer covers the buttons.** In Pro and Video it ran over the top bar and, depending on the phone, over the lens buttons or the shutter button. It was seen on a phone with ColorOS and on a Galaxy S9. The picture now gets smaller when there is less room.
- In the light theme, the chosen mode, lens and Pro setting can be read on the black camera page. They took the light theme's colour, too dark to read on black. The phone's status bar is light there now too.
- Turning the lock off is refused when the app locks at that same moment.
- Back and Cancel no longer leave a PIN page while your PIN is being checked or saved. The page says "Saving…" meanwhile.
- The PIN keys no longer move when a longer message comes or goes.
- The message when "Forgot PIN?" couldn't delete everything is short enough to be read whole.
- After a wrong PIN, some of the keys you had pressed lost their background.
- When your settings can't be read, saving them to a file says so and leaves no empty file behind.
- With large text, long texts in the settings are no longer cut off with dots.

## v0.11.7 (2026-12-25)

Checked before this release was published, on a Samsung Galaxy S9 with test builds shrunk like the released ones, without internet and without a crash. **The camera was never opened:** the test builds weren't even allowed to ask for it, and photos and timelapses were made from drawn pictures. **Done with taps:** the PIN after the update from 0.11.6 with the app lock on; turning the lock off and on again; "Try again" and "Start over" after damaged settings, which 0.11.6 silently replaced by the standard ones and this version says and keeps; and "Forgot PIN?" to the end, after which only the empty settings and the lock's own switched-off files were left. **Done with test commands and drawn pictures:** a series of four while the library refused every photo, where 0.11.6 stopped after three and this version took all four, kept them and saved them later; a refused timelapse and a refused photo, saved at the next start; an unfinished timelapse, removed after two starts; and a damaged lock file, where the PIN still worked. **Only in automatic tests:** telling from the file whether a photo or video is cut off, a full storage, a lock that can't be turned off or reset because nothing can be saved, and both lock files damaged. **Only read in the code:** the export of settings, and that a file that can't be read right now isn't removed. **Not tried:** a real camera and a real fingerprint.

### Fixed
- **An interval series goes on when your library doesn't take a photo.** The photo is kept and saved later, so it no longer counts as a failed one.
- **Whether a kept photo or video is complete is told by the file itself,** not by whether Android can open it at that moment. What can't be read right now is never removed as unfinished.
- **Settings that can't be read are no longer taken for the standard ones.** CameraCtrl says so and lets you try again or start over. Until then CameraCtrl hides itself in screenshots and recent apps, and nothing is written over the damaged file.
- **A damaged lock file no longer turns the app lock off.** CameraCtrl keeps a second copy, and your PIN is checked with that. If both can't be read, the app stays locked.
- Turning the app lock off only counts once that is saved. When it can't be, the lock stays on, your PIN keeps working and CameraCtrl says so.
- An exported settings file always holds your own settings, also when Android ended CameraCtrl while you were choosing where to save it.

### Good to know
- A settings file that was cut off exactly between two settings still looks complete to Android. CameraCtrl then can't tell: what was cut off is back to the standard setting, without a message. It came up once in these tests with a file cut on purpose; settings are saved in one step, so it is unlikely on your phone.

## v0.11.6 (2026-12-25)

Checked before this release was published, on a Samsung Galaxy S9 with test builds shrunk like the released ones. The camera was never opened: photos, night shots, timelapses and videos were made from drawn pictures. Tried: a library that refuses everything, where 0.11.5 lost the timelapse, the night photo and the photo, and this version kept them, said so in the viewfinder and saved them after a tap; a recorder that fails at the end or halfway, where 0.11.5 deleted the video; a video that stayed hidden; and closing the app by force right after a timelapse was finished, also across the update, and right after it was saved. A storage that is really full was not tried.

### Fixed
- **A photo or video that can't be saved in your library is no longer lost.** A finished timelapse or night photo was deleted then, and so was a photo you had just taken. CameraCtrl now keeps it in its own storage, says so in the viewfinder, and tries again when it starts, when you come back to it, and when you tap the message. Only when the phone is so full that there's no room for that either, a single photo is still lost, and CameraCtrl says that it couldn't save it.
- **A video that doesn't end cleanly is no longer deleted.** It's saved in Movies/CameraCtrl, and if it doesn't seem to play CameraCtrl says so. Only when nothing at all was recorded there is nothing to keep, and it says that too.
- A finished video that stays hidden because the library didn't answer is made visible later. Android deletes such a video after a week.
- If CameraCtrl was closed after a timelapse or night photo was finished but before it was saved, it's saved at the next start. Unfinished ones, which nothing can open, are removed at the start after that.

## v0.11.5 (2026-12-24)

Checked before this release was published, with test builds on a Samsung Galaxy S9: updating from 0.11.4 with the app lock on, a wrong and the right PIN and a second start, in builds shrunk like the released ones, without letting the app use the camera. In a debug build: the page for a lost key, that trying the PIN there doesn't count as a wrong try, and the digits with the phone on its side. The way back in with a fingerprint or by resetting the lock is the same code as in the other apps of the series; it was not tried in this app itself.

### Fixed
- **"Wrong PIN" for the right PIN after a phone update.** The PIN is checked with a key in the phone's secure hardware, and after a system update some phones can't use that key any more. CameraCtrl now asks the hardware itself. If the key is lost, the lock screen says so, your fingerprint opens it, and you choose a PIN again; your settings stay. Without a fingerprint, the phone's screen lock lets you reset the lock and keep everything. If the secure storage only didn't answer, it says that instead, and it doesn't count as a wrong try.
- With the phone on its side, the PIN digits are next to the dots instead of below the edge of the screen.

### Security
- New keys are no longer made in the separate security chip but in the phone's ordinary secure hardware, and a key that still works moves over by itself at the next unlock with the PIN. This gives up some protection against someone who takes the phone apart, for keys that survive a phone update.
- The PIN's key is only replaced after the new copy was read back and opened, and nothing is deleted before that.

## v0.11.4 (2026-12-23)

Checked before this release was published, with test builds on a Samsung Galaxy S9: updating from 0.11.3 with the app lock on, without letting the app use the camera. Not tried: an interval series, where the change is.

### Fixed
- **Interval photos:** the seconds to the next photo are only counted down while CameraCtrl is on screen. The series itself is unchanged.

## v0.11.3 (2026-12-23)

Seen on a Galaxy S9 with the code of this version: in the background CameraCtrl no longer wakes up (0.11.2: about 700 times in 40 seconds, three measurements), the update from 0.11.2 keeps the chosen photo format, and a RAW+JPEG photo is saved after leaving the app and coming back. Not tried: whether a photo taken with the phone held sideways is turned the right way after coming back, and the horizon line.

### Fixed
- **CameraCtrl kept using a little battery after you left it.** The motion sensor that tells how you hold the phone (and the one for the horizon line, if that is on) kept running in the background until Android ended the app. Both now stop when you leave the viewfinder and start again when you come back.

## v0.11.2 (2026-12-23)

Seen on a Galaxy S9 with the code of this version: the update from 0.11.1 with the chosen photo format kept, the shutter button's name in photo, night, video and interval mode, a RAW+JPEG photo and a bracket of three (the right files are saved, without a location in the JPEGs), and recording a video started and stopped with the button. The phone was lying in the dark, so nothing is known about how the pictures look. Seen on a build just before it, without the new button name: a night photo, the Camera modes page in English dark, German light, French large text and Dutch landscape, and the camera's lock-screen version without that page. Not tried: TalkBack itself, scanning, interval shooting, and the setting names at the largest text size.

### Fixed
- **TalkBack:** the shutter button now has a name in every mode; in photo mode and while recording a video it had none.
- **Largest text sizes:** the names of settings are no longer cut after two lines.
- **Settings rows:** a switch's icon has the same tile as the rows around it, and rows that only tell you something show their whole text.
- Text fields ask the keyboard not to learn from what you type.

### Behind the scenes
- Releases are now signed with APK Signature Scheme v3 as well as v2 (same key: installs as an update). Every release build is checked for unexpected permissions, libraries with known vulnerabilities and logging, and the unit tests run before a release is built.

## v0.11.1 (2026-12-15)

Checked on a phone with a debug build before this release was published, without the camera permission: Back, landscape, large text, Dutch and scrolling the camera permission screen. The settings switch change is checked in code only.

### Fixed
- **Back tapped twice quickly** on a screen could also close the screen under it and leave an empty screen. Back is now ignored while a screen is still closing, and never closes the first screen.
- **Landscape:** the modes, You and Settings screens keep clear of the navigation buttons and the camera cutout at the side of the screen; the viewfinder still runs edge to edge.
- **Empty and error messages** scroll when large text or landscape doesn't fit them on screen, so their button is always reachable.
- **Settings switches** show their whole explanation instead of cutting it after three lines.

### Documentation
- README: the Ctrl series table now lists DiagCtrl, the new offline phone test and report app. Docs only; the app itself is unchanged.
- README: the Ctrl series table now lists AuthCtrl, the new offline two-factor authenticator (TOTP, HOTP, Steam, Yandex and mOTP codes in an encrypted vault, with Aegis-compatible backups). Docs only; the app itself is unchanged.

## v0.11.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **A hidden easter egg.** Tap the shutter button 10 times in quick succession for a golden "Spielberg" moment. The photos are still taken as usual.

### Changed
- **System fonts only.** The app no longer bundles its own fonts: numbers, IDs and other fixed-width text now use your phone's built-in monospace font, and everything else uses the system font as before. The app is a little smaller too.

## v0.10.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **New look: Ctrl Tonal.** The background glows are gone. Every screen is built from deep, dark tones in one colour family (soft light ones in light mode), with cards as solid rounded blocks one tone above the background instead of glass.
- **Colours follow your wallpaper.** With "Colour from wallpaper" on (the default), the background, cards, text tones and accent all come from your wallpaper. Turn it off in Settings and the same tones are worked out from the app's own colour instead.
- **Buttons** use the accent: main buttons are filled with it instead of white (or black).
- **Switches** are one solid accent colour when on (no more two-colour gradient).

## v0.9.0 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **New look: Ctrl Island.** Cards and settings lists now sit in frosted-glass islands with rounded corners and a thin edge, over a true-black (or light) background with soft glows in two colours. Text inside cards keeps clear of the edges.
- **New app icon.** A drawn camera lens on a tile that follows your phone's theme: light in light mode, dark graphite in dark mode. With themed icons turned on, it takes your system colours like the other icons.
- **Reduce transparency** (Settings): turns the glass into solid panels and switches off the blur, if you find it easier to read or want to save a little battery.

### Changed
- **Colours from your wallpaper are now on by default.** The accent and the second glow colour come from your wallpaper (Material You). To keep the app's own orange, turn off "Colour from wallpaper" in Settings; if you had turned it off before, it stays off.
- **Switches** run from the accent into the second colour when on, the knob is white and springs across, and the phone gives a light tick when you flip one.

## v0.8.2 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Text and icons are readable again.** The previous version made screen backgrounds see-through to show the glow, and on those screens text and icons without their own colour, such as screen titles, list names and top-bar icons, fell back to black on the dark background. They use the theme's text colour again.
- **No more bright blocks in lists.** Every row drew its glow past its own edges, so the rows stacked their glow on top of each other and the top of a list showed a bright, hard-edged block of colour. Each row now draws only its own part of the glow, so the glow looks the same as on the rest of the screen.
- **Labels above the big number are no longer cut off.** The first and last letters of the small labels at the top of the main card (for example the label on the left and the sort order on the right) were clipped by the card's rounded corners, left over from when the card had a box.

## v0.8.1 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The status bar is no longer black.** The app asked Android to paint the status bar (and the navigation bar) a solid colour, which your phone draws over the app. Both are now see-through, so the accent glow carries on behind the clock and icons, and the gesture bar sits over the app instead of a black strip.
- **The glow on every screen.** Screens, top bars, tab rows and the lock screen used to paint a plain background over the accent glow, so it only showed on some screens, or only behind the status bar. They now draw the same glow, lined up with the rest of the app, so it looks the same everywhere and nothing shows through when a list scrolls under a top bar.
- **A softer status bar over pictures.** The layer behind the clock is now slightly see-through (92%), so over a backdrop or artwork it reads as a soft shade rather than a solid band, while text that scrolls under it stays hidden.

## v0.8.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Your phone's own font.** All text now uses your phone's system font (Roboto, or the font your phone maker uses) instead of the bundled Instrument Sans, so the app matches the rest of your phone. Numbers and code keep JetBrains Mono. The app is a little smaller because it no longer carries its own font.
- **A floating tab bar.** The tab bar at the bottom is now a rounded pill only as wide as its tabs, centred, slightly see-through with a soft shadow and no outline. The selected tab is a round white pill (black in light mode) with its name; the others show just their icon.
- **A smaller tab title.** Each tab's title is now 24-point semibold instead of the big bold heading, and sits right under "CameraCtrl", so lists start higher on the screen.
- **Icons in small tiles.** Icons in lists and settings sit in small rounded grey tiles, and grey icons are drawn in the text colour so they're easier to see.

## v0.7.1 (2026-12-02)

Built and checked by CI only: not yet run on a phone when it was published.

### Fixed

- **"Colour from wallpaper" now reaches every control.** With the switch on, standard controls such as loading spinners, text cursors and selections, sliders and date or time pickers also take your wallpaper's colour instead of staying in CameraCtrl's own colour.

## v0.7.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Colour from wallpaper.** A new switch in Settings, "Colour from wallpaper", lets CameraCtrl use your wallpaper's colour (Material You) as its accent instead of its own, for the glow, switches, highlights and anything else in the accent colour. It's off by default; black, white and the rest of the look stay the same.

### Changed

- **No more boxes.** Lists, settings groups, cards and stat tiles no longer sit in grey boxes: everything is straight on the background, separated by spacing and thin lines, like AdCtrl.
- **The big card at the top is no longer a coloured box.** Its big number and text now sit straight on the background in white (black in light mode), with the accent kept for highlights.
- **A simpler header.** The top of each tab shows "CameraCtrl" small and grey instead of the capitalised wordmark.
- **Main buttons are white pills** (black in light mode), like in the other Ctrl apps.

## v0.6.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A new look: Pulse.** CameraCtrl gets the calmer, more modern design that AdCtrl got first, replacing the violet "Signal" look. Dark mode is now pure black with deeper, borderless cards; light mode is a soft cool white. Dark or light still follows your phone.
- **A colour of its own.** CameraCtrl's accent is now orange instead of violet, so each Ctrl app is easy to tell apart while they all share the same look.
- **The selected tab is a white pill** (black in light mode) in the tab bar, instead of a violet one.
- **Main buttons are white pills** (black in light mode) instead of violet rounded rectangles.
- **Rounder controls.** Switches, chips, small buttons and the profile picture are now fully round.
- **A new font.** Text uses Instrument Sans instead of Space Grotesk, and small labels use it too instead of a monospaced font, so the app reads more calmly.
- **Cards no longer have outlines**; they stand out from the background by their colour alone.

## v0.5.3 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. Close-up switching is unchanged.

### Security

- **Another app can no longer make CameraCtrl overwrite your photos.** When an app asks CameraCtrl to "take a photo", it names the place to save it. CameraCtrl only refused plain file paths and its own files, but it accepted an address in the phone's media library, and CameraCtrl may write to every photo it saved there. So any installed app (without any storage permission) could ask for a photo with the address of one of your CameraCtrl photos, and after you tapped "Use photo" that photo was silently replaced. Now Android itself refuses the request unless the asking app can write to that place itself, and CameraCtrl also refuses any address in the media library. Chat and form apps that ask for a photo the normal way (their own file address with permission to write it) work as before. Needs a quick test with a chat app's "take a photo".
- **"Forgot PIN?" now asks for your phone's screen lock first.** Before, anyone holding your unlocked phone could tap "Forgot PIN?" on CameraCtrl's lock screen and reset it. Now the reset first asks for your phone's own PIN, pattern, password or fingerprint. If you cancel or it fails, nothing is reset. If your phone has no screen lock at all, the reset works as before.

### Project

- CI now runs the unit tests on every build (`:app:testDebugUnitTest`), with a new test for where a photo for another app may be written.

## v0.5.2 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Close-up (macro) lens switching now also works in AUTO.** Before, CameraCtrl only switched lenses for close-ups when you were on a single lens, on the assumption that the phone's AUTO multi-camera does it by itself. Many phones (OPPO/ColorOS among them) don't do that for other apps than their own camera, so in AUTO, the default, nothing happened. CameraCtrl now watches AUTO too: when autofocus sits at the near end of the lens AUTO is using (the phone says which one) and the picture stays unsharp for about a second, it opens the lens that can focus closer. If the phone doesn't let apps open that lens, or doesn't list its separate lenses at all, CameraCtrl instead zooms AUTO out to its smallest zoom ratio (for example 0.6×), which makes the phone use its widest lens. When the subject is far enough again it goes back to AUTO at the zoom you had. A lens that fails to open within 4 seconds isn't tried again until the app restarts (AUTO zooms out instead).
- **Lenses that don't report focus in real units are no longer skipped.** Before, close-up switching only compared lenses whose focus distances are calibrated, and many phones report them as uncalibrated, so no lens was ever chosen. Where both lenses report real diopters CameraCtrl still picks the lens that focuses clearly closest; otherwise it now picks the widest lens with autofocus that is clearly wider than the one in use (phones put their close-up focus on the ultrawide). Fixed-focus lenses are never picked.
- **"Too close" no longer depends on calibrated units either.** CameraCtrl compares the focus distance with the lens's own closest focus (the same units), and counts 90 % of the way there as the near end (it was 97 %, which some phones never report). If the phone reports no focus distance at all (or only 0), CameraCtrl goes by the autofocus state alone and waits longer: about 3 seconds unsharp, ending in a failed focus or after two failed focus scans. In that case it can't tell when the subject is far again, so it goes back only when you tap the MACRO pill.
- **Less flipping between lenses.** After every switch CameraCtrl waits at least 2 seconds before deciding again. Going back needs a sharp picture well inside what the first lens can focus, for 1.5 seconds (with real units: closer than 80 % of the first lens's closest focus; otherwise below 40 % of the close-up lens's own range). Each time it switches again within 10 seconds of going back, the way back gets twice as strict (up to three times).

### Added

- **MACRO pill in the viewfinder.** While CameraCtrl uses a close-up lens (or has zoomed AUTO out for a close-up), a violet **MACRO** pill shows at the top of the viewfinder. Tapping it goes back straight away and pauses automatic switching until the subject has moved away (sharp and away from the near end for 1.5 seconds), or until you change lens, mode or front/back camera. Pinching to zoom while AUTO is zoomed out for a close-up hands the zoom back to you.
- **Close-up switching on the camera modes page.** Every lens now has a "Close-up switching" row: for AUTO, which lens it switches to and/or which zoom it falls back to; for each separate lens, whether it can be used (compared by closest focus, or by lens width because focus isn't in real units), or why not (fixed focus, didn't open when CameraCtrl tried it), and which lens it would switch to from there. If close-ups still don't switch on your phone, a screenshot of this page shows why.

### Changed

- Close-up switching still doesn't run while recording, in Interval mode or with manual focus, and it leaves a lens alone that you picked yourself by tapping it in the lens row (tap AUTO to turn it back on). **Settings > Photo > Switch lens for close-ups** is still on by default; its description now mentions AUTO.

## v0.5.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The English settings-import dialog shows its line breaks again.** The text that lists which settings an import changes ran together on one line in English, because its line breaks were written as real new lines, which Android collapses into spaces. Dutch, French and German were already right. Not run on a phone.
- **Dutch: two labels were still in English.** The MAX RES switch on the camera screen now reads "MAX. RES." and the badge line at the bottom of the You screen reads "Google-vrij · Zonder telemetrie · arm64", as the French and German versions already did.

## v0.5.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Added

- **CameraCtrl in French and German, following the phone's language.** Every screen, setting and message now also has a French translation (polite "vous", as Android itself uses) and a German one (informal "du", as modern Android apps use). Android picks French or German when your phone is set to that language; otherwise CameraCtrl stays in English, or Dutch as before. CameraCtrl now also tells Android which languages it has (English, Dutch, French, German), so you can choose one for CameraCtrl alone in Android's per-app language setting (Settings > System > Languages > App languages). Technical names and units (RAW, JPEG, HEVC, ISO, fps…) and the app name stay as they are.

## v0.4.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Added

- **Flash for photos.** In Photo mode a flash button next to the torch cycles **off**, **automatic** and **on** (shown only on lenses with a flash; automatic only where the camera offers it). With automatic exposure CameraCtrl first lets the camera measure with a pre-flash (Android's precapture sequence; it never waits more than 3 seconds) and then takes the photo; with manual ISO and shutter speed, "on" fires the flash once in the photo. The torch still works as before and wins over the flash while it is on. The choice is remembered.
- **Volume keys take photos.** While the viewfinder is open, either volume key takes a photo (or night photo, or starts and stops a video, or starts an interval run), like the shutter button. Holding the key down takes one photo, not a burst. In Scan mode, outside the viewfinder and with **Settings > Photo > Volume keys take photos** off, the keys change the volume as usual. On by default.
- **Video: frame rate, stabilisation and 10-bit HDR.** **Settings > Video** now has **Frame rate** (24, 30 or 60 fps), **Stabilisation** (on by default) and **10-bit HDR video** (off by default). Each is used only where the lens reports it: a frame rate only when auto exposure can hold exactly that rate and the lens can record the chosen resolution that fast (otherwise 30 fps), stabilisation through the lens's optical and the camera's electronic stabilisation where offered, and HDR as HLG with HEVC Main10 (not with H.264) where the lens offers 10-bit HLG output. If the phone says it can't combine HDR with the other outputs, the video is recorded in normal 8-bit instead of failing. Electronic stabilisation is left off with HDR at 4K, a combination known to crash some phones' camera service (optical stabilisation stays on). A line under the viewfinder shows what the video really uses (for example "60 fps · HDR HLG · STAB"). The bit rate grows with the frame rate.
- **Histogram, focus peaking and a level.** New **Settings > Viewfinder** group, all off by default. The **histogram** shows the brightness of the picture at the top left, with a violet edge when part of it is pure black or pure white. **Focus peaking** marks the sharpest edges in violet while you focus by hand (Pro > Focus). Both are worked out a few times a second from a small copy of the viewfinder picture on the phone, so they need no extra camera stream and every lens and format keeps working as before. The **level** draws a horizon line that stays level with the world and turns violet when the phone is straight (within 1°), from the phone's motion sensor (no permission needed), only while it's on and the viewfinder is open.
- **Exposure bracketing.** The new **BKT** chip in Photo mode (on lenses with manual exposure) cycles off, 3 photos ±1 EV, 3 photos ±2 EV and 5 photos ±1 EV. One press takes the series from the current exposure (what auto exposure chose, or your manual ISO and shutter speed): the shutter speed changes first, and ISO takes over beyond a quarter second or the lens's limits. Each photo is saved like a normal one (JPEG and/or RAW as set), with _EV0, _EV-1, _EV+1… in the file name. The flash isn't used for brackets.
- **Zero shutter lag and Ultra HDR photos.** **Settings > Photo > Zero shutter lag** (on by default) lets the camera save the moment you pressed, on lenses that accept Android's zero-shutter-lag request; it isn't used with the flash, manual exposure, bracketing or maximum resolution. **Ultra HDR photos** (off by default) saves JPEGs with an HDR gain map (Android's JPEG_R format) on lenses that offer it, in the normal resolution; screens without HDR show them as normal JPEGs. If the phone says the lens can't combine Ultra HDR with RAW or the preview, CameraCtrl saves plain JPEG instead of failing. The status line shows "ULTRA HDR" when it's in use.
- **Automatic lens switching for close-ups.** On a single lens (not AUTO, where the phone already does this), when autofocus sits at the lens's closest distance for a second without getting sharp, CameraCtrl switches to the lens of the same side that focuses clearly closest, and back when the subject is far enough again for the first lens. It decides only from what your phone reports: each lens's minimum focus distance and the preview's focus distance and autofocus state. Lenses that don't report focus in real units are never compared (the camera modes page now says which). Not while recording or in interval runs, and not with manual focus. Tapping a lens yourself stops it. **Settings > Photo > Switch lens for close-ups**, on by default.
- **Taking a photo for other apps.** CameraCtrl now answers other apps' "take a photo" request (IMAGE_CAPTURE). It opens in Photo mode for one JPEG, shows it with **Use photo** and **Retake**, and hands it to that app: written to the place the app gave (only a content address it granted, never a file path or one of CameraCtrl's own), or as a small picture in the reply. The photo isn't saved in your library. The app lock applies as usual.
- **The lock-screen camera.** CameraCtrl can now be the camera you open from the lock screen (for example with a double press of the power key, if your phone uses that for the camera) without unlocking. It shows only the viewfinder with Photo, Night and Video and the photos taken during that visit; the You page, Settings, the camera modes page, QR scanning, interval shooting and older photos aren't there, a photo opens in your gallery only after you unlock, and the window closes when the screen turns off. It has no app lock because it shows nothing from before. If an interval run is going, it only says so.
- **Settings export and import.** **Settings > Settings file** saves your photo, viewfinder, video, night and interval settings to a JSON file you choose, and imports one again. Before an import CameraCtrl lists exactly which settings it will change and asks first. The app lock, Lock again, Hide in screenshots and Hide in recent apps are never in the file, so an import can't turn them off.
- **The camera modes page shows more:** the frame rates, 10-bit HLG and stabilisation each lens offers, a "Photo extras" row (flash, Ultra HDR size, zero shutter lag), and whether a lens reports focus distances in real units.

- **Dutch.** CameraCtrl now has a complete Dutch (Belgian Dutch, informal "je") translation of every screen, setting and message, including everything above. Android picks it when your phone's language is Dutch; otherwise CameraCtrl stays in English. There's no language setting in the app. Technical names and units (RAW, JPEG, HEVC, ISO, fps…) and the app name stay as they are.

### Permissions

- No new permissions. The lock-screen camera and the photo for other apps are a second, separate screen (not in recent apps) registered for Android's standard camera requests.

## v0.3.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It is the first release built with the new build tools (Android Gradle Plugin 9, stricter code shrinking), so update over your installed version and check that your data and settings are still there.

### Faster and smoother

- **The camera is opened once at start, not twice.** CameraCtrl's settings are read from storage a moment after the app starts; until then the app works with the defaults (RAW + JPEG, HEVC, quality 95, maximum resolution off). If your settings differ from those and the viewfinder was ready first, the camera was opened with the defaults, closed, and opened again with your settings. The viewfinder now waits for the saved settings before it opens the camera the first time, so it's opened once with the right setup. The wait is normally a few milliseconds. It can't keep the camera closed: if reading the settings fails the defaults are used as before, and if storage hasn't answered after 2 seconds the camera is opened with what there is (and, as before, once more if the saved settings then turn out to be different). Coming back to the viewfinder later, switching lens or mode and changing a setting work exactly as before.

### Security

- **The signing key is no longer available to the build.** Nothing in the app changed. Until now the release key and its passwords were present in the same GitHub Actions job that runs Gradle, so any build plugin or library could in principle have read them. The build job now has no secrets at all and produces an unsigned APK. A separate job, which checks out no code and runs no Gradle, signs it with `apksigner`, and then refuses to hand it on unless it is signed by exactly the certificate published in SECURITY.md and README.md and its contents are identical to what the build job made. Releases are signed with the same key and the same signature scheme (v2) as before, so updates install as usual. The release job itself has not run with the new workflow yet; the next version will be the first.
- **The build checks that the published fingerprint and the enforced one are the same.** If `build.yml`, SECURITY.md and README.md ever disagree about the signing certificate, the build fails.

### Project

- **Builds no longer use a saved Gradle cache.** Other Ctrl apps had builds fail with "Dependency verification failed ... from repository Gradle Central Plugin Repository", and keep failing until the caches were deleted by hand. The cause (found on DateCtrl): with a restored cache Gradle still fetches the plugin files from Maven Central on every build; when Maven Central can't be reached for a moment, Gradle takes the Kotlin plugin "marker" file from the Gradle plugin portal instead, the portal serves a different file under the same name, verification rightly refuses it, and the failed run then saved that state as the cache for every later run. Now every build and the weekly code scan start from a clean Gradle home, and the plugin portal is no longer a plugin source at all (`settings.gradle.kts`): everything the build needs is on Maven Central and Google's Maven. Dependency verification itself is unchanged and as strict as before. Builds take a little longer.

### Changed

- **Newer build tools and libraries; nothing changes in how CameraCtrl looks or works.** CameraCtrl is now built with the current stable toolchain: Android Gradle Plugin 8.11.1 → 9.5.1, Gradle 8.14.3 → 9.9.2, Kotlin 2.2.0 → 2.4.21 (with its Compose and serialization compiler plugins) and Compose BOM 2025.07.00 → 2026.09.00 (Compose 1.12.1, Material 3 1.4.0). The libraries move to the versions the newest Ctrl apps use: AndroidX Activity 1.10.1 → 1.13.0, Core 1.16.0 → 1.18.0, Lifecycle 2.9.1 → 2.10.0, Navigation 2.9.1 → 2.9.8, DataStore 1.1.7 → 1.3.0, kotlinx.serialization 1.9.0 → 1.13.0 and kotlinx.coroutines 1.10.2 → 1.11.0. No library was added, and the app is still Google-free and offline (CI checks both).
- **Compiled against the Android 17 SDK.** Compose 1.12 needs `compileSdk` 37, so that goes from 36 to 37. The Android versions CameraCtrl runs on and targets are unchanged (`minSdk` 35, `targetSdk` 36), so Android treats the app exactly as before.
- **The app is shrunk by a newer R8.** Android Gradle Plugin 9 compiles Kotlin itself (the separate Kotlin Android plugin is gone from the build files) and brings the R8 version that understands Kotlin 2.4; the release APK is about 5% larger (3.13 MB → 3.30 MB). CameraCtrl's own keep rules are unchanged. The new R8 shrinks differently from the old one (stricter keep rules, resources removed together with unused code, classes repackaged), so the release build needs a run on a phone before the next version is published.
- The checksums Gradle verifies every download against (`gradle/verification-metadata.xml`) were regenerated on CI for the new versions. Built and checked by CI only; not yet run on a phone.

## v0.2.2 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Privacy

- **Unfinished night shots and timelapses no longer stay behind in the cache.** A night shot and a timelapse are put together in a temporary file inside CameraCtrl's private cache, which is deleted as soon as the finished photo or video is in your library. If the app was closed or stopped by Android in the middle of that, the half-finished file stayed there until Android happened to clear the cache; a timelapse can be large. CameraCtrl now deletes these leftovers each time it starts, in the background. Only files from before that start are removed, so a shot you begin right after opening the app is never touched, and nothing in your library changes.

## v0.2.1 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Faster and smoother

- **The app's first frame no longer waits for the lens list.** CameraCtrl asks Android about every camera and every physical lens when the viewfinder opens. That used to happen on the main thread before anything was drawn; it now runs in the background while the screen is black, and the viewfinder (or the "no camera" message) appears as soon as the list is in. The camera is still opened only once the list is known, exactly as before.
- **The first shutter sound isn't late any more.** The shutter click and the two video sounds are loaded when the camera starts instead of at the first photo or recording. Nothing plays unless the shutter sound is on.
- **Scan mode uses less memory and battery.** Reading QR codes and barcodes used to set aside a new buffer of up to 1.5 MB for every frame it checked; it now reuses one. What's scanned and how fast a code is found are unchanged.

## v0.2.0 (2026-11-13)

Three new modes in the row at the bottom of the viewfinder: Night, Interval and Scan.

### New

- **Night mode.** CameraCtrl takes a quick burst of photos at the same exposure, lines them up and merges them into one JPEG with much less noise. Choose **Handheld** (6 frames, short exposures) or **Tripod** (8 longer frames at a lower ISO). It's a multi-frame merge, not one long exposure: the viewfinder says so, shows each frame as it's taken, and the photo's EXIF "Software" field says how many frames were merged. Parts that moved between frames are taken from the first frame, so they don't leave ghosts. RAW isn't saved in night mode; it stays in Photo mode.
- **Interval shooting and timelapses.** Take a photo every 1 second to 10 minutes, for 50 to 600 shots, 10 minutes to 4 hours, or until you stop. Keep every shot as a JPEG photo, or let CameraCtrl make a timelapse video from them (30 frames per second, HEVC or H.264, 4K or 1080p as set for video), built on the phone as the run goes. The run goes on with the screen dimmed or off: tap **Dim screen** to turn the screen black, and the camera keeps working in a foreground service with a Stop button in its notification. Shots that can't keep up with a short interval are skipped rather than taken in a hurry.
- **QR code and barcode scanner.** Point the camera at a QR code, Data Matrix, Aztec, PDF417 or a common barcode (EAN, UPC, Code 128, Code 39 and others). CameraCtrl shows what it says, with **Copy** and **Share**. A link is shown in full and only opens in your browser when you tap **Open link**; other kinds of links (apps, files) are only shown as text. A Wi-Fi code shows the network and password, offers Android's own add-network screen (CameraCtrl needs no Wi-Fi permission for that) and **Copy password**.

### Privacy

- Still no internet and no location permission. Night merges, timelapse videos and code scanning all happen on the phone.
- New install-time permissions, only used while an interval run you started is going: run a foreground service of the camera type. Without a run, nothing runs in the background and the camera closes when you leave the app.

## v0.1.1 (2026-11-13)

A small security and housekeeping update. Nothing changes in how you take photos or videos.

### Security

- **Release builds drop debug logging** from CameraCtrl and its libraries, so nothing they would log ends up in the phone's log.
- **The build tool download is checked:** the Gradle version used to build CameraCtrl is verified against its published SHA-256 checksum.

### Privacy

- Checked again: photos (JPEG and DNG) and videos never get a location. CameraCtrl has no location permission and writes no GPS data, so there's nothing to remove.

### Fixed

- A temporary file used to prepare video recording is now always deleted, even when preparing fails.

## v0.1.0 (2026-11-12)

The first release of CameraCtrl: a private, offline camera that saves the sensor's RAW data.

### New

- **RAW (DNG) on every lens that has it**, alongside or instead of JPEG.
- **Every RAW profile detected on your phone:** RAW16, RAW12 and RAW10 are saved as DNG; RAW_PRIVATE is listed when a lens offers it.
- **Maximum resolution mode** on lenses where Android offers it, for the sensor's full pixel count.
- **All lenses:** the AUTO multi-camera with pinch zoom, and every physical lens the phone lets apps use.
- **Camera modes page** listing what each lens offers: sensor, RAW profiles and sizes, maximum resolution, JPEG and video sizes, 10-bit HDR, manual ranges and Camera2 level.
- **Pro controls:** manual ISO, shutter speed, focus, white balance and exposure compensation.
- **Tap to focus**, grid, self-timer and torch.
- **Video** in 4K or 1080p, HEVC or H.264.
- **Privacy:** no internet or location permission, app lock, Hide in screenshots and Hide in recent apps.