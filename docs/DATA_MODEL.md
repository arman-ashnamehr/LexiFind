# Data model

Room stores only LexiFind-derived metadata and OCR/index data. Original image bytes stay in shared media storage and are addressed via MediaStore content URIs. Names below are conceptual; finalize types, indexes, and schema version with migration tests.

## Entities

### IndexedImage

- id: local primary key.
- mediaStoreId: provider row identifier; unique with volume identifier.
- volumeName: volume/provider scope for the media ID.
- contentUri: URI string reconstructed/stored for access; never assume it remains valid.
- displayName: optional provider metadata; avoid showing or logging outside user-facing gallery context.
- mimeType, width, height, sizeBytes, dateAdded, dateModified: discovery metadata when available.
- contentVersion: fingerprint of relevant provider metadata used to detect reprocessing need.
- indexStatus: discovered, queued, processing, indexed, retryable failure, terminal failure, or unavailable.
- lastIndexedAt, lastErrorCode: operational state; do not persist raw exception messages that may contain paths/content.
- createdAt, updatedAt.

Unique key: (volumeName, mediaStoreId). A URI alone may change; the chosen identity strategy must be tested across providers/API versions.

### OcrDocument

- imageId: primary key and FK to IndexedImage (one-to-one; cascade deletes derived row only).
- rawText: recognized text, local private data.
- normalizedText: searchable normalized form; preserve raw output for display/snippets.
- recognizerVersion, language/script, indexedAt.

Large OCR content is never copied into logs. Retention follows the image record and user clear-index action.

### OcrBlock (optional after measurement)

- id, imageId, ordinal, text, bounding box coordinates normalized to image dimensions, confidence if provided.
- Child of OcrDocument/Image; use only if snippets or geometry require it.

### SearchToken (optional indexing strategy)

- imageId, normalized token, frequency, optional position/block reference.
- Many-to-one with IndexedImage; indexes tuned to lexical query use. Room FTS can be evaluated instead of manual tokens; do not persist both without a measured need.

## Relationships and deletion

IndexedImage has zero or one OcrDocument; a document may have many blocks/tokens. When source media is confirmed deleted or user clears the index, delete only derived Room records and never touch source media. If access is temporarily denied or partial, do not interpret invisibility as confirmed deletion; reconciliation is incomplete until accessible scope is known.

## State invariants

- At most one current record per provider media identity.
- Indexed implies a successfully committed OCR document for the same observed content version, including a valid empty OCR result.
- A changed content version invalidates or marks stale prior OCR before new work; failed reprocessing must not falsely claim the new version is indexed.
- Queued/processing media can be safely retried after process death.
- OCR and tokens/FTS rows update transactionally or are rebuildable from OcrDocument.

## Query and migration notes

Index identity, status, date, token, and full-text fields based on actual queries. Use Room migrations for every released schema change, with migration tests from each supported prior schema. Do not use destructive fallback migrations for user indexes. See [search design](SEARCH_DESIGN.md).
