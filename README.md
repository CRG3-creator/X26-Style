# X26 Style for Android

An iOS-inspired home-screen launcher and Messages-style conversation preview for Android. Designed for broad compatibility, including Android 11. It is a visual launcher/mockup; it does not replace Android itself, provide real iMessage, or send SMS.

## Build the APK

The project uses Android Gradle Plugin 8.2.2, Gradle 8.2.1, JDK 17, and Android SDK 34. Minimum Android version is API 23; target API is 28.

### Automatic build (recommended)
1. Open the repository on GitHub.
2. Select **Actions**.
3. Select **Build X26 Style APK**.
4. Press **Run workflow** and confirm.
5. When the run completes successfully, open it and download the **X26-Style-debug-apk** artifact.
6. Extract `app-debug.apk` and install it on your Android phone. You may need to allow installation from your browser or file manager.

A push to the main or master branch also starts a build automatically.

### Build with Android Studio
Open the repository as a project, allow Gradle sync, then choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**. The APK is created at `app/build/outputs/apk/debug/app-debug.apk`.

## Set as your home screen
After installing, open Android **Settings > Apps > Default apps > Home app** and select **X26 Style**. The exact menu wording can vary by phone. You can switch back to your original launcher from the same menu.

The conversation area contains sample messages only. The app does not request contacts, SMS, call-log, or network permissions.
