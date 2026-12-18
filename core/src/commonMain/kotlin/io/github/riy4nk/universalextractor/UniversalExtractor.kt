package io.github.riy4nk.universalextractor

import io.github.riy4nk.universalextractor.provider.MusicProvider
import io.github.riy4nk.universalextractor.provider.ProviderRegistry

/**
 * Main entry point for the shared extractor library.
 *
 * Platform networking stays internal so the public API remains usable from both
 * Kotlin and Swift. Provider transport contracts will be exposed independently.
 */
class UniversalExtractor(
    val providers: ProviderRegistry = ProviderRegistry(),
) {
    private val httpClient = createPlatformHttpClient()

    fun registerProvider(provider: MusicProvider) {
        providers.register(provider)
    }

    /** Closes the platform HTTP client owned by this instance. */
    fun close() {
        httpClient.close()
    }
}
