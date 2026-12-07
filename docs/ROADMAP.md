# Roadmap

## Status convention

Blocked means a stated prerequisite is unavailable; Not started means ready but not begun; In progress requires active implementation; Complete requires all listed acceptance criteria. The Android project shell now exists in android/. Milestone 1 is in progress: sub-milestones 1.1 (project initialization/device validation), 1.2 (architecture/package structure), 1.3 (centralized dependencies and Hilt initialization), and 1.4 (Compose design system) are complete; the 1.5 build-workflow baseline remains. No top-level milestone is complete.

## Milestones and dependencies

| # | Milestone | Status | Depends on |
|---|---|---|---|
| 1 | [Project Foundation](../plans/MILESTONE_01_FOUNDATION.md) | In progress: 1.1–1.4 complete; 1.5 workflow baseline pending | Environment ready |
| 2 | [Gallery Access and Discovery](../plans/MILESTONE_02_GALLERY.md) | Not started | 1 |
| 3 | [Local Database](../plans/MILESTONE_03_DATABASE.md) | Not started | 1; schema informed by 2 |
| 4 | [On-device OCR](../plans/MILESTONE_04_OCR.md) | Not started | 2, 3 |
| 5 | [Durable Background Indexing](../plans/MILESTONE_05_BACKGROUND_INDEXING.md) | Not started | 2, 3, 4 |
| 6 | [Lexical Search](../plans/MILESTONE_06_SEARCH.md) | Not started | 3, 4, 5 |
| 7 | [Vocabulary Intelligence](../plans/MILESTONE_07_VOCABULARY_INTELLIGENCE.md) | Not started | 4, 6 |
| 8 | [Semantic Search Evaluation](../plans/MILESTONE_08_SEMANTIC_SEARCH.md) | Not started | 6, 7 and evaluation evidence |
| 9 | [Production Readiness](../plans/MILESTONE_09_PRODUCTION.md) | Not started | 1–8 as applicable |

Each plan has independently reviewable sub-milestones and acceptance criteria. Work on one sub-milestone at a time. The owner reviews the result before the next milestone starts. Update statuses only when evidence supports them.
