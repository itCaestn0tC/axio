package com.axio.realanalysis.data.models

import kotlinx.serialization.Serializable

@Serializable
data class ApiError(
    val message: String
)
