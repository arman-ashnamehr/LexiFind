# Search design

## MVP: lexical retrieval

First ship predictable offline search over OCR text. Normalize query and indexed text consistently: Unicode normalization, case folding, whitespace cleanup, and conservative punctuation handling. Preserve raw OCR for snippets. Avoid aggressive stemming or synonym expansion until tests show a benefit; vocabulary spelling is important.

Support exact token and phrase matching first. Add prefix/typo support only when quality and performance can be evaluated. Search matches should expose the recognized snippet and image context so OCR errors are visible.

## Candidate architecture

Room is the durable source. Compare Room FTS virtual tables with a normalized token table during Milestone 6. Use FTS when ranked term/phrase queries and snippets provide sufficient control; consider a token table for explicit normalization and vocabulary features. Keep an interface so repository implementation can evolve without changing use cases. Do not add a separate search engine dependency without benchmark evidence.

## Initial ranking signals

1. Exact whole-token match.
2. Exact phrase match.
3. Term coverage / BM25 or measured equivalent.
4. Match frequency with saturation so repeated OCR noise does not dominate.
5. Recency as a small configurable tie-breaker only; relevance should dominate.

Ranking must be deterministic for ties. Tune weights using a small synthetic or owner-created local evaluation set. Do not export personal screenshots/text to build evaluation datasets.

## Query examples

- Nevertheless: token/phrase match; tolerate punctuation adjacent to a token.
- Quoted phrase: phrase candidate if supported by chosen index.
- very tired: require useful coverage/rank; a definition query is still lexical in MVP.
- words related to persistence: no semantic guarantee in MVP. UI should not imply conceptual retrieval until later milestones validate it.

## Results and limits

Return image ID, score/order, snippet with match context, and display metadata. Page results and use content URIs for thumbnails. OCR misspellings, image quality, language/script support, and partial photo access constrain recall. Handle stale/missing URIs gracefully and offer reindexing where appropriate.

## Later vocabulary and semantic layers

Milestone 7 may add deterministic vocabulary-aware normalization while retaining lexical fallback. Milestone 8 evaluates on-device semantic retrieval only after defining a benchmark and comparing model size, latency, quality, licensing, device support, memory, and offline behavior. No embedding model is selected now. Semantic results must be explainable through evidence snippets and cannot replace exact lexical search.
