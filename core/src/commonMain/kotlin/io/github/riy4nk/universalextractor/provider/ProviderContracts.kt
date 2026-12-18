package io.github.riy4nk.universalextractor.provider

import io.github.riy4nk.universalextractor.model.Album
import io.github.riy4nk.universalextractor.model.Artist
import io.github.riy4nk.universalextractor.model.MediaRef
import io.github.riy4nk.universalextractor.model.Playlist
import io.github.riy4nk.universalextractor.model.ProviderPage
import io.github.riy4nk.universalextractor.model.StreamInfo
import io.github.riy4nk.universalextractor.model.Track
import io.github.riy4nk.universalextractor.model.TrackSearchRequest
import io.github.riy4nk.universalextractor.network.HttpTransport

data class ProviderDescriptor(
    /** Stable machine-readable id, for example "youtube-music". */
    val id: String,
    val displayName: String,
    val websiteUrl: String? = null,
) {
    init {
        require(id.matches(Regex("[a-z0-9][a-z0-9._-]*"))) {
            "Provider id must be lowercase and URL-safe"
        }
        require(displayName.isNotBlank()) { "displayName must not be blank" }
    }
}

/**
 * Base contract implemented by every provider adapter.
 * Implement capability interfaces only when that operation is genuinely supported.
 */
interface MusicProvider {
    val descriptor: ProviderDescriptor
}

interface TrackSearchProvider : MusicProvider {
    suspend fun searchTracks(
        request: TrackSearchRequest,
        transport: HttpTransport,
    ): ProviderPage<Track>
}

interface TrackDetailsProvider : MusicProvider {
    suspend fun getTrack(ref: MediaRef, transport: HttpTransport): Track?
}

interface AlbumDetailsProvider : MusicProvider {
    suspend fun getAlbum(ref: MediaRef, transport: HttpTransport): Album?
}

interface ArtistDetailsProvider : MusicProvider {
    suspend fun getArtist(ref: MediaRef, transport: HttpTransport): Artist?
    suspend fun getArtistAlbums(
        ref: MediaRef,
        pageToken: String?,
        transport: HttpTransport,
    ): ProviderPage<Album>
}

interface PlaylistDetailsProvider : MusicProvider {
    suspend fun getPlaylist(ref: MediaRef, transport: HttpTransport): Playlist?
    suspend fun getPlaylistTracks(
        ref: MediaRef,
        pageToken: String?,
        transport: HttpTransport,
    ): ProviderPage<Track>
}

/**
 * Resolves playback information only where the provider and applicable terms allow it.
 * A null result means no supported stream is available for the requested item.
 */
interface StreamResolver : MusicProvider {
    suspend fun resolveStream(
        trackRef: MediaRef,
        maxBitrateKbps: Int?,
        transport: HttpTransport,
    ): StreamInfo?
}

enum class ProviderCapability {
    TRACK_SEARCH,
    TRACK_DETAILS,
    ALBUM_DETAILS,
    ARTIST_DETAILS,
    ARTIST_ALBUMS,
    PLAYLIST_DETAILS,
    PLAYLIST_TRACKS,
    STREAM_RESOLUTION,
}
