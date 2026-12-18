# Roadmap

This roadmap describes the intended sequence, not a promise that a provider is already available.

## Foundation

- [x] Create a Kotlin Multiplatform repository for Android and iOS.
- [x] Define shared music metadata models.
- [x] Define capability-based provider contracts.
- [x] Add a provider registry and platform HTTP engines.
- [x] Add initial shared tests and GitHub contribution workflow.

## Core hardening

- [ ] Add transport tests with a mock HTTP engine.
- [ ] Add typed provider errors and retry policy.
- [ ] Add caching abstractions without caching expiring playback URLs.
- [ ] Add API stability and binary compatibility checks.

## Provider integrations

- [ ] Select and audit the first provider using current documentation and terms.
- [ ] Implement metadata search and detail endpoints.
- [ ] Add provider fixtures, pagination, rate-limit handling, and regression tests.
- [ ] Add stream resolution only when explicitly permitted by the source.

## Distribution

- [ ] Publish versioned Android artifacts.
- [ ] Produce an iOS XCFramework distribution.
- [ ] Document integration from Kotlin Android and Swift iOS applications.
- [ ] Establish a release and deprecation policy.

A provider is not considered supported until its implementation and tests are merged.
