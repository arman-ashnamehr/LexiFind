# ADR-002: Local-first, on-device processing

- Status: Accepted
- Date: 2026-12-06

## Context

Personal screenshots can contain sensitive learning, work, or account information. Core search must remain useful offline and the product promise excludes uploading images or OCR text.

## Decision

Store derived index/OCR locally and perform discovery, OCR, and core search on-device. Never upload personal images or OCR content. Any proposal for cloud processing requires explicit owner approval and a revised decision.

## Consequences

The app avoids server dependency and keeps data under device ownership, but must manage local storage, model availability, device performance, backup exposure, and recovery. Semantic/model choices must satisfy offline and licensing constraints.

## Alternatives considered

Server OCR/search could simplify fleet-wide compute and model updates but violates privacy and offline constraints. Hybrid cloud is excluded absent explicit approval.
