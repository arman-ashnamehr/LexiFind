# Privacy, media access, and security

## Data handling promises

- Original images remain in shared/device storage and are read only.
- OCR, normalized text, metadata, and search index remain in app-local storage.
- No account, sync, analytics, telemetry, or network transfer of personal images/OCR is part of the MVP.
- Avoid content-bearing logs, crash messages, notifications, clipboard use, and exported diagnostics.
- App uninstall removes app-private derived data; it does not remove gallery media.
- Clear-index deletes LexiFind's derived records, never originals.

## Media selection and permission design

The choice depends on intent: Photo Picker grants access to selected images without broad library permission; indexing thousands of images automatically may require a custom MediaStore experience and broader permission. Validate UX before implementation. Request access in context, explain why, and offer useful limited-access behavior.

| Android version | Relevant behavior / implementation concern |
|---|---|
| Android 13 (API 33)+ | READ_MEDIA_IMAGES is used for image library access instead of legacy broad external storage permission. |
| Android 14 (API 34)+ when targeting API 34+ | Users may grant selected photo access. A custom gallery must handle READ_MEDIA_VISUAL_USER_SELECTED, partial vs full access, reselection, and access changes. |
| Android 12L (API 32) and lower | READ_EXTERNAL_STORAGE may be needed for broad image reads, with max SDK scoped in manifest. Validate behavior for actual target/min SDK. |
| All supported versions | Prefer Photo Picker for explicit one-off selection when suitable. Recheck permission on resume and handle revocation/missing URI. |

This matrix is a design aid, not a final manifest. Permission behavior varies with OS, target SDK, and access mode. Verify current guidance during Milestone 2.

## Local data security

Keep Room database in app-private storage and use platform sandboxing. Do not add custom encryption unless a threat model justifies key lifecycle and recovery complexity; document any future decision. Minimize retained fields and derived text. Do not request network permission for core features unless a reviewed feature requires it. Any remote capability requires explicit owner approval and a revised privacy ADR.

## Lifecycle and user control

Show access state (none/selected/all as applicable), indexed count, pending/failed count, and a path to grant/reselect or clear the derived index. If access is narrowed, do not delete unseen records until the app can distinguish inaccessible from removed items. No hidden background scan before consent.

## Threat and failure considerations

Treat provider metadata and image bytes as untrusted input; guard decode dimensions and malformed files. Restrict exported components, avoid leaking URI grants, validate imported URIs, and avoid content in logs. Review backup/data extraction policy before release because OCR text is sensitive derived data. No cloud processing is permitted without explicit approval.
