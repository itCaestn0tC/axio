package com.axio.realanalysis.ui.proof

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.axio.realanalysis.domain.tactics.Tactic
import com.axio.realanalysis.domain.tactics.TacticCategory
import com.axio.realanalysis.domain.tactics.DifficultyLevel


data class ProofUiState(
    val problem: String? = null,
    val goals: List<String> = emptyList(),
    val currentInput: String = "",
    val error: String? = null,
    val isSubmitting: Boolean = false,
    val isProofComplete: Boolean = false,
    val suggestedTactics: List<Tactic> = emptyList(), // correct Tactic class
    val isLoadingTactics: Boolean = false
)


class ProofViewModel(
    private val tacticRepository: TacticRepository = TacticRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(ProofUiState())
    val uiState: StateFlow<ProofUiState> = _uiState.asStateFlow()

    // These would be replaced with your actual state collection
    val problem = mutableStateOf("Prove: lim (n → ∞) k/n = 0")
    val goals = mutableStateOf(listOf("∀ ε > 0, ∃ N, ∀ n ≥ N, |k/n - 0| < ε"))
    val error = mutableStateOf<String?>(null)

    fun onInputChange(newInput: String) {
        _uiState.update { currentState ->
            currentState.copy(
                currentInput = newInput,
                error = null // Clear error when user starts typing
            )
        }

        // Update tactics based on new input (optional: could be debounced)
        if (newInput.isNotEmpty()) {
            updateTacticsForCurrentGoal()
        }
    }

    fun submitStep() {
        val input = _uiState.value.currentInput
        if (input.isBlank()) return

        _uiState.update { it.copy(isSubmitting = true, error = null) }

        viewModelScope.launch {
            try {
                // Call your backend service here
                // val result = proofService.submitStep(input)

                // For now, simulate API call
                kotlinx.coroutines.delay(500)

                // Simulate goal progression
                val newGoals = if (_uiState.value.goals.isNotEmpty()) {
                    _uiState.value.goals.drop(1)
                } else {
                    emptyList()
                }

                _uiState.update { currentState ->
                    currentState.copy(
                        isSubmitting = false,
                        currentInput = "",
                        goals = newGoals,
                        isProofComplete = newGoals.isEmpty(),
                        suggestedTactics = emptyList() // Clear tactics after step
                    )
                }

                // Update tactics for the new goal state
                if (newGoals.isNotEmpty()) {
                    updateTactics(newGoals.first())
                }

            } catch (e: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        isSubmitting = false,
                        error = e.message ?: "An error occurred"
                    )
                }
            }
        }
    }

    // Overloaded function for smart tactic clicks
    fun submitStep(tactic: Tactic) {
        _uiState.update { it.copy(currentInput = tactic.name) }
        submitStep()
    }

    // Update tactics based on current goal
    fun updateTactics(goal: String) {
        _uiState.update { it.copy(isLoadingTactics = true) }

        viewModelScope.launch {
            try {
                val newTactics = tacticRepository.getTacticsForGoal(goal)
                _uiState.update { currentState ->
                    currentState.copy(
                        suggestedTactics = newTactics,
                        isLoadingTactics = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoadingTactics = false,
                        error = "Failed to load tactic suggestions"
                    )
                }
            }
        }
    }

    // Helper method to update tactics for the current primary goal
    private fun updateTacticsForCurrentGoal() {
        val currentGoal = _uiState.value.goals.firstOrNull()
        if (currentGoal != null) {
            updateTactics(currentGoal)
        }
    }

    // Call this when the problem is first loaded
    fun initializeProblem(problemStatement: String, initialGoals: List<String>) {
        _uiState.update { currentState ->
            currentState.copy(
                problem = problemStatement,
                goals = initialGoals
            )
        }

        // Initialize tactics for the first goal
        initialGoals.firstOrNull()?.let { firstGoal ->
            updateTactics(firstGoal)
        }
    }

    // Clear error manually
    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }

    // Reset the proof state
    fun resetProof() {
        _uiState.update {
            ProofUiState(
                problem = _uiState.value.problem,
                goals = listOf("∀ ε > 0, ∃ N, ∀ n ≥ N, |k/n - 0| < ε") // Reset to initial goal
            )
        }
        updateTacticsForCurrentGoal()
    }
}