# Budget Tracker: Budget, Grocery, Loans and Wallets

Features: monthly budget and history, grocery trips (store, budget limit, live camera, auto-read of price tags),
shopping list, price comparison between stores, loans with due dates, savings goals, money owed between people,
wallets/e-wallets, monthly auto-add of salary and auto-deduct of bills, yearly report, PIN lock and backup.
All data stays on the device and works offline.

## A. Fastest: PWA (installable, offline)
1. `npm install` then `npm run vendor` (makes the price-tag reader work offline)
2. Upload the whole `www/` folder to any HTTPS host (Netlify, Cloudflare Pages, GitHub Pages, PythonAnywhere static files).
3. Open the link on your phone (Chrome) and tap **Add to Home screen / Install**.
Limit: a PWA cannot send reminders while the app is closed. Use option B for that.

## B. Real mobile app (Android APK / iOS) with reminders even when closed
Needs Node.js 18+, plus Android Studio (Android) or Xcode on a Mac (iOS).
```
npm install
npx cap add android        # and/or: npx cap add ios
npm run android            # copies the reader files, syncs and opens Android Studio
```
In Android Studio: Build > Build APK(s). Add these to `android/app/src/main/AndroidManifest.xml`:
```
<uses-permission android:name="android.permission.CAMERA"/>
<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/>
<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM"/>
```
Loan, debt and bill reminders are scheduled on the phone at 9:00 AM (3 days before, 1 day before and on the due date).

## Limits
- No automatic link to banks, GCash or Maya (no public API). Balances are manual.
- Auto-add and auto-deduct run when the app is opened, not in the background.
- Price-tag reading is not 100% accurate, so you always review before saving.
- Not tested on a real device yet. Test it before giving it to others.

## C. Get an APK download link without installing anything (GitHub)
1. Create a free GitHub account and a new **public** repository.
2. Upload everything in this folder (including the hidden `.github` folder) to the repository.
3. Open the **Actions** tab and wait for "Build APK" to finish (about 5 to 10 minutes).
4. Open the **Releases** section on the repository page. The APK download link is there.
