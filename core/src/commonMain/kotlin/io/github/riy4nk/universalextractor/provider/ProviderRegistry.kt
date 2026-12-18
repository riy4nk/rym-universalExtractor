package io.github.riy4nk.universalextractor.provider

/**
 * In-memory registry for provider adapters.
 *
 * Register providers during application setup, before issuing concurrent requests.
 * Duplicate ids are rejected so an adapter can never silently replace another one.
 */
class ProviderRegistry {
    private val entries = linkedMapOf<String, MusicProvider>()

    fun register(provider: MusicProvider): ProviderRegistry {
        val id = provider.descriptor.id
        require(id !in entries) { "A provider with id '" + id + "' is already registered" }
        entries[id] = provider
        return this
    }

    fun find(providerId: String): MusicProvider? = entries[providerId]

    fun all(): List<MusicProvider> = entries.values.toList()

    fun unregister(providerId: String): Boolean = entries.remove(providerId) != null

    fun capabilities(providerId: String): Set<ProviderCapability> {
        val provider = entries[providerId] ?: return emptySet()
        return buildSet {
            if (provider is TrackSearchProvider) add(ProviderCapability.TRACK_SEARCH)
            if (provider is TrackDetailsProvider) add(ProviderCapability.TRACK_DETAILS)
            if (provider is AlbumDetailsProvider) add(ProviderCapability.ALBUM_DETAILS)
            if (provider is ArtistDetailsProvider) {
                add(ProviderCapability.ARTIST_DETAILS)
                add(ProviderCapability.ARTIST_ALBUMS)
            }
            if (provider is PlaylistDetailsProvider) {
                add(ProviderCapability.PLAYLIST_DETAILS)
                add(ProviderCapability.PLAYLIST_TRACKS)
            }
            if (provider is StreamResolver) add(ProviderCapability.STREAM_RESOLUTION)
        }
    }
}
