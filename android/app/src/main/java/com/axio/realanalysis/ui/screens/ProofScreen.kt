package com.axio.realanalysis.ui.proof

import androidx.compose.foundation.FlowRow
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerEventType
import androidx.compose.ui.input.pointer.onPointerEvent
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.axio.realanalysis.domain.tactics.DifficultyLevel
import com.axio.realanalysis.domain.tactics.Tactic

/**
 * ProofScreen.kt
 *
 * Corrected UI file that uses the domain Tactic type (com.axio.realanalysis.domain.tactics.Tactic).
 * Make sure your ViewModel exposes the expected StateFlows (uiState, tactics, hints).
 */

@Composable
fun ProofScreen(
    viewModel: ProofViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val tactics by viewModel.tactics.collectAsState()
    val hints by viewModel.hints.collectAsState()

    Column(
        modifier = modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // Problem Statement
        ProblemSection(problem = uiState.problem)

        Spacer(Modifier.height(24.dp))

        // Current Goals
        GoalsSection(goals = uiState.goals)

        Spacer(Modifier.height(24.dp))

        // HINT BOX
        HintBox(
            hints = hints,
            isLoading = uiState.isLoadingHints,
            onRequestHint = { viewModel.requestHint() },
            onDismissHint = { viewModel.clearHints() }
        )

        Spacer(Modifier.height(16.dp))

        // Smart Tactic Bar (quick horizontally scrolling tactic chips)
        SmartTacticBar(
            tactics = tactics,
            onTacticSelected = { tacticCommand ->
                viewModel.applyTactic(tacticCommand)
            }
        )

        Spacer(Modifier.height(16.dp))

        // Input Section
        InputSection(
            inputText = uiState.currentInput,
            onInputChange = viewModel::onInputChange,
            onSubmit = viewModel::submitStep,
            isSubmitting = uiState.isSubmitting
        )

        Spacer(Modifier.height(16.dp))

        // Error Display
        uiState.error?.let { error ->
            ErrorSection(error = error)
        }

        // Success State
        if (uiState.isProofComplete) {
            Spacer(Modifier.height(16.dp))
            ProofCompleteSection()
        }

        // Suggested tactics area (large chips with descriptions)
        if (uiState.suggestedTactics.isNotEmpty()) {
            Spacer(Modifier.height(24.dp))
            SmartTacticsSection(
                tactics = uiState.suggestedTactics,
                onTacticClick = viewModel::submitStep
            )
        }
    }
}

// -------------------- Hint UI --------------------

@Composable
private fun HintBox(
    hints: List<Hint>,
    isLoading: Boolean,
    onRequestHint: () -> Unit,
    onDismissHint: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header with hint request button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Proof Hints",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )

                if (hints.isEmpty()) {
                    Button(onClick = onRequestHint, enabled = !isLoading) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Loading...")
                        } else {
                            Icon(
                                imageVector = Icons.Default.Lightbulb,
                                contentDescription = "Get hint",
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("Get Hint")
                        }
                    }
                } else {
                    IconButton(onClick = onDismissHint) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Dismiss hints",
                            tint = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }

            // Hint content
            if (hints.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                hints.forEachIndexed { index, hint ->
                    if (index > 0) Spacer(Modifier.height(8.dp))
                    HintItem(hint = hint)
                }
            } else if (isLoading) {
                Spacer(Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(12.dp))
                    Text(text = "Loading hints...", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun HintItem(hint: Hint, modifier: Modifier = Modifier) {
    val backgroundColor = when (hint.level) {
        HintLevel.STRATEGIC -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.8f)
        HintLevel.TACTICAL -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.8f)
        HintLevel.ERROR_SPECIFIC -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.8f)
        HintLevel.DEFINITIONAL -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.8f)
    }

    val contentColor = when (hint.level) {
        HintLevel.STRATEGIC -> MaterialTheme.colorScheme.onPrimaryContainer
        HintLevel.TACTICAL -> MaterialTheme.colorScheme.onSecondaryContainer
        HintLevel.ERROR_SPECIFIC -> MaterialTheme.colorScheme.onErrorContainer
        HintLevel.DEFINITIONAL -> MaterialTheme.colorScheme.onTertiaryContainer
    }

    val levelText = when (hint.level) {
        HintLevel.STRATEGIC -> "Strategy"
        HintLevel.TACTICAL -> "Tactic"
        HintLevel.ERROR_SPECIFIC -> "Error Help"
        HintLevel.DEFINITIONAL -> "Definition"
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = levelText, style = MaterialTheme.typography.labelSmall, color = contentColor)
                if (hint.relatedTactics.isNotEmpty()) {
                    Text(
                        text = "Try: ${hint.relatedTactics.joinToString(", ")}",
                        style = MaterialTheme.typography.labelSmall,
                        color = contentColor.copy(alpha = 0.8f)
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = hint.text,
                style = MaterialTheme.typography.bodyMedium,
                color = contentColor,
                textAlign = TextAlign.Start
            )
        }
    }
}

// -------------------- Problem & Goals --------------------

