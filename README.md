# Courses Free — Premium Android rebuild

A fresh Android application scaffold using Kotlin, Jetpack Compose and Material 3.

## Current implementation
- Dark premium visual system with violet and mint accents.
- Arabic RTL home screen, search, category filters and course cards.
- Course details screen and bottom navigation (Home / Explore / Profile).
- Responsive native Compose layout.

## Important integration status
The supplied APK contains an embedded Glitch host in `assets/data.json`:
`https://sincere-chalk-beetle.glitch.me/`

This first UI build uses illustrative course entries only. The original APK's backend contract, actual course catalogue, authentication and WebView behavior have not yet been reconstructed. Do not treat the sample course data or the "Start learning" button as connected functionality.

## Build
Open this repository in Android Studio (JDK 17) and run the `:app` configuration. The project uses Android Gradle Plugin 8.7.3, Kotlin 2.0.21 and Compose BOM 2024.12.01.

Application ID: `com.coursesfree.app`
