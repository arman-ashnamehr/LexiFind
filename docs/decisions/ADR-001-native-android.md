# ADR-001: Native Android application

- Status: Accepted
- Date: 2026-12-06

## Context

LexiFind needs private, reliable access to Android media and background indexing. The owner selected Android, Kotlin, and Compose.

## Decision

Build a native Android application using Kotlin and Jetpack Compose.

## Consequences

The project can use Android lifecycle, permissions, MediaStore, Room, and WorkManager directly. The team must learn Kotlin and Android lifecycle/build behavior. Cross-platform reuse is not an initial goal; reconsider only with product evidence.

## Alternatives considered

React Native, Flutter, and web could reuse more existing skills but add a framework layer around core Android media and background work. They are not selected for the first release.
