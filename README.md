# rym-universalExtractor

[![Build](https://github.com/riy4nk/rym-universalExtractor/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/riy4nk/rym-universalExtractor/actions/workflows/ci.yml)
[![License: GPL-3.0](https://img.shields.io/badge/License-GPL--3.0-blue.svg)](LICENSE)
[![Kotlin Multiplatform](https://img.shields.io/badge/Kotlin-Multiplatform-7F52FF.svg)](https://kotlinlang.org/multiplatform/)

A community-oriented, provider-based music metadata and playback-resolution library for Android and iOS, built with Kotlin Multiplatform.

> **Project status: early development.** The shared core, provider contracts, platform HTTP engines, and initial tests are being established. No music provider adapter is shipped yet, so this repository is not a ready-to-use music catalogue or playback source today.

## What this project is

rym-universalExtractor is a reusable library for Rymusix and other clients. It keeps provider-specific integration code behind a stable API, while sharing models, request handling, and orchestration across Android and iOS.

- **One shared core:** Kotlin Multiplatform common code.
- **Native targets:** Android library (AAR) and iOS frameworks.
- **Provider architecture:** implement only the capabilities a provider genuinely supports.
- **Platform networking:** providers use a neutral HttpTransport API backed by OkHttp on Android and Darwin on iOS.
- **Community workflow:** documented contribution rules, issue templates, dependency automation, and CI.

## Architecture

~~~text
Android app (Kotlin) ─┐
                      ├── rym-universalExtractor
iOS app (Swift) ──────┘       │
                              ├── Shared models and provider API
                              ├── Capability-based provider registry
                              ├── HttpTransport contract
                              └── Provider adapters (to be added)
                                      ├── Search
                                      ├── Track / album / artist metadata
                                      ├── Playlist metadata
                                      └── Permitted stream resolution
~~~

The common API does not assume that every provider supports every feature. A provider advertises functionality by implementing the corresponding interface.

## Current foundation

| Area | Status |
|---|---|
| Kotlin Multiplatform core | Scaffolded |
| Android target | Configured |
| iOS device and simulator targets | Configured |
| Shared metadata models | Initial implementation |
| Provider contracts and registry | Initial implementation |
| Platform-neutral HTTP transport API | Initial implementation |
| Android OkHttp engine | Configured |
| iOS Darwin engine | Configured |
| Gradle Wrapper | Added (9.8.1) |
| Community docs and issue templates | Added |
| Automated build workflow | Added; build validation in progress |
| Real provider adapters | Not implemented yet |
| Published Maven / XCFramework release | Not published |

## Quick start

The project uses Gradle 9.8.1, JDK 17, Kotlin 2.5.0, and Android Gradle Plugin 9.4.1.

Open the repository in a recent Android Studio or IntelliJ IDEA with the Kotlin Multiplatform plugin. For command-line builds, install JDK 17 and Android SDK Platform 36.

Run the shared tests and build the Android library:

~~~shell
./gradlew :core:allTests :core:assemble
~~~

Build the iOS device and simulator frameworks (requires macOS and Xcode):

~~~shell
./gradlew :core:linkReleaseFrameworkIosArm64
./gradlew :core:linkReleaseFrameworkIosSimulatorArm64
~~~

## Provider integration example

A provider implements only the operations its source actually supports. The application supplies the shared transport:

~~~kotlin
val extractor = UniversalExtractor()
extractor.registerProvider(myMusicProvider)

val search = extractor.providers.find("my-provider") as? TrackSearchProvider
    ?: error("Provider does not support track search")

val page = search.searchTracks(
    TrackSearchRequest(query = "ambient"),
    extractor.httpTransport,
)
extractor.close()
~~~

See docs/PROVIDER_GUIDE.md before adding an integration.

## Provider and legal policy

- Prefer documented, official APIs and provider-approved playback mechanisms.
- Follow each provider's terms, access rules, rate limits, and attribution requirements.
- Do not bypass DRM, paywalls, authentication, regional controls, or other technical access restrictions.
- Do not commit cookies, tokens, private keys, account data, or captured personal information.
- A metadata API does not imply permission to extract or redistribute audio. Stream resolution is implemented only where the provider permits it.
- Keep provider adapters independent so a provider can be disabled or removed without destabilising the shared core.

## Contributing

Community contributions are welcome. Read CONTRIBUTING.md, the Code of Conduct, and the provider guide before opening a pull request. Provider requests should include a source, the intended capabilities, and evidence that the proposed access method is permitted.

## License

This project is licensed under GNU GPL v3.0. See LICENSE for the full license text.
