# Building Octave on the Windows laptop

Octave is by Atlas Dev (https://github.com/ATLAS-DEV78423), a fork of SimpMusic
(maxrave-dev), GPL-3.0. The repo directory is still called `SimpMusic/` and the
app keeps its upstream identifiers (`com.maxrave.simpmusic` package, `simpmusic://`
deep-link scheme, upstream download URLs) — changing those would break OAuth
redirects, deep links, update checks, and the desktop natives downloads. Only
user-visible branding is Octave.

## Toolchain (installed here)

- Temurin JDK 21: `%USERPROFILE%\dev\jdk-21`
- Android SDK: `%USERPROFILE%\Android\Sdk` (platform-tools adb, platforms, build-tools via `sdkmanager`)
- `SimpMusic/local.properties` must contain `sdk.dir=C\:\\Users\\Stanley\\Android\\Sdk` on this machine (the Linux path also in that file only works on the Linux machine). The file is gitignored; keep both entries machine-local.

Everyday shell setup (PowerShell):

```powershell
$env:JAVA_HOME = "C:\Users\Stanley\dev\jdk-21"
$env:ANDROID_HOME = "C:\Users\Stanley\Android\Sdk"
$adb = "$env:TEMP\android-sdk-tools\platform-tools\adb.exe"  # or $env:ANDROID_HOME\platform-tools\adb.exe
```

## Build + install (debug, signed with the debug key)

```powershell
cd D:\OCTAVE\SimpMusic
.\gradlew.bat :androidApp:installDebug        # builds and installs .dev on the attached phone
# output APK: androidApp\build\outputs\apk\debug\androidApp-arm64-v8a-debug.apk
```

Copy a finished APK for others with e.g. `Copy-Item ... D:\OCTAVE\dist\Octave-<version>-debug.apk`.
Debug APKs install over the `.dev` app on any phone but are not release-signed.

## Release signing (needs the real keystore)

`build_and_sign_apk.sh` expects `./simpmusic.jks` in the repo root and the
`KEYSTORE_PASSWORD` / key env vars set. That keystore and those passwords are
not on this laptop — copy `simpmusic.jks` here and set the env vars in your
own terminal session (never commit the keystore or passwords), then run the
script's release steps, or keep producing release builds on the Linux machine
and install the result here with `adb install`.

## Test on the attached phone

```powershell
& $adb devices
& $adb shell am start -n com.maxrave.simpmusic.dev/com.maxrave.simpmusic.MainActivity
& $adb shell "screencap -p /sdcard/s.png"; & $adb pull /sdcard/s.png .\s.png
& $adb shell dumpsys media_session | Select-String "PlaybackState|metadata:"
& $adb shell "run-as com.maxrave.simpmusic.dev cat files/local_music.json"  # via PowerShell redirection, > file.json
```

Local songs: open the Local tab. With no folder chosen it offers "Scan this
device" (MediaStore, needs the music permission) — that finds the songs already
in the Music folder (e.g. `Music/Songs`). Choosing a folder via SAF still works
and takes precedence once picked.
