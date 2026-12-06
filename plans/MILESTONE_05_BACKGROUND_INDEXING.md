# Milestone 5 — Durable Background Indexing

**Status:** Not started. Depends on Milestones 2, 3, and 4.

## Objective

Coordinate incremental per-image processing with persistent WorkManager work and recovery after process death.

## Sub-milestones

1. Define durable state transitions, unique-work keys, retry classes, and stale-work recovery.
2. Schedule initial scan with paging, constraints, bounded concurrency, and coarse progress.
3. Add incremental changes/reconciliation and permission-aware deletion policy.
4. Exercise interruption, retry, duplicate scheduling, and restart scenarios.

## Acceptance criteria

- Work survives app process death/reboot subject to WorkManager constraints; no exact timing promise.
- Repeated scheduling and processing are idempotent; unchanged media is not OCR-processed again.
- Per-image checkpoints recover stale processing state and retry transient failures only.
- Limited access is never mistaken for confirmed media deletion.
- Memory/battery work is bounded and original images remain untouched.
- Worker tests cover cancellation, retry, duplicate work, and recovery.
