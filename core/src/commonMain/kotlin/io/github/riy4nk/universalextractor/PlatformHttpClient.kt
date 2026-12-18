package io.github.riy4nk.universalextractor

import io.ktor.client.HttpClient

internal expect fun createPlatformHttpClient(): HttpClient
