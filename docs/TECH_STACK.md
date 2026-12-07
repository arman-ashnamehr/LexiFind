# Technology stack and version policy

## Intended components

| Area | Direction | Selection notes |
|---|---|---|
| Language/UI | Kotlin, Jetpack Compose | Native Android product decision. Use the Compose compiler/plugin setup documented for the selected Kotlin/Android toolchain. |
| App architecture | AndroidX lifecycle/navigation as needed, pragmatic Clean Architecture | Add only libraries used by implemented features. |
| Persistence | Room | Versioned schema and explicit migrations; no raw OCR text in logs. |
| Gallery | MediaStore and Android Photo Picker where it fits | A broad searchable library may require MediaStore access; permission strategy is a UX decision to validate. |
| OCR | Google ML Kit Text Recognition v2, Latin first | Compare bundled vs Play Services delivered model. Bundled is immediately available offline and increases app size; unbundled is smaller but model availability/download must be handled. |
| Background work | WorkManager | Persistent deferrable work, unique work, constraints, progress, and retry; not exact-time scheduling. |
| Async | Kotlin Coroutines and Flow | Structured concurrency, cancellation, observable state. |
| DI | Hilt 2.61 with KSP 2.3.10 | Hilt is initialized at the Android application and Activity boundaries; use it for real object-graph wiring as repositories and features are implemented. |
| Images | Coil | Load content URIs in Compose; avoid retaining decoded full-size bitmaps. |
| Tests | JUnit plus AndroidX/Compose/Room/WorkManager testing as needed | Prefer JVM tests for pure rules and device tests for framework behavior. |

## Version policy

The initial Android project now pins versions in android/gradle/libs.versions.toml and the Gradle wrapper. Current generated configuration: Android Gradle Plugin 9.5.3; Gradle 9.9.3; Kotlin Compose plugin 2.2.10; Compose BOM 2026.02.01; minSdk 26; compileSdk and targetSdk 37; Java source/target 11; Gradle daemon JVM criteria Java 25. The verified workstation uses Windows build 10.0.26300 (as reported by ADB), Android Studio AI-262.10968.63.2623.17128235, JDK 25.0.5.1, Android SDK platform android-37.0, Build Tools 36.0.0, Platform Tools/ADB 37.0.3, and the Android Emulator package. These are observed project/workstation values, not a recommendation to upgrade or a claim that every library is current.

Milestone 1.1 was validated on a Xiaomi Redmi Note 10, model M2101K7AG, MIUI 14 / Android 12 (API 31). Debug APK assembly, local unit test, installation, app launch, and the existing one-test instrumented suite passed. Android reported API 31; use that observed value for compatibility notes rather than the initially expected API 33.

AGP 9.0+ enables built-in Kotlin, so this project does not apply the older kotlin-android plugin; the Compose compiler plugin is still applied and aligned to Kotlin 2.2.10. Reassess this setup if AGP/Kotlin versions change.

Milestone 1.3 adds Hilt 2.61 and KSP 2.3.10 through the version catalog. Hilt provides the Android dependency-injection runtime and generated application component. KSP runs Hilt's compiler to generate the component and related code without kapt. The app applies Hilt's Gradle plugin, registers the `@HiltAndroidApp` Application, and marks Android injection entry points such as `MainActivity` with `@AndroidEntryPoint`. The Kotlin Compose compiler plugin remains aligned to the existing Kotlin 2.2.10 configuration; no `org.jetbrains.kotlin.android` plugin is applied under AGP 9 built-in Kotlin.

Compatibility was checked against official documentation on 2026-12-07: Dagger documents stable Hilt KSP support from Dagger 2.60 and KSP 2.3.9; Android's AGP 9 upgrade guidance requires Hilt 2.59.2+ and KSP 2.3.6+; KSP 2.3.10 includes an AGP 9 built-in Kotlin R-class resolution fix. These choices preserve the existing AGP, Gradle, Kotlin, Compose BOM, and Java toolchain versions.

Before changing dependencies or toolchain versions:

1. Record installed Android Studio, JDK, SDK/platform tools, and available device/emulator versions.
2. Consult official release/compatibility pages for Android Studio ↔ AGP ↔ Gradle ↔ JDK and each AndroidX/Google library.
3. Select a mutually compatible stable set, record exact versions and source/check date in the project version catalog and an ADR or this page.
4. Confirm Compose compiler/plugin compatibility, ML Kit minimum API, and WorkManager/Room requirements.
5. Recheck current stable versions when dependencies change; avoid alpha/beta unless a documented need is approved.

## Official references checked for this documentation (2026-12-06)

- [Android Studio and AGP compatibility](https://developer.android.com/build/releases/about-agp) — choose a supported pairing; compatibility policy evolves.
- [Android 14 partial photo/video access](https://developer.android.com/about/versions/14/changes/partial-photo-video-access) — selected-media access affects custom gallery behavior.
- [Android Photo Picker](https://developer.android.com/training/data-storage/shared/photopicker) — permissionless user selection where suitable.
- [ML Kit Text Recognition v2 for Android](https://developers.google.com/ml-kit/vision/text-recognition/v2/android) — integration choices and API requirements.
- [ML Kit model installation paths](https://developers.google.com/ml-kit/tips/installation-paths) — bundled versus Play Services model trade-off.
- [WorkManager](https://developer.android.com/develop/background-work/background-tasks/persistent) — persistent background work guidance.
- [Room](https://developer.android.com/training/data-storage/room) — persistence guidance.
- [Dagger Hilt Gradle setup](https://dagger.dev/hilt/gradle-setup) — Hilt Android plugin/runtime/compiler configuration.
- [Dagger KSP support](https://dagger.dev/dev-guide/ksp.html) — stable Dagger/Hilt code generation support with KSP.
- [Android AGP 9 upgrade guidance](https://developer.android.com/agents/skills/build-system/agp/agp-9-upgrade/skill) — minimum KSP and Hilt versions for AGP 9.
- [KSP 2.3.10 release](https://github.com/google/ksp/releases/tag/2.3.10) — AGP 9 built-in Kotlin R-class resolution fix.

The official Compose BOM setup page currently shows 2026.09.00 and AndroidX Core release notes list stable core-ktx 1.19.1, while this generated project uses BOM 2026.02.01 and core-ktx 1.10.1. This is not blocking: the project builds. Review these and the other older AndroidX/test-library pins as a deliberate dependency refresh before depending on them in feature work; do not update them blindly.

## Deferred technology decisions

Do not choose an embedding model, vector database, cloud service, or server backend. Milestone 8 first compares on-device models for language quality, device coverage, model size, latency, licensing, offline availability, and privacy. The basic lexical index remains independently useful.
