# Milestone 3 — Local Database

**Status:** Not started. Depends on Milestone 1; identity informed by Milestone 2.

## Objective

Persist minimal, migratable local index state and OCR document model using Room.

## Sub-milestones

1. Finalize entities, stable identity, privacy/retention, and migration policy.
2. Add Room database, DAOs, constraints, and transactional repository implementation.
3. Add schema export and migration tests; provide index clear/reset operation for derived rows.

## Acceptance criteria

- Unique media identity and image-to-OCR relationship are enforced.
- Derived data is app-local; original bytes are not copied into the database.
- State invariants in DATA_MODEL are enforced or covered by tests.
- DAO flows/queries are bounded where needed and support incremental upsert.
- Migrations are explicit and tested; no destructive fallback migration.
- Clear-index removes only LexiFind-derived records.
