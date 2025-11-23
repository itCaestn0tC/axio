package com.axio.realanalysis.data.models

import kotlinx.serialization.Serializable

@Serializable
data class VerifyResponse(
    val success: Boolean,
    val newGoals: List<String> = emptyList(),
    val error: String? = null,
    val proofState: String? = null
)
