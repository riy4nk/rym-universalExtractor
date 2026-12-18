# Architecture

## Goals

1. Share provider-independent code between Android and iOS.
2. Keep each music source isolated behind provider contracts.
3. Make unsupported operations explicit rather than returning fabricated data.
4. Keep transport and parsing testable.
5. Respect provider terms, access controls, and content rights.

## Layers

- **Public API:** UniversalExtractor, ProviderRegistry, provider contracts, and HttpTransport.
- **Domain models:** Track, Album, Artist, Playlist, MediaRef, and StreamInfo.
- **Transport adapter:** public platform-neutral request/response types backed internally by Ktor.
- **Platform engines:** OkHttp on Android and Darwin on iOS.
- **Provider adapters:** independent implementations that translate a provider's official API or permitted integration surface into domain models.
- **Applications:** Rymusix Android and iOS clients. UI and platform playback engines remain in the applications.

## Request flow

1. The application creates UniversalExtractor and registers provider adapters.
2. The application retrieves a provider and calls one of its supported capability interfaces.
3. The application passes extractor.httpTransport into the provider operation.
4. The provider uses the neutral HttpTransport contract; the library delegates requests to the current platform engine.
5. Provider-specific response objects are mapped into shared domain models.

A real provider adapter is not included yet. Each adapter must have its own implementation, fixtures, tests, and provider-permission notes before it is described as supported.

## Extension policy

A provider must implement only the operations it supports. For example, search support does not imply stream resolution support. The registry derives capabilities from implemented interfaces, avoiding manually declared capabilities that can become inaccurate.

## Platform boundaries

Shared code belongs in commonMain. Ktor and platform-specific HTTP engines stay behind the shared transport adapter. SwiftUI and Android UI code do not belong in this library.

## Threading and lifecycle

Register providers during application setup, before concurrent requests begin. Treat the registry as read-only during concurrent requests. Close UniversalExtractor when the owning application component is disposed; this closes its internal HTTP client.
