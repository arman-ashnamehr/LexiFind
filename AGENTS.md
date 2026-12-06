# LexiFind — Agent Instructions

## Project constraints

- Native Android app in Kotlin and Jetpack Compose; one application module initially.
- Vocabulary-focused MVP; local-first, offline-first core search, on-device OCR, incremental indexing, and non-destructive access to originals.
- Keep presentation, domain, data, image processing, and dependency injection boundaries clear; use feature-oriented packages.
- Android Studio is not installed. Until the owner confirms the development environment is ready, create documentation and project instructions only. Do not generate app code, create a Gradle project, install dependencies, or assume an SDK/emulator exists.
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

Planning and architecture documentation are in preparation. Android Studio setup is a prerequisite for Milestone 1 — Project Foundation. The owner must approve moving to each next milestone.
