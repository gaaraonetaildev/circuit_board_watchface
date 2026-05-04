# Circuit Board Watch Face

Original resource-only Wear OS Watch Face Format project for Pixel Watch / Wear OS. The face uses a photoreal circuit-board texture, large digital `HH:MM` time only, and native color themes for red, blue, orange, green, and purple.

The reference image is used only for mood: black glass, glowing circuit traces, and LED-style digital time. No brand, model, logo, or copied layout is included.

## Build

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
.\gradlew.bat :watchface:assembleDebug
```

The debug APK is created at:

```text
watchface\build\outputs\apk\debug\watchface-debug.apk
```

## Release Readiness

Run the clean local validation pass before creating a Play Console upload:

```powershell
$env:JAVA_HOME='C:\Program Files\Android\Android Studio\jbr'
.\gradlew.bat :watchface:assembleDebug :watchface:lintDebug --warning-mode all
.\gradlew.bat :watchface:assembleRelease :watchface:bundleRelease --warning-mode all
```

The Play Console bundle is created at:

```text
watchface\build\outputs\bundle\release\watchface-release.aab
```

Before uploading to Google Play, replace the temporary debug release signing with a real upload keystore.

## Install

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" install -r .\watchface\build\outputs\apk\debug\watchface-debug.apk
```

## Select Watch Face

```powershell
& "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe" shell am broadcast -a com.google.android.wearable.app.DEBUG_SURFACE --es operation set-watchface --es watchFaceId com.watchfaces.circuitboard
```

If the broadcast does not switch automatically, long-press the current watch face on the device/emulator and select `Circuit Board`.
