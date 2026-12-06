# Image discovery and indexing pipeline

## Discovery

Query image-only MediaStore collections for supported media, scoped to current user-granted access. Request paging and metadata needed for identity, freshness, and display. Use content URIs; do not copy, rename, or edit source files. Handle cursor/provider errors and media changing during enumeration.

## Per-image state machine

    Discovered -> Queued -> Processing -> Indexed
                             |-> RetryableFailure -> Queued
                             |-> Unsupported/TerminalFailure
    Indexed + changed version -> Queued (stale until replacement succeeds)
    Confirmed source deletion -> Derived records removed

Persist transitions so termination is recoverable. On startup/reconciliation, reclaim stale in-flight state after a tested timeout and requeue.

## Processing steps

1. Upsert discovered media identity and metadata idempotently.
2. Compare observed content version with indexed version; skip OCR when unchanged.
3. Schedule unique, durable work with network not required. Choose battery/storage constraints based on UX; offline core requires model availability locally.
4. Open content URI with current permission. Treat revocation, missing item, unsupported format, and transient I/O separately.
5. Decode at bounded resolution appropriate for text recognition; release bitmap/resources promptly. Avoid unbounded full-resolution loads.
6. Invoke local OCR; recognize failure/cancellation explicitly. OCR result can be empty and still successful.
7. Normalize text deterministically and persist document plus search representation transactionally, then mark indexed for that same content version.
8. Report coarse progress only (counts/status), never snippets or OCR text in diagnostics.

## Incremental changes and reconciliation

Use MediaStore change notifications or generation/version metadata where available, but do not rely on notifications as the sole correctness mechanism. Reconcile on permission changes/app start and perform a paged scan when required. Compare stable provider identity and update metadata. Process only new/modified content; periodically verify records against the currently accessible MediaStore scope. Permission-limited results are not proof of deletion.

## WorkManager reliability

Use unique work to prevent duplicate full scans and per-image duplicates. Workers are restartable and idempotent, checkpoint after each image, observe coroutine cancellation, and retry only transient failures. WorkManager can defer work according to OS constraints and does not promise exact timing. Do not run a long scan in an Activity or screen scope.

## Operational safeguards

- Bound worker concurrency and image dimensions to control memory, heat, and battery.
- Keep original media read-only.
- Do not log URI paths, filenames, OCR output, or image-derived text.
- App uninstall removes app-private Room data; shared gallery originals remain untouched.
- User clear-index and retry/rescan operations affect only derived data/work.
