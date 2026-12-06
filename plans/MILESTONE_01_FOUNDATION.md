# Milestone 1 — Project Foundation

**Status:** In progress — sub-milestone 1.1, Android Project Initialization, is complete. Remaining architecture/DI and workflow-baseline sub-milestones are not complete.

## Objective

Create a minimal, buildable single-module Kotlin/Compose app foundation with verified compatible toolchain, package boundaries, DI base, and build guidance. Avoid gallery/OCR features here.

## Prerequisite

Android Studio, JDK, and Android SDK are now present. Record actual versions and verify an emulator or connected device before launch acceptance. Do not assume a device is available.

## Sub-milestones

1. **Environment and version decision:** inspect toolchain; verify official stable compatibility; record SDK/version choices and rationale. Complete for the current project setup.
2. **Minimal project shell / 1.1 Android Project Initialization:** one app module, Kotlin/Compose entry point, application ID/package, theme, and starter screen generated. Complete: debug APK build, JVM unit test, phone installation, launch/process check, and physical-device instrumentation test passed. The Redmi Note 10 reported MIUI 14 / Android 12 (API 31), rather than the expected Android 13. The Gradle connected-test installer was blocked by MIUI's runtime-permission grant restriction; the generated test APK was installed without grant flags and its runner passed 1 test directly.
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
