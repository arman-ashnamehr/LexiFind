# Milestone 4 — On-device OCR

**Status:** Not started. Depends on Milestones 2 and 3.

## Objective

Extract searchable text from accessible images using local ML Kit Text Recognition, with model availability aligned to offline requirements.

## Sub-milestones

1. Verify current ML Kit API, minimum API, and bundled/unbundled behavior; decide Latin model delivery.
2. Implement image URI/decode boundary and bounded resource handling.
3. Implement OCR adapter, text normalization, typed outcomes, and transactional persistence.
4. Validate synthetic fixtures and document supported scripts/quality limits.

## Acceptance criteria

- OCR is on-device; no image/text network transfer.
- Model availability is surfaced; offline OCR works under documented installed-model condition.
- Decode/OCR cancellation and bitmap/resource cleanup are correct.
- Empty OCR is distinct from failure; failures do not falsely mark current content indexed.
- Raw and normalized text are stored locally and never logged.
- Synthetic fixture tests cover readable, empty, poor/unsupported input and error paths.
