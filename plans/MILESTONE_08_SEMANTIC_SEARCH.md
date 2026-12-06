# Milestone 8 — Semantic Search Evaluation

**Status:** Not started; evaluation only until evidence supports implementation. Depends on lexical search and vocabulary baseline.

## Objective

Determine whether an on-device embedding model adds enough value for conceptual queries to justify size, latency, memory, licensing, and maintenance costs. No model is preselected.

## Sub-milestones

1. Define concept-query benchmark and relevance judgments using synthetic/owner-controlled local data.
2. Survey viable on-device models, licenses, language coverage, distribution, and hardware requirements.
3. Benchmark quality, indexing/query latency, memory, app/storage size, offline availability, and incremental updates.
4. Decide: implement behind lexical fallback, defer, or reject; record ADR and privacy implications before code.

## Acceptance criteria

- Comparative evidence and reproducible evaluation method are documented.
- Model license and offline delivery are reviewed; no model is selected by assumption.
- Semantic retrieval does not upload content and retains exact lexical fallback/evidence snippets.
- Owner reviews recommendation before an implementation sub-milestone begins.
