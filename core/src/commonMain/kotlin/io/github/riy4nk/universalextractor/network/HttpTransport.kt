package io.github.riy4nk.universalextractor.network

/**
 * The intentionally small HTTP surface exposed to provider adapters.
 * Request and response bodies are text because providers primarily exchange JSON
 * and text metadata; media playback itself is delegated to the host app.
 */
enum class HttpVerb {
    GET,
    POST,
}

data class HttpRequestData(
    val url: String,
    val method: HttpVerb = HttpVerb.GET,
    val headers: Map<String, String> = emptyMap(),
    val body: String? = null,
) {
    init {
        require(url.startsWith("https://") || url.startsWith("http://")) {
            "URL must use HTTP or HTTPS"
        }
        require(method == HttpVerb.POST || body == null) {
            "GET requests cannot include a body"
        }
    }
}

data class HttpResponseData(
    val statusCode: Int,
    val headers: Map<String, String>,
    val body: String,
) {
    init {
        require(statusCode in 100..599) { "Invalid HTTP status code" }
    }

    val isSuccessful: Boolean
        get() = statusCode in 200..299
}

/**
 * Platform-neutral transport supplied by UniversalExtractor to provider adapters.
 * Implementations should honour cancellation and must not disable TLS verification.
 */
interface HttpTransport {
    suspend fun execute(request: HttpRequestData): HttpResponseData
}
