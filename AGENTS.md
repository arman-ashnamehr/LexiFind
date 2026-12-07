# LexiFind — Agent Instructions

## Project constraints

- Native Android app in Kotlin and Jetpack Compose; one application module initially.
- Vocabulary-focused MVP; local-first, offline-first core search, on-device OCR, incremental indexing, and non-destructive access to originals.
- Keep presentation, domain, data, image processing, and dependency injection boundaries clear; use feature-oriented packages.
- The Android project exists under android/. Do not add features, dependencies, or structural changes beyond the milestone/sub-milestone the owner has authorized. Do not assume an emulator/device exists until verified.
- Use Android Studio's Medium Phone API 37.0 emulator as the primary device for LexiFind development and verification. Run adb devices -l first, identify and verify the emulator serial/API, then explicitly target that serial for every install, launch, inspection, or connected test. Never use the physical Redmi Note 10 for routine verification, disconnect it, or change emulator/device settings without owner approval.
- Do not upload images or OCR text, modify originals, expose image content in logs, commit secrets, or push/publish. Ask before destructive changes.

## Working agreement

1. Work on one milestone or sub-milestone at a time. Inspect the workspace first and preserve unrelated work.
2. Before significant implementation, explain the objective, plan, and architectural choices. Make small, reviewable changes.
3. Explain Android/Kotlin/Compose/Gradle/lifecycle/permission concepts as they arise without explaining basic programming concepts.
4. Add tests for important business logic and run relevant tests/builds when implementation work begins. Do not mark work complete before acceptance criteria pass.
5. Update relevant docs, `docs/ROADMAP.md`, and significant ADRs when decisions or progress change. Report changed files, verification, and incomplete work.
6. Verify current stable dependency versions and compatibility against official documentation before selecting/updating them; do not copy deprecated APIs blindly.
7. Use focused conventional commits (`feat:`, `fix:`, `refactor:`, `test:`, `docs:`, `chore:`) only when asked; do not push without explicit approval.

## Current status

The Kotlin/Compose project shell is initialized in android/ as com.lexifind.app. Milestones 1.1 through 1.5 are complete. Use the Medium Phone API 37.0 emulator as the primary test device and target its discovered ADB serial explicitly. Do not begin Milestone 2 or later until the owner approves it.
