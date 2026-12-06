# Architecture

## Principles

Use pragmatic Clean Architecture inside one Gradle application module. Keep domain rules independent of Android APIs; use Android-specific adapters at boundaries. Organize code by feature and layer rather than creating many tiny modules. Do not introduce another Gradle module without a concrete build, ownership, or reuse reason.

## Proposed package layout

    com.lexifind
      app/                 Application, activity, navigation, app-level UI
      core/database/       Room database, entities, DAOs, migrations
      core/media/          MediaStore queries, URI and permission adapters
      core/image/          Decode/scale and OCR interfaces/adapters
      core/common/         Dispatchers, clocks, result/error primitives
      core/designsystem/   Shared Compose theme and components
      feature/onboarding/  Permission explanation and setup status
      feature/gallery/     Indexed collection and scan controls
      feature/search/      Query, ranking presentation, result details
      feature/settings/    Privacy, index management, diagnostics
      domain/model/        Framework-independent models
      domain/repository/   Repository contracts
      domain/usecase/      Indexing and search use cases
      data/repository/     Repository implementations / coordination
      worker/              WorkManager entry points and scheduling
      di/                  Hilt bindings and component setup

This is a starting map, not a mandate to create empty packages. Domain code may be grouped within features when that keeps ownership clear; avoid duplicate abstractions without a tested use case.

## Responsibilities and dependencies

- Presentation (Compose): renders state, forwards user intent, owns no OCR/database policy.
- Domain: search/indexing rules and interfaces; Kotlin types and coroutine abstractions only where useful.
- Data: coordinates Room and MediaStore, maps persistence to domain models, applies idempotent update rules.
- Image processing: opens a granted content URI, bounds decode size, invokes on-device OCR, returns structured output; never edits source media.
- Worker: durable orchestration boundary for long-running/bulk indexing. It invokes domain use cases and reports progress; it is not the business-rule owner.
- DI: Hilt bindings connect interfaces to implementations and make test substitutions possible.

Dependencies point inward: UI/worker call use cases; use cases depend on repository/processor contracts; adapters implement them. Room, MediaStore, ML Kit, WorkManager, and Compose stay outside domain rules.

## Main data flow

User grants media access -> MediaStore discovery -> image candidate -> durable index state in Room -> WorkManager schedules unique work -> content URI decode -> on-device OCR -> normalized text and search rows -> Room transaction/checkpoint -> offline query -> ranked result IDs -> MediaStore URI loads thumbnail/full image in UI.

MediaStore is the source of truth for original media. Room is the source of truth for LexiFind's derived index and processing checkpoints. A content URI can become unreadable or disappear; every read must handle that case.

## Lifecycle and concurrency

Compose screens are lifecycle-aware observers of state (typically Flow collected with lifecycle-aware APIs); ViewModels scope screen state to lifecycle. WorkManager persists scheduled work across process death and reboot subject to platform scheduling constraints, but it does not guarantee an exact execution time. Indexing must checkpoint per image and be safe to retry. Use bounded concurrency because OCR and bitmap decode consume memory/CPU. Do not hold Activity, View, or screen-lifecycle references in workers or repositories.

## Failure model

Represent permission unavailable, media missing, unsupported/invalid image, OCR failure, cancellation, and transient resource failure distinctly. Keep the last successful OCR until a replacement succeeds where appropriate; commit image metadata and OCR/index state atomically where practical. Retry only transient failures with bounded policy. Full reconciliation repairs missed MediaStore notifications.

## Verification

Test use cases with fake repositories/processors; DAO queries and migrations with Room tests; MediaStore permission/query behavior on device/emulator; worker scheduling/retry using WorkManager test support; and user flows with Compose UI tests. See [testing strategy](TESTING_STRATEGY.md).
