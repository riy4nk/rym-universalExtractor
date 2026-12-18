package io.github.riy4nk.universalextractor.network

import io.ktor.client.HttpClient
import io.ktor.client.request.header
import io.ktor.client.request.request
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpMethod as KtorHttpMethod

internal class KtorHttpTransport(
    private val client: HttpClient,
) : HttpTransport {
    override suspend fun execute(request: HttpRequestData): HttpResponseData {
        val response = client.request(request.url) {
            method = when (request.method) {
                HttpVerb.GET -> KtorHttpMethod.Get
                HttpVerb.POST -> KtorHttpMethod.Post
            }
            request.headers.forEach { (name, value) ->
                header(name, value)
            }
            request.body?.let(::setBody)
        }

        val responseHeaders = response.headers.entries().associate { (name, values) ->
            name.lowercase() to values.joinToString(",")
        }

        return HttpResponseData(
            statusCode = response.status.value,
            headers = responseHeaders,
            body = response.bodyAsText(),
        )
    }
}
