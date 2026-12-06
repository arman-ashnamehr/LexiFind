# Milestone 2 — Gallery Access and Discovery

**Status:** Not started. Depends on Milestone 1.

## Objective

Discover image candidates safely through MediaStore and establish permission/user-access UX without changing originals.

## Sub-milestones

1. Decide broad-library indexing versus Photo Picker selection UX and document permission rationale.
2. Implement version-aware access state and consent/reselection flow for supported Android versions.
3. Implement paged image-only MediaStore discovery with stable identity, metadata, and URI handling.
4. Add access revocation, partial access, missing item, and rescan behavior.

## Acceptance criteria

- Official permission guidance is rechecked against chosen target/min SDK.
- Denied, limited/selected, full, and revoked access have clear behavior and accessible UI.
- Android 13+ image permission and Android 14+ selected-photo access are handled when applicable; older supported behavior is tested.
- Photo Picker is used for selection flows when appropriate; broad permission is justified if whole-library indexing is required.
- Discovery is paged, deduplicates provider identities, and tolerates provider/media changes.
- No source image is modified and no content-bearing logs are emitted.
- Device/emulator tests cover permission branches and URI failures; docs/roadmap updated.
