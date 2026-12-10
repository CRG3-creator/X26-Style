# X26 Style for X85 PRO

An Android launcher-style home screen plus an iOS-inspired messaging conversation preview. This is a visual launcher/mockup; it does not replace the operating system, modify the lock screen, intercept notifications, or send SMS/iMessage.

## Target based on supplied bug report
- Android 11
- `armeabi-v7a` (32-bit ARM)
- 720 x 1612 display, 60 Hz
- 3,871,288 kB MemTotal reported by the bug report
- Model X85 PRO; manufacturer Premio

## Build
Open this folder in Android Studio (Giraffe or newer), allow Gradle sync, then choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**. The resulting APK will be under `app/build/outputs/apk/debug/`.

The project targets API 28 for broad Android 11 compatibility and uses minSdk 23. Android Gradle Plugin 8.2.2 requires a compatible JDK (17) and Android SDK platform 34.

## Install / set as Home
Install the debug APK, then choose **Settings > Apps > Default apps > Home app** and select **X26 Style**. Menu wording varies by device. To return, select the phone's original launcher in the same setting.

Messages are sample conversation previews only. No contacts, SMS permissions, call logs, or network access are requested.

## Build APK automatically with GitHub Actions
A workflow is included at `.github/workflows/build-apk.yml`. Push this project to a GitHub repository, then open **Actions > Build X26 Style APK > Run workflow**. When the run finishes, open the run's **Artifacts** section and download `X26-Style-debug-apk`. Extract `app-debug.apk` and install it on the phone. The workflow builds a debug APK; it is not a Play Store release-signed package.
