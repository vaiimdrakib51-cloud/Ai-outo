# Adsterra AI Automation Suite v1.0

An AI-powered Android marketing automation platform built with **Kotlin**, **Jetpack Compose**, **Clean Architecture + MVVM**, **Hilt**, **Firebase**, and **Gemini (Firebase AI Logic)** for managing Adsterra publisher analytics and authorized social media publishing workflows (Facebook, Pinterest, Threads).

## Key Architecture & Stack

- **Android:** Kotlin, Jetpack Compose (BOM `2026.12.00`), Material 3, Navigation Compose, Hilt (`2.61`), Room (`2.8.5`), DataStore (`1.3.0`), WorkManager (`2.12.0`), Retrofit (`3.0.0`), OkHttp (`5.5.1`)
- **Build Toolchain:** AGP `9.5.0` (Built-in Kotlin), Gradle `9.5.0`, KSP `2.3.15`, JDK 17+, Android SDK `37.1`
- **Firebase:** BOM `35.3.0` (Auth, Firestore, Cloud Functions, Cloud Messaging, Storage, App Check, Crashlytics, Remote Config, Firebase AI Logic)
- **Backend:** Firebase Cloud Functions (TypeScript + Secret Manager)

## Security & Compliance Principles

- **No hardcoded secrets:** Adsterra API tokens, Meta/Pinterest/Threads OAuth client secrets, and tokens are stored strictly server-side using Firebase Cloud Functions + Secret Manager.
- **Official APIs only:** Uses official Adsterra Publisher API, Meta Graph API, Pinterest API v5, and Threads API. No scraping, spam, or unauthorized automation.
- **Financial accuracy:** Financial data comes strictly from authenticated API responses or a clearly labeled Demo Mode.

## Local Setup

1. Clone this repository.
2. Create a Firebase project in the Firebase Console and register Android app ID `com.adsterra.automation`.
3. Download `google-services.json` and place it in `app/google-services.json` (this file is gitignored).
4. Ensure Android Studio has **JDK 17+** and **Android SDK 37 (minor level 1)** installed.
5. Sync Gradle and run `./gradlew testDebugUnitTest`.

## Build Phases

- [x] **Phase 1:** Project setup, GitHub repository layout & Gradle configuration
- [ ] **Phase 2:** Complete futuristic dark UI theme, 18 screens & Navigation
- [ ] **Phase 3:** Firebase Authentication & Firestore schema/rules
- [ ] **Phase 4:** AI Content Generator (English & Bengali)
- [ ] **Phase 5:** Adsterra Publisher API integration
- [ ] **Phase 6:** Facebook Marketing module
- [ ] **Phase 7:** Pinterest Marketing module
- [ ] **Phase 8:** Threads Marketing module
- [ ] **Phase 9:** Automation Engine & Cloud Functions scheduling
- [ ] **Phase 10:** Live Activity Console & Analytics
- [ ] **Phase 11:** Security hardening & full test suite
- [ ] **Phase 12:** Final release APK / AAB build
