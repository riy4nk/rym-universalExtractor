package io.github.riy4nk.universalextractor

import io.github.riy4nk.universalextractor.network.HttpTransport
import io.github.riy4nk.universalextractor.network.KtorHttpTransport
import io.github.riy4nk.universalextractor.provider.MusicProvider
import io.github.riy4nk.universalextractor.provider.ProviderRegistry

/**
 * Main entry point for the shared extractor library.
 *
 * The public transport contract is platform-neutral. The underlying Ktor engine
 * remains internal and selects OkHttp on Android or Darwin on iOS.
 */
class UniversalExtractor(
    val providers: ProviderRegistry = ProviderRegistry(),
) {
    private val httpClient = createPlatformHttpClient()

    val httpTransport: HttpTransport = KtorHttpTransport(httpClient)

    fun registerProvider(provider: MusicProvider) {
        providers.register(provider)
    }

    /** Closes the platform HTTP client owned by this instance. */
    fun close() {
        httpClient.close()
    }
}
