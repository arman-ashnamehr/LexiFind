# Architecture

## Principles

Use pragmatic Clean Architecture inside one Gradle application module. Keep domain rules independent of Android APIs; use Android-specific adapters at boundaries. Organize code by feature and layer rather than creating many tiny modules. Do not introduce another Gradle module without a concrete build, ownership, or reuse reason.

## Proposed package layout

    com.lexifind.app
      MainActivity.kt
      core/
        common/            Shared Kotlin utilities and dispatcher abstractions
        database/          Room database setup, entities, DAOs, migrations
        designsystem/      Shared Compose theme and reusable UI
        navigation/        App navigation graph and route definitions
        permissions/       Android permission state/request integration
      data/
        local/             Local database access and persistence mapping
        media/             MediaStore queries and content URI access
        repository/        Implementations of domain repository contracts
        preferences/       Local user settings/preferences
      domain/
        model/             Framework-independent product models
        repository/        Contracts consumed by use cases/features
        usecase/           Search, discovery, and indexing rules
      processing/
        scanner/           Image discovery and reconciliation
        ocr/               On-device OCR adapter and result mapping
        indexing/          Per-image indexing coordination/state transitions
        workers/           WorkManager entry points calling domain use cases
      feature/
        home/              Home screen and its presentation state
        search/            Query/results UI and presentation state
        gallery/           Indexed image collection and scan controls
        image/             Image detail/preview UI
        vocabulary/        Vocabulary-oriented presentation and behavior
        settings/          Privacy, permissions, and index management UI
      di/                  Dependency graph wiring (Hilt application root introduced in 1.3)

This is the approved package map, not a requirement to create empty source directories. At the end of Milestone 1.2, actual code uses core/designsystem and feature/home; other packages are created when a real class or interface belongs there. Keep app/src/main/res, AndroidManifest.xml, app/src/test, and app/src/androidTest in their conventional Android locations.

## Responsibilities and dependencies

- **Presentation/features:** Compose screens and screen state render domain results and forward user actions. Features do not query Room or MediaStore or invoke OCR directly.
- **Domain:** models, repository contracts, and use cases express product rules. Domain avoids Android framework types such as Context, Uri, ContentResolver, Activity, and WorkManager classes so core behavior remains JVM-testable and platform-independent.
- **Data:** local persistence, MediaStore, and preferences adapters provide data. Repository implementations map those sources to domain models and fulfill interfaces declared in domain/repository.
- **Processing:** scanner, OCR, and indexing coordinate image work. Processing consumes media through platform adapters, applies bounded work and state transitions, and persists through domain contracts; workers are Android entry points that invoke use cases rather than owning business policy.
- **Core:** shared infrastructure used across features. Android-specific permission integration stays behind a boundary; domain receives simple permission/access values rather than Android permission APIs.
- **DI:** Hilt is initialized at the Android boundary: `di/LexiFindApplication.kt` uses `@HiltAndroidApp`, and Android components that need graph access use `@AndroidEntryPoint`. The Hilt Gradle plugin and KSP generate the application component. As real dependencies are introduced, the graph may wire data implementations to domain contracts and provide processing/use-case collaborators to features or Android workers. No repositories, use cases, Hilt modules, or application bindings are implemented yet; avoid speculative bindings. Hilt remains outside domain rules.

Dependencies point inward: feature and processing entry points call domain use cases; data and platform-processing adapters implement domain contracts. Domain depends only on Kotlin-level code. Compose, Android framework APIs, Room, MediaStore, ML Kit, WorkManager, and DI frameworks stay outside domain rules.

Feature packages group related code inside one Gradle module; they do not create independent Gradle compilation, dependency, or publication boundaries. This is similar to grouping a Next.js feature's components and logic under a folder, but Kotlin packages do not automatically define routes. Compose navigation will connect screens explicitly when navigation is introduced.

## Main data flow

User grants media access -> MediaStore discovery -> image candidate -> durable index state in Room -> WorkManager schedules unique work -> content URI decode -> on-device OCR -> normalized text and search rows -> Room transaction/checkpoint -> offline query -> ranked result IDs -> MediaStore URI loads thumbnail/full image in UI. In Milestone 1.2 the only implemented presentation flow is MainActivity -> LexiFindTheme -> HomeScreen; the indexing flow is a planned architecture, not implemented code.

MediaStore is the source of truth for original media. Room is the source of truth for LexiFind's derived index and processing checkpoints. A content URI can become unreadable or disappear; every read must handle that case.

## Lifecycle and concurrency

Compose screens are lifecycle-aware observers of state (typically Flow collected with lifecycle-aware APIs); ViewModels scope screen state to lifecycle. WorkManager persists scheduled work across process death and reboot subject to platform scheduling constraints, but it does not guarantee an exact execution time. Indexing must checkpoint per image and be safe to retry. Use bounded concurrency because OCR and bitmap decode consume memory/CPU. Do not hold Activity, View, or screen-lifecycle references in workers or repositories.

## Failure model

Represent permission unavailable, media missing, unsupported/invalid image, OCR failure, cancellation, and transient resource failure distinctly. Keep the last successful OCR until a replacement succeeds where appropriate; commit image metadata and OCR/index state atomically where practical. Retry only transient failures with bounded policy. Full reconciliation repairs missed MediaStore notifications.

## Verification

Test use cases with fake repositories/processors; DAO queries and migrations with Room tests; MediaStore permission/query behavior on device/emulator; worker scheduling/retry using WorkManager test support; and user flows with Compose UI tests. See [testing strategy](TESTING_STRATEGY.md).
