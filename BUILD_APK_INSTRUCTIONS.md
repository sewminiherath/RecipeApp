# How to build and get the APK file

**The `outputs` folder and APK are created only after a successful build.** If you don't see them, the build has not completed yet or it failed.

---

## Option 1: Build from Android Studio (recommended)

### Step 1: Sync and rebuild
1. Open the project in **Android Studio**.
2. **File → Sync Project with Gradle Files** (wait until it finishes).
3. **Build → Rebuild Project** (wait until you see "BUILD SUCCESSFUL" at the bottom).

### Step 2: Build the APK
1. Menu: **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
2. Wait until the build finishes. You should see a notification: **"APK(s) generated successfully"**.
3. Click **Locate** in that notification, or open this folder in File Explorer:
   ```
   c:\Users\Sewmini\AndroidStudioProjects\ReciepeApp\app\build\outputs\apk\debug\
   ```
4. The file is **app-debug.apk**. Copy it to your phone (USB, cloud, etc.) and install.

### Release APK (for sharing / Play Store)
1. **Build → Generate Signed Bundle / APK**.
2. Choose **APK** → Next.
3. Create or choose a keystore (you need this for release).
4. Build **release**.
5. The APK will be in:
   ```
   c:\Users\Sewmini\AndroidStudioProjects\ReciepeApp\app\build\outputs\apk\release\app-release.apk
   ```

## Option 2: Build from command line (if Java is installed)

Open **Command Prompt** or **PowerShell** in the project folder and run:

```bat
gradlew assembleDebug
```

Then find the APK at:
**app\build\outputs\apk\debug\app-debug.apk**

---

## Installing the APK on your phone

1. Copy **app-debug.apk** to your phone (USB, email, Google Drive, etc.).
2. On the phone, open the APK file and allow "Install from unknown sources" if asked.
3. Tap **Install**.

---

## Troubleshooting: "No APK in outputs"

- **The folder is created only after a successful build.** If `app\build\outputs\apk\debug\` doesn't exist, the build hasn't run successfully yet.

**Do this:**
1. In Android Studio, open **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
2. Watch the **Build** tool window at the bottom. Wait until it finishes.
3. If you see **BUILD SUCCESSFUL** → the APK is at `app\build\outputs\apk\debug\app-debug.apk`. Use the **Locate** link in the notification.
4. If you see **BUILD FAILED** → look at the red error lines in the Build window. Fix those errors (e.g. missing dependency, compile error), then run **Build APK(s)** again.
5. You can also try **Build → Clean Project**, then **Build → Rebuild Project**, then **Build → Build APK(s)**.
