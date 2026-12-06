# Milestone 9 — Production Readiness

**Status:** Not started. Depends on implemented features in Milestones 1–8.

## Objective

Prepare a reliable, accessible, privacy-reviewed release candidate and support maintenance.

## Sub-milestones

1. Accessibility, localization, device/performance, battery, and storage audit.
2. Privacy/security review: permissions, backup/data extraction, exported components, logs, dependency/network audit.
3. Release build, signing guidance, migration/upgrade and recovery checks.
4. User-facing help for access, indexing status, failures, clear-index, and known limitations.
5. Final acceptance review and release checklist; publishing is separate and requires explicit approval.

## Acceptance criteria

- Critical user flows meet accessibility and supported-device requirements.
- No image/OCR content appears in logs, telemetry, or network traffic.
- Permission, backup, and derived-data retention behavior is documented and verified.
- Release build and database upgrade path are tested; signing secrets remain outside repository.
- Indexing recovery, offline search, privacy controls, and known limitations are clearly presented.
- Owner accepts release checklist; no publishing without explicit approval.
