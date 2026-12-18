# Architecture

## Goals

1. Share provider-independent code between Android and iOS.
2. Keep each music source isolated behind provider contracts.
3. Make unsupported operations explicit rather than returning fabricated data.
4. Keep transport and parsing testable.
5. Respect provider terms, access controls, and content rights.

## Layers

- **Public API:** UniversalExtractor, ProviderRegistry, provider contracts.
- **Domain models:** Track, Album, Artist, Playlist, MediaRef, and StreamInfo.
- **Transport foundation:** internal Ktor HTTP client with OkHttp on Android and Darwin on iOS.
- **Provider adapters:** independent implementations that translate a provider's official API or permitted integration surface into domain models.
- **Applications:** Rymusix Android and iOS clients. UI and platform playback engines remain in the applications.

## Request flow

The current commit establishes the domain model, provider capability contracts, registry, and platform HTTP engine. It does not yet ship a public provider transport context or a real provider adapter. Those are required before provider adapters can be integrated cleanly and are tracked as core hardening work.

## Extension policy

A provider must implement only the operations it supports. For example, search support does not imply stream resolution support. The registry derives capabilities from implemented interfaces, avoiding manually declared capabilities that can become inaccurate.

## Platform boundaries

Shared code belongs in commonMain. Platform-specific HTTP engines belong in androidMain and iosMain. SwiftUI and Android UI code do not belong in this library.

## Threading and lifecycle

Register providers during application setup, before concurrent requests begin. Treat the registry as read-only during concurrent requests. Close UniversalExtractor when the owning application component is disposed; this closes its internal HTTP client.
