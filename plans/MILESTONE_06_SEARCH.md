# Milestone 6 — Offline Lexical Search

**Status:** Not started. Depends on Milestones 3, 4, and 5.

## Objective

Search OCR text offline and return useful image matches with evidence snippets.

## Sub-milestones

1. Define normalization/query semantics and a small local evaluation set.
2. Compare Room FTS and token table behavior/performance; select one and add indexes.
3. Implement repository/use case, ranking, paging, and deterministic ties.
4. Build Compose search/results/empty/error/stale-media states and evaluate retrieval.

## Acceptance criteria

- Exact word and phrase search works offline over indexed text.
- Results show relevant snippet and handle stale/unavailable URI gracefully.
- Ranking is deterministic and exact evidence is favored; no semantic claim is implied.
- Queries/results are bounded/paged and responsive on a representative library fixture.
- Tests cover normalization, phrase/token behavior, ranking, no match, and pagination.
