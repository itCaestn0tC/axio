package com.axio.realanalysis.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Problem(
    val id: String,
    val theorem: String,
    val topic: String,
    val level: String,
    val parameters: Map<String, String>
)
