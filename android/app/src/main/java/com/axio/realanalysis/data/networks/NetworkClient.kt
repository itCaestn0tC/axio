package com.axio.realanalysis.data.network

import io.ktor.client.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.serialization.kotlinx.json.*

object NetworkClient {
    val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json()
        }
    }
}
