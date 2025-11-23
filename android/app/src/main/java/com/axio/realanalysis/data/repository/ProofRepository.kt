package com.axio.realanalysis.data.repository

import com.axio.realanalysis.data.models.*
import com.axio.realanalysis.data.network.ApiService
import com.axio.realanalysis.data.network.NetworkClient

class ProofRepository {

    private val api: ApiService = ApiService(
        client = NetworkClient.client
    )

    suspend fun getProblem(topic: String, level: String): Problem {
        return api.generateProblem(topic, level)
    }

    suspend fun submitTactic(problemId: String, tactic: String): VerifyResponse {
        return api.verifyStep(problemId, tactic)
    }

    suspend fun getHints(problemId: String): List<Hint> {
        val response = api.getHints(problemId)
        return response.hints   // <-- Adjusted to match typical backend structure
    }
}
