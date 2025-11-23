package com.axio.realanalysis.data.hints

data class Hint(
    val type: String,      // "strategic", "tactical", "error"
    val message: String    // The actual hint text
)
