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
- **Transport:** Ktor HttpClient with OkHttp on Android and Darwin on iOS.
- **Provider adapters:** independent implementations that translate one provider's API or permitted web protocol into domain models.
- **Applications:** Rymusix Android and iOS clients. UI and platform playback engines remain in the applications.

## Request flow

1. The application selects a registered provider.
2. The application checks that the provider implements the required capability interface.
3. The provider performs its request using an injected or platform-default HTTP client.
4. Provider-specific response objects are mapped into shared domain models.
5. The application receives a typed model or a documented provider error.

## Extension policy

A provider must implement only the operations it supports. For example, search support does not imply stream resolution support. The registry derives capabilities from implemented interfaces, avoiding manually declared capabilities that can become inaccurate.

## Platform boundaries

Shared code belongs in commonMain. Platform-specific HTTP engines belong in androidMain and iosMain. SwiftUI and Android UI code do not belong in this library.

## Threading and lifecycle

Register and unregister providers during application setup. After concurrent requests begin, treat the registry as read-only. Close UniversalExtractor when the owning application component is disposed; this closes its HTTP client.
