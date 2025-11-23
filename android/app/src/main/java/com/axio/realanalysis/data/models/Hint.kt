package com.axio.realanalysis.data.models

import kotlinx.serialization.Serializable

@Serializable
data class Hint(
    val text: String,
    val type: String // e.g., "strategic", "tactical", "error"
)
