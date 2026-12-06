# Milestone 7 — Vocabulary Intelligence

**Status:** Not started. Depends on Milestones 4 and 6.

## Objective

Improve vocabulary retrieval with conservative, testable lexical features while retaining transparent exact search.

## Sub-milestones

1. Gather representative vocabulary queries and errors from synthetic/owner-controlled samples.
2. Evaluate spelling normalization, inflection/lemma, phrase handling, and optional vocabulary metadata.
3. Implement only improvements that measurably improve retrieval; expose matching evidence.
4. Re-run baseline comparisons and document unsupported queries.

## Acceptance criteria

- Every expansion rule is deterministic, local, and independently testable.
- Exact-match results remain available and expansion cannot hide direct matches.
- Quality improves on the agreed set without unacceptable false positives.
- No cloud NLP dependency or unapproved content collection is added.
- Search docs and UI describe capability honestly.
