package com.axio.realanalysis.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.axio.realanalysis.domain.tactics.Tactic

@Composable
fun SmartTacticButton(
    tactic: Tactic,
    onClick: (String) -> Unit
) {
    Button(
        onClick = { onClick(tactic.command) },
        modifier = Modifier
            .padding(4.dp)
            .height(48.dp)
    ) {
        Column {
            Text(tactic.name)
            Text(
                tactic.description,
                style = MaterialTheme.typography.labelSmall
            )
        }
    }
}
