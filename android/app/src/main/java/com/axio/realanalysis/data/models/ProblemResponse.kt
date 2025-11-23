package com.axio.realanalysis.data.models

data class ProblemResponse(
    val theorem: String,
    val leanCode: String,
    val topic: String,
    val level: String,
    val parameters: Map<String, Any>
)
