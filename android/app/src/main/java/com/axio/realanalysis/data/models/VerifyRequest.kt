package com.axio.realanalysis.data.models

import kotlinx.serialization.Serializable

@Serializable
data class VerifyRequest(
    val tactic: String
)
