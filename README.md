# RailPlus GST HSN Finder

Android Studio project and static website using the same HTML/JS. No API key. Internet required. API: https://findmyhsn.com/developers (third party; fair use limits).

## Android APK
1. Install Android Studio with SDK 35 and JDK 17.
2. Open this project folder (settings.gradle). Sync Gradle; Android Studio can use a local Gradle 8.9 installation if needed (wrapper not included).
3. Build > Generate App Bundles or APKs > Generate APKs (debug), or run `gradle assembleDebug` using Gradle 8.9.
4. APK: app/build/outputs/apk/debug/app-debug.apk.

## Website
Run `python -m http.server 8080 --directory web` then open http://localhost:8080. Deployed as a static Vercel site (`web/` output directory) at https://hsn.railplus.in/. If you change `WEBSITE` in `web/index.html`, copy that file to `app/src/main/assets/index.html` and rebuild the APK.

## Notes
Rates are reference only; missing rates are not treated as zero. Verify conditions, compensation cess, and CBIC notifications before filing. Search terms are sent to FindMyHSN. No account or local personal data storage.

## Verification
15 mocked search scenarios passed (`node tests/test.cjs`). Live FindMyHSN API verified, Android debug APK compiled (`app/build/outputs/apk/debug/app-debug.apk`), and website deployed at https://hsn.railplus.in/.
