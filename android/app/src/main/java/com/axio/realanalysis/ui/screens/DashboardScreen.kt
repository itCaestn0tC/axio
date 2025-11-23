package com.axio.realanalysis.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun DashboardScreen(nav: NavController) {
    Button(onClick = { nav.navigate("proof") }) {
        Text("Start Problem")
    }
}
