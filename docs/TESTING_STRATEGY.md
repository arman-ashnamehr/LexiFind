# Testing strategy

## Test layers

- Pure JVM unit tests: text normalization, query parsing, ranking, state transitions, version comparison, retry classification, and use-case behavior with fakes.
- Room instrumentation tests: DAO semantics, uniqueness, transactional replacement, full-text/token behavior, and migrations from every released schema.
- MediaStore/device tests: API-level permission branches, full/partial/denied/revoked access, paging, changing/deleted media, and URI failures. Use synthetic fixture images only.
- OCR adapter tests: known local synthetic fixtures, empty/low-quality input, unsupported input, cancellation, and resource release; do not upload fixtures or results.
- WorkManager tests: unique work, constraints, retry, cancellation, progress, process/restart recovery assumptions, and idempotent repeated execution.
- Compose UI tests: onboarding/permission state, index progress, search empty/loading/error/results, stale image handling, accessibility labels, and clear-index.
- Manual device checks: battery/memory on representative low/mid-range devices, offline operation after OCR model readiness, permission reselection, and app restart.

## Test organization and conventions

- Place local tests under `android/app/src/test/java/com/lexifind/app/` and mirror the production package structure below it. Place Android-dependent tests under `android/app/src/androidTest/java/com/lexifind/app/` using the same package mapping.
- Name test classes after the subject with a `Test` suffix (for example, `QueryParserTest`). Give test functions behavior-focused names that describe the condition and expected result; keep setup, action, and assertion easy to distinguish.
- Keep domain model, parsing, ranking, and use-case rule tests as pure JVM tests. Avoid Android framework types such as `Context`, `Uri`, and `ContentResolver` in those tests. Depend on domain contracts and simple fakes where collaborators are needed.
- Use instrumented tests when behavior requires Android framework, a real resource/runtime environment, Room/MediaStore integration, or Compose UI. Keep those tests focused on the platform boundary rather than duplicating pure business-rule coverage.
- The existing `ExampleUnitTest` arithmetic check and `ExampleInstrumentedTest` package-name check are template smoke tests, not meaningful product coverage. Do not add placeholder tests to increase the count; replace or supplement these as real behavior is implemented.
- JUnit 4 and the existing AndroidX test, Espresso, and Compose UI test dependencies are sufficient for the current baseline. Do not add mocking or test libraries until a concrete test requires them.

## Quality datasets

Use synthetic/generated test images or owner-controlled local samples. Keep real personal sample sets outside version control and logs. Create query/expected-image judgments for exact words, phrases, OCR variation, ambiguous terms, and no-match cases. Evaluate precision at K, recall at K, and time-to-find; semantic metrics belong to Milestone 8.

## Reliability cases

Test process termination between persisted indexing steps, duplicate scheduling, modified image during OCR, removed media, permission loss, database migration, worker retry exhaustion, and user clearing derived data during queued work. Confirm retries do not duplicate rows or silently mark stale text current.

## Build verification

The Android environment and current toolchain are recorded in [TECH_STACK.md](TECH_STACK.md); use the Gradle wrapper from `android/`. Before completing a milestone, run `:app:assembleDebug`, `:app:testDebugUnitTest`, `:app:lintDebug`, and `:app:assembleRelease` in that order, then perform device/emulator checks when relevant. Run `:app:connectedDebugAndroidTest` when instrumented tests apply and a device is available. Record each task result and distinguish existing warnings from findings introduced by the milestone. Android Lint is supplied by the Android Gradle Plugin and is the current static-analysis baseline; add Detekt or Ktlint only if project-specific Kotlin rules or team needs justify them.
