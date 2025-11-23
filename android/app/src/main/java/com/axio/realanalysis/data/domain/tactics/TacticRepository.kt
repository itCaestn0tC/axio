import com.axio.realanalysis.domain.tactics.Tactic
import com.axio.realanalysis.domain.tactics.TacticCategory
import com.axio.realanalysis.domain.tactics.DifficultyLevel

fun getTacticsForGoal(goal: String): List<Tactic> {

    val tactics = mutableListOf<Tactic>()

    if (goal.contains("∀")) {
        tactics += Tactic(
            name = "intro",
            description = "Introduce variable / assumption",
            category = TacticCategory.INTRODUCTION
        )
    }

    if (goal.contains("→")) {
        tactics += Tactic(
            name = "apply",
            description = "Apply a theorem / lemma",
            category = TacticCategory.APPLICATION
        )
    }

    if (goal.contains("=") || goal.contains("<")) {
        tactics += Tactic(
            name = "simp",
            description = "Simplify expression",
            category = TacticCategory.REWRITING
        )
    }

    tactics += Tactic(
        name = "have",
        description = "Introduce intermediate statement",
        category = TacticCategory.LOGICAL
    )

    tactics += Tactic(
        name = "rw",
        description = "Rewrite using a lemma",
        category = TacticCategory.REWRITING
    )

    return tactics
}
