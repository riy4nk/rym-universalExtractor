# Contributing

Thanks for helping improve rym-universalExtractor.

## Development setup

- JDK 17
- Gradle 9.8.1
- Android SDK Platform 36 for Android builds
- macOS with Xcode for iOS builds
- A recent Android Studio or IntelliJ IDEA with Kotlin Multiplatform support

## Build and test

Run the shared tests and assemble the Android library:

~~~shell
gradle :core:allTests :core:assemble
~~~

Compile iOS targets on macOS:

~~~shell
gradle :core:compileKotlinIosArm64 :core:compileKotlinIosSimulatorArm64
~~~

## Pull request expectations

- Keep changes focused and explain the problem being solved.
- Add tests for new behaviour and regression fixes.
- Update documentation and the changelog when public behaviour changes.
- Do not add provider integrations without documenting the source, permitted access method, and relevant terms.
- Never commit secrets, cookies, session files, private account data, or copyrighted audio.
- Preserve cancellation and avoid unbounded retries.
- Keep common code platform-neutral; isolate platform-specific code in the correct source set.

## Commit style

Use clear, conventional messages such as:

- feat(provider): add provider search adapter
- fix(core): handle missing artwork metadata
- test(provider): add pagination fixtures
- docs: explain provider contribution requirements

## Review process

A maintainer may request changes to tests, provider policy documentation, API design, or licensing notes before merging. Large provider integrations should be proposed as focused pull requests rather than bundled with unrelated refactors.