@Composable
private fun ProblemSection(problem: String?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Problem Statement",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(8.dp))
            Text(text = problem ?: "Loading problem...", style = MaterialTheme.typography.bodyLarge, textAlign = TextAlign.Start)
        }
    }
}

@Composable
private fun GoalsSection(goals: List<String>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Current Goals",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(Modifier.height(12.dp))

            if (goals.isEmpty()) {
                Text(
                    text = "No active goals - proof might be complete!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                goals.forEachIndexed { index, goal ->
                    if (index > 0) Spacer(Modifier.height(8.dp))
                    Text(text = "Goal ${index + 1}: $goal", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Start)
                }
            }
        }
    }
}

// -------------------- Input / Submit --------------------

@Composable
private fun InputSection(
    inputText: String,
    onInputChange: (String) -> Unit,
    onSubmit: () -> Unit,
    isSubmitting: Boolean
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Enter Lean Tactic", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = inputText,
                onValueChange = onInputChange,
                label = { Text("e.g., intro ε hε, apply tendsto_mul_const") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSubmitting,
                singleLine = true,
                placeholder = { Text("Type your Lean command here...") }
            )

            Spacer(Modifier.height(16.dp))

            Button(onClick = onSubmit, modifier = Modifier.fillMaxWidth(), enabled = inputText.isNotBlank() && !isSubmitting) {
                if (isSubmitting) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                    Spacer(Modifier.width(8.dp))
                    Text("Submitting...")
                } else {
                    Text("Submit Step")
                }
            }
        }
    }
}

// -------------------- Error / Complete --------------------

@Composable
private fun ErrorSection(error: String) {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(text = "⚠️", modifier = Modifier.padding(end = 12.dp))
            Column {
                Text(text = "Error", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onErrorContainer)
                Spacer(Modifier.height(4.dp))
                Text(text = error, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
            }
        }
    }
}

@Composable
private fun ProofCompleteSection() {
    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(text = "🎉", modifier = Modifier.padding(end = 12.dp))
            Column {
                Text(text = "Proof Complete!", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                Spacer(Modifier.height(4.dp))
                Text(text = "All goals have been solved.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
    }
}

// -------------------- Suggested / Smart Tactics --------------------

// Large suggested tactics list (used below the input)
@Composable
private fun SmartTacticsSection(
    tactics: List<Tactic>,
    onTacticClick: (Tactic) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Suggested Tactics", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(12.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                tactics.forEach { tactic ->
                    SuggestionChip(
                        onClick = { onTacticClick(tactic) },
                        label = { Text(tactic.name) }
                    )
                }
            }
        }
    }
}

// Horizontal quick tactic bar (shows pill chips)
@Composable
private fun SmartTacticBar(
    tactics: List<Tactic>,
    onTacticSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    if (tactics.isNotEmpty()) {
        Card(modifier = modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Quick Tactics", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(12.dp))

                // Horizontal scroll for tactics
                val scrollState = rememberScrollState()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(scrollState),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    tactics.forEach { tactic ->
                        TacticChipItem(tactic = tactic, onClick = { onTacticSelected(tactic.name) })
                    }
                }
            }
        }
    }
}

@Composable
private fun TacticChipItem(tactic: Tactic, onClick: () -> Unit) {
    val backgroundColor = when (tactic.difficulty) {
        DifficultyLevel.BEGINNER -> MaterialTheme.colorScheme.primaryContainer
        DifficultyLevel.INTERMEDIATE -> MaterialTheme.colorScheme.secondaryContainer
        DifficultyLevel.ADVANCED -> MaterialTheme.colorScheme.tertiaryContainer
    }

    val contentColor = when (tactic.difficulty) {
        DifficultyLevel.BEGINNER -> MaterialTheme.colorScheme.onPrimaryContainer
        DifficultyLevel.INTERMEDIATE -> MaterialTheme.colorScheme.onSecondaryContainer
        DifficultyLevel.ADVANCED -> MaterialTheme.colorScheme.onTertiaryContainer
    }

    var showTooltip by remember { mutableStateOf(false) }

    Box {
        FilterChip(
            selected = false,
            onClick = onClick,
            label = {
                Text(text = tactic.name, color = contentColor, style = MaterialTheme.typography.bodyMedium)
            },
            colors = FilterChipDefaults.filterChipColors(containerColor = backgroundColor, labelColor = contentColor),
            modifier = Modifier
                .wrapContentWidth()
                .onPointerEvent(pointerEventType = PointerEventType.Enter) { showTooltip = true }
                .onPointerEvent(pointerEventType = PointerEventType.Exit) { showTooltip = false }
        )

        if (showTooltip) {
            TooltipBox(
                positionProvider = TooltipDefaults.rememberRichTooltipPositionProvider(),
                tooltip = {
                    RichTooltip(
                        title = { Text(tactic.name) },
                        text = { Text(tactic.description) },
                        action = {
                            TextButton(onClick = { showTooltip = false }) {
                                Text("Got it")
                            }
                        }
                    )
                },
                state = rememberTooltipState(isVisible = showTooltip)
            ) {
                Box {}
            }
        }
    }
}
