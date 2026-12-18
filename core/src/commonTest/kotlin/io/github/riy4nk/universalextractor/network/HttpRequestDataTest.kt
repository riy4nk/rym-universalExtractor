package io.github.riy4nk.universalextractor.network

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class HttpRequestDataTest {
    @Test
    fun acceptsHttpAndHttpsUrls() {
        assertTrue(HttpRequestData("https://example.com").url.startsWith("https://"))
        assertTrue(HttpRequestData("http://localhost").url.startsWith("http://"))
    }

    @Test
    fun rejectsNonHttpSchemes() {
        assertFailsWith<IllegalArgumentException> {
            HttpRequestData("file:///tmp/audio.mp3")
        }
    }

    @Test
    fun rejectsGetBody() {
        assertFailsWith<IllegalArgumentException> {
            HttpRequestData(
                url = "https://example.com/search",
                method = HttpVerb.GET,
                body = "{}",
            )
        }
    }

    @Test
    fun identifiesSuccessfulStatusCodes() {
        assertTrue(HttpResponseData(200, emptyMap(), "{}").isSuccessful)
        assertFalse(HttpResponseData(404, emptyMap(), "").isSuccessful)
    }
}
