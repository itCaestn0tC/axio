package com.axio.realanalysis.data.models

data class ProofStepResponse(
    val success: Boolean,
    val updatedGoals: List<String>,
    val error: String?,
    val fullCode: String
)
package com.axio.realanalysis.data.repository.ProofRepository

import com.axio.realanalysis.data.api.ApiClient
import com.axio.realanalysis.data.models.*

class ProofRepository {

    private val api = ApiClient.api

    suspend fun generateProblem(topic: String, level: String): ProblemResponse {
        return api.generateProblem(topic, level)
    }

    suspend fun verifyStep(request: ProofStepRequest): ProofStepResponse {
        return api.verifyStep(request)
    }
}
