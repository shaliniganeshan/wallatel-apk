# Wallatel: Android app (APK)

This folder is a complete Android project. The whole Wallatel app is inside it
(`app/src/main/assets/index.html`), so the APK works without any website or hosting.
Your money data stays on your phone.

What the Android app adds:
- **Real phone notifications** for every EMI, credit card due, SIP, insurance premium, emergency-fund top-up,
  money to collect from or repay to friends, expected income and salary day: 7pm the day before and 9am on the day
  (3 days early for card dues, 7 days early for insurance). They work even when the app is closed and after the phone restarts.
- **Send reminder** to a friend who owes you, straight to WhatsApp or SMS.
- **Backup** saved to your phone's Downloads folder, and **Restore** from it (Setup → Backup).

## Build the APK free on GitHub (no software to install)

1. Sign in at https://github.com on a computer.
2. Click **+ → New repository**. Name it `Wallatel-apk`, choose **Private**, and click **Create repository**.
3. Click **uploading an existing file**, then drag in **everything inside this folder**
   (`app`, `.github`, `build.gradle`, `settings.gradle`, `gradle.properties`, `README.md`) and click **Commit changes**.
   - `.github` is hidden on some computers. Windows: File Explorer → View → Show → Hidden items. Mac: Cmd + Shift + . in Finder.
   - If `.github` still doesn't upload: **Add file → Create new file**, name it `.github/workflows/build-apk.yml`,
     paste in that file's contents, and commit.
4. Open the **Actions** tab. **Build APK** runs by itself (about 3–5 minutes) and turns green.
5. Open the finished run. Under **Artifacts**, download **Wallatel-apk** and unzip it to get **app-debug.apk**.

To change the app later, edit `app/src/main/assets/index.html` and commit. A new APK is built automatically.

## Install on your phone

1. Send `app-debug.apk` to your phone (WhatsApp, email or Google Drive) and tap it → **Install**.
   If Android asks, allow **Install unknown apps** for that app.
2. If Play Protect warns about an unknown app, tap **More details → Install anyway**. This is normal for apps not from the Play Store.
3. Open **Wallatel**. Go to **Setup → Clear all and start fresh**, and enter your own accounts, salary, loans and cards.
4. On the Plan page tap **Test a reminder notification** and allow notifications when Android asks.

Some phones (Xiaomi, Oppo, Vivo, Realme, OnePlus) stop background reminders to save battery.
If reminders don't arrive: Settings → Apps → Wallatel → Battery → **No restrictions** (or allow **Autostart**).

Works on Android 10 and newer. This is a "debug" APK, fine for personal use.
The Play Store needs a signed release build and a Google Play developer account.
