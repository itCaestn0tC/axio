package com.axio.realanalysis.domain.tactics

data class Tactic(
    val name: String,
    val description: String,
    val category: TacticCategory = TacticCategory.LOGICAL,
    val difficulty: DifficultyLevel = DifficultyLevel.BEGINNER,
    val id: String = name // now this works
)


enum class TacticCategory {
    INTRODUCTION,
    APPLICATION,
    REWRITING,
    LOGICAL,
    ARITHMETIC,
    SPECIALIZED
}

enum class DifficultyLevel {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}
