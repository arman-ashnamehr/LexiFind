# ADR-004: One Gradle application module initially

- Status: Accepted
- Date: 2026-12-06

## Context

The repository is at planning stage. The product has internal boundaries but no demonstrated build-time, ownership, or reuse need for separate modules.

## Decision

Start with one Gradle application module and enforce presentation/domain/data/image-processing/DI boundaries through package and dependency design. Add modules only when a concrete reason and migration plan exist.

## Consequences

Initial build and navigation stay simple; package discipline and tests protect boundaries. Future module extraction remains possible if build scaling, ownership, or reuse justifies it.
