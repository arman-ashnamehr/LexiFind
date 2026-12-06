# Testing strategy

## Test layers

- Pure JVM unit tests: text normalization, query parsing, ranking, state transitions, version comparison, retry classification, and use-case behavior with fakes.
- Room instrumentation tests: DAO semantics, uniqueness, transactional replacement, full-text/token behavior, and migrations from every released schema.
- MediaStore/device tests: API-level permission branches, full/partial/denied/revoked access, paging, changing/deleted media, and URI failures. Use synthetic fixture images only.
- OCR adapter tests: known local synthetic fixtures, empty/low-quality input, unsupported input, cancellation, and resource release; do not upload fixtures or results.
- WorkManager tests: unique work, constraints, retry, cancellation, progress, process/restart recovery assumptions, and idempotent repeated execution.
- Compose UI tests: onboarding/permission state, index progress, search empty/loading/error/results, stale image handling, accessibility labels, and clear-index.
- Manual device checks: battery/memory on representative low/mid-range devices, offline operation after OCR model readiness, permission reselection, and app restart.

## Quality datasets

Use synthetic/generated test images or owner-controlled local samples. Keep real personal sample sets outside version control and logs. Create query/expected-image judgments for exact words, phrases, OCR variation, ambiguous terms, and no-match cases. Evaluate precision at K, recall at K, and time-to-find; semantic metrics belong to Milestone 8.

## Reliability cases

Test process termination between persisted indexing steps, duplicate scheduling, modified image during OCR, removed media, permission loss, database migration, worker retry exhaustion, and user clearing derived data during queued work. Confirm retries do not duplicate rows or silently mark stale text current.

## Build verification

Before implementation, no build can be claimed because Android Studio/SDK are unavailable. Once ready, record environment/toolchain versions; run relevant unit tests, Android tests, lint/static checks available in selected stack, and debug/release build checks as appropriate. Document command, result, and environment constraints per milestone.
