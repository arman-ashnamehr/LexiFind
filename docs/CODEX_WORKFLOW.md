# Collaborative Codex workflow

## Development environment

The Android project exists under `android/`, and the verified development environment and toolchain are recorded in [TECH_STACK.md](TECH_STACK.md). Workstations can differ, so confirm Android Studio, a compatible JDK, Android SDK/platform tools, and an emulator or connected device as needed. Do not assume the current machine's SDK paths or devices are available elsewhere.

## Per milestone

1. Inspect current files, git status, environment, and applicable instructions.
2. Explain objective, Android concepts, architectural choices, risks, and alternatives.
3. Propose small sub-milestones and acceptance checks. Keep work aligned with plan and roadmap.
4. Wait for owner's approval to begin a milestone; implement one logical sub-milestone at a time.
5. Explain Kotlin/Android concepts introduced, component communication, and lifecycle/performance implications.
6. Add focused tests for important business logic and run relevant tests/builds; report commands and outcomes.
7. Review changes for privacy, permission behavior, accessibility, error recovery, and unnecessary dependencies.
8. Update technical docs, ADRs, plan status, and roadmap based on evidence.
9. Summarize files, verification, limitations, and remaining criteria. Wait for approval before next milestone.

## Change discipline

- Preserve unrelated user work; inspect before editing.
- Prefer small diffs and one-module pragmatism.
- Ask before destructive operations or changing settled product decisions.
- Verify current stable versions and official compatibility before dependency changes.
- Never expose image/OCR content in logs or external services.
- Do not commit, push, publish, or install tools unless requested/authorized.
- Use focused conventional commit messages only when asked.
