# Milestone 1 — Project Foundation

**Status:** Blocked — Android Studio is not installed. Do not generate app code before owner confirms the environment is ready.

## Objective

Create a minimal, buildable single-module Kotlin/Compose app foundation with verified compatible toolchain, package boundaries, DI base, and build guidance. Avoid gallery/OCR features here.

## Prerequisite

Prepare Android Studio, JDK, Android SDK/platform tools, and an emulator or connected device; capture actual versions. Owner confirms readiness. No versions are assumed here.

## Sub-milestones

1. **Environment and version decision:** inspect toolchain; verify official stable compatibility; record SDK/version choices and rationale.
2. **Minimal project shell:** create one app module, Kotlin/Compose entry point, application ID/package, theme, and minimal launch screen.
3. **Architecture and DI skeleton:** create only justified packages and Hilt setup; establish test seams without empty speculative layers.
4. **Build and workflow baseline:** configure required tests/lint/build tasks, ignore local artifacts/secrets, and document repeatable commands.

Each sub-milestone is separately reviewed and tested before continuing.

## Acceptance criteria

- Environment versions are recorded and compatible according to official sources.
- Project opens and syncs in selected Android Studio; debug build and launch succeed on emulator/device.
- Exactly one application module exists; no gallery/OCR/database feature implementation is premature.
- Compose renders a minimal launch screen; app has no unnecessary permissions or network behavior.
- Dependency graph and package boundaries are documented; Hilt works if included.
- Baseline unit test runs; relevant lint/build checks pass.
- .gitignore excludes generated/local/signing artifacts; no secrets are committed.
- README, TECH_STACK, and ROADMAP reflect actual foundation and environment.
