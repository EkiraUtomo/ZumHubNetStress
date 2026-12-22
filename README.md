# ZumHubNetStress

A small Android app to test network latency.

Enter a URL and tap **Run test**. The app sends one HTTP request and shows the response time in milliseconds.

## Project structure

```
ZumHubNetStress/
├─ settings.gradle.kts
├─ build.gradle.kts
├─ gradle.properties
├─ gradle/wrapper/gradle-wrapper.properties
├─ .gitignore
├─ README.md
└─ app/
   ├─ build.gradle.kts
   ├─ proguard-rules.pro
   └─ src/main/
      ├─ AndroidManifest.xml
      ├─ java/com/zumhub/netstress/MainActivity.kt
      └─ res/values/
         ├─ strings.xml
         └─ styles.xml
```

## Build

Open the project in Android Studio, or add the Gradle wrapper scripts and run:

```
gradle wrapper
./gradlew assembleDebug
```

## Tech

- Kotlin
- Android Gradle Plugin 8.7.3
- Gradle 8.9
- minSdk 24, targetSdk 35
