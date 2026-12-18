package io.github.riy4nk.universalextractor.model

/**
 * A provider-neutral page. A null nextPageToken means there is no next page.
 */
data class ProviderPage<T>(
    val items: List<T>,
    val nextPageToken: String? = null,
)

data class TrackSearchRequest(
    val query: String,
    val pageSize: Int = 25,
    val pageToken: String? = null,
) {
    init {
        require(query.isNotBlank()) { "query must not be blank" }
        require(pageSize in 1..50) { "pageSize must be between 1 and 50" }
    }
}
