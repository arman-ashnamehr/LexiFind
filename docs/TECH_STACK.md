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
| DI | Hilt | Add when application graph is established; keep test seams explicit. |
| Images | Coil | Load content URIs in Compose; avoid retaining decoded full-size bitmaps. |
| Tests | JUnit plus AndroidX/Compose/Room/WorkManager testing as needed | Prefer JVM tests for pure rules and device tests for framework behavior. |

## Version policy

No dependency versions, minSdk, targetSdk, compileSdk, Gradle wrapper, JDK, or Android Studio version is pinned in this planning repository. Android Studio is not installed and environment facts must not be invented. Before Milestone 1 creates the Gradle project:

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

These references are starting points, not a dependency lockfile. Revalidate at implementation time.

## Deferred technology decisions

Do not choose an embedding model, vector database, cloud service, or server backend. Milestone 8 first compares on-device models for language quality, device coverage, model size, latency, licensing, offline availability, and privacy. The basic lexical index remains independently useful.
