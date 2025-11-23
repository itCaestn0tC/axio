package com.axio.realanalysis.data.network

import com.axio.realanalysis.data.models.*
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class ApiService(private val client: HttpClient) {

    private val BASE_URL = "http://10.0.2.2:8000" // Android → local PC

    suspend fun generateProblem(topic: String, level: String): Problem {
        return client.get("$BASE_URL/generate/$topic/$level").body()
    }

    suspend fun verifyStep(problemId: String, tactic: String): VerifyResponse {
        return client.post("$BASE_URL/proof/verify") {
            contentType(ContentType.Application.Json)
            setBody(VerifyRequest(tactic))
        }.body()
    }

    suspend fun getHints(problemId: String): List<Hint> {
        return client.get("$BASE_URL/hints/$problemId").body()
    }
}
