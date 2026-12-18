package io.github.riy4nk.universalextractor.provider

import io.github.riy4nk.universalextractor.model.ProviderPage
import io.github.riy4nk.universalextractor.model.Track
import io.github.riy4nk.universalextractor.model.TrackSearchRequest
import io.github.riy4nk.universalextractor.network.HttpTransport
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ProviderRegistryTest {
    @Test
    fun registersAndFindsProvider() {
        val registry = ProviderRegistry()
        val provider = SampleSearchProvider()

        registry.register(provider)

        assertEquals(provider, registry.find("sample"))
        assertEquals(1, registry.all().size)
    }

    @Test
    fun rejectsDuplicateProviderIds() {
        val registry = ProviderRegistry()
        registry.register(SampleSearchProvider())

        assertFailsWith<IllegalArgumentException> {
            registry.register(SampleSearchProvider())
        }
    }

    @Test
    fun exposesCapabilitiesFromImplementedContracts() {
        val registry = ProviderRegistry().register(SampleSearchProvider())

        assertTrue(ProviderCapability.TRACK_SEARCH in registry.capabilities("sample"))
        assertNotNull(registry.find("sample"))
        assertTrue(registry.capabilities("missing").isEmpty())
    }

    @Test
    fun unregistersProvider() {
        val registry = ProviderRegistry().register(SampleSearchProvider())

        assertTrue(registry.unregister("sample"))
        assertNull(registry.find("sample"))
    }

    private class SampleSearchProvider : TrackSearchProvider {
        override val descriptor = ProviderDescriptor(
            id = "sample",
            displayName = "Sample provider",
        )

        override suspend fun searchTracks(
            request: TrackSearchRequest,
            transport: HttpTransport,
        ): ProviderPage<Track> = ProviderPage(items = emptyList())
    }
}
