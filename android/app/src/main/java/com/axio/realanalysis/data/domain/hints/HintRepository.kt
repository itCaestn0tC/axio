package com.axio.realanalysis.domain.hints

import com.axio.realanalysis.data.hints.Hint
import com.axio.realanalysis.data.remote.ApiService

class HintRepository(
    private val apiService: ApiService
) {
    suspend fun getHints(problemId: String, goal: String, error: String?): List<Hint> {
        return try {
            apiService.getHints(problemId = problemId, goal = goal, error = error)
        } catch (e: Exception) {
            listOf(Hint("error", "Unable to retrieve hints."))
        }
    }
}
