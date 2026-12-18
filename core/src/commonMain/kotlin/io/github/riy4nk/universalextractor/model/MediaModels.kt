package io.github.riy4nk.universalextractor.model

import kotlinx.serialization.Serializable

/**
 * Stable identity for an item owned by a provider.
 * The pair providerId + id must be preserved when an item is passed back to its provider.
 */
@Serializable
data class MediaRef(
    val providerId: String,
    val id: String,
) {
    init {
        require(providerId.isNotBlank()) { "providerId must not be blank" }
        require(id.isNotBlank()) { "id must not be blank" }
    }
}

@Serializable
data class ArtistCredit(
    val ref: MediaRef,
    val name: String,
)

@Serializable
data class AlbumSummary(
    val ref: MediaRef,
    val title: String,
    val artworkUrl: String? = null,
)

@Serializable
data class Track(
    val ref: MediaRef,
    val title: String,
    val artists: List<ArtistCredit> = emptyList(),
    val album: AlbumSummary? = null,
    val durationMs: Long? = null,
    val artworkUrl: String? = null,
    val isExplicit: Boolean? = null,
    val isrc: String? = null,
) {
    init {
        require(durationMs == null || durationMs >= 0) {
            "durationMs must be zero or greater"
        }
    }
}

@Serializable
data class Album(
    val ref: MediaRef,
    val title: String,
    val artists: List<ArtistCredit> = emptyList(),
    val releaseDate: String? = null,
    val trackCount: Int? = null,
    val artworkUrl: String? = null,
) {
    init {
        require(trackCount == null || trackCount >= 0) {
            "trackCount must be zero or greater"
        }
    }
}

@Serializable
data class Artist(
    val ref: MediaRef,
    val name: String,
    val artworkUrl: String? = null,
    val genres: List<String> = emptyList(),
)

@Serializable
data class Playlist(
    val ref: MediaRef,
    val title: String,
    val ownerName: String? = null,
    val trackCount: Int? = null,
    val artworkUrl: String? = null,
) {
    init {
        require(trackCount == null || trackCount >= 0) {
            "trackCount must be zero or greater"
        }
    }
}

/**
 * Temporary playback information returned only when provider access is permitted.
 * Treat URLs as sensitive and short-lived; do not log or persist them by default.
 */
@Serializable
data class StreamInfo(
    val url: String,
    val mimeType: String? = null,
    val bitrateKbps: Int? = null,
    val isSeekable: Boolean = false,
    val expiresAtEpochSeconds: Long? = null,
) {
    init {
        require(url.startsWith("https://") || url.startsWith("http://")) {
            "Stream URL must use HTTP or HTTPS"
        }
        require(bitrateKbps == null || bitrateKbps > 0) {
            "bitrateKbps must be greater than zero"
        }
    }
}
