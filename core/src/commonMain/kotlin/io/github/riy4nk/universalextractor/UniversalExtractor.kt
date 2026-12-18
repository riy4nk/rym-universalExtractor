package io.github.riy4nk.universalextractor

import io.github.riy4nk.universalextractor.provider.MusicProvider
import io.github.riy4nk.universalextractor.provider.ProviderRegistry
import io.ktor.client.HttpClient

/**
 * Main entry point for the shared extractor library.
 *
 * The default HTTP engine is selected for the current platform. Applications may
 * inject their own HttpClient when they need custom networking or test behaviour.
 */
class UniversalExtractor(
    val httpClient: HttpClient = createPlatformHttpClient(),
    val providers: ProviderRegistry = ProviderRegistry(),
) {
    fun registerProvider(provider: MusicProvider) {
        providers.register(provider)
    }

    /** Closes the HTTP client owned by this instance. */
    fun close() {
        httpClient.close()
    }
}
