# Product brief

## Vision

LexiFind makes a user's personal Android image collection searchable as a private learning library. The first use case is locating vocabulary screenshots by a word, definition, example sentence, or related concept. Later, the library may cover programming notes, tutorials, diagrams, and other educational material.

## Problem and users

People accumulate screenshots faster than they can organize them. Gallery browsing and filename search do not answer “where did I see this word?” or “which image explained this idea?” The primary user is a learner who saves English vocabulary and educational material in images and wants to retrieve it quickly without manually sorting the gallery.

## Goals

- Find an indexed image using text recognized inside it.
- Support exact words and phrases, definition/example text, and useful lexical normalization.
- Keep originals, OCR output, and the searchable index on-device.
- Work offline after installation and indexing prerequisites are met.
- Discover new and changed images incrementally and recover work after process death or device restart.
- Make indexing status, access limitations, and failures understandable and recoverable.
- Preserve user control over media access and provide deletion of LexiFind's derived index.

## Non-goals for the MVP

- Cloud storage, account synchronization, server-side OCR, or cloud AI.
- Semantic embeddings, generative answers, or selecting an embedding model.
- Editing, moving, deleting, or annotating original media.
- General purpose document management, handwriting transcription guarantees, or perfect OCR on all image quality/languages.
- Replacing the system gallery or creating a social/sharing product.

## Functional requirements

1. Explain and request the minimum media access needed; handle denial, partial access, revocation, and settings changes.
2. Discover eligible images and retain stable MediaStore identity and metadata, not copied originals.
3. Generate on-device OCR text and track processing state and errors.
4. Persist per-image index state so retries and incremental updates are safe.
5. Search recognized text while offline and show matching image, relevant snippet, and context.
6. Open a result using a content URI and handle unavailable/revoked items gracefully.
7. Show progress and allow user-triggered retry/rescan; avoid duplicate work.
8. Remove derived records when media disappears or access no longer permits discovery, according to a documented reconciliation policy.

## Non-functional requirements

- Privacy: no image/OCR content in logs, analytics, crash reports, or network requests.
- Reliability: unique work, idempotent stages, durable checkpoints, bounded retries, and reconciliation after missed changes.
- Performance: paged results, bounded image decode/OCR concurrency, and database indexes aligned with queries.
- Battery/storage: defer bulk work appropriately, avoid reprocessing unchanged media, and expose progress.
- Maintainability: feature-oriented packages and testable business rules behind repository/processor interfaces.
- Accessibility: readable text, screen-reader labels, scalable UI, and clear permission/status states.

## MVP success measures

Measure locally and privately during development: proportion of eligible images indexed; indexing error/recovery rate; exact-term and phrase retrieval quality on a curated test set; and time to find a known screenshot. Do not collect user media or OCR remotely to measure these.

## Product decisions

Native Android, Kotlin, Compose, pragmatic Clean Architecture, local-first/on-device, offline core search, and vocabulary-first scope are fixed. See the ADRs. Semantic search remains a research decision for Milestone 8.
