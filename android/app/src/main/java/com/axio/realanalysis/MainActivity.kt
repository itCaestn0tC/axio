package com.axio.realanalysis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.compose.*
import com.axio.realanalysis.ui.screens.*
import com.axio.realanalysis.viewmodel.ProofViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val nav = rememberNavController()
            val viewModel = ProofViewModel()

            NavHost(navController = nav, startDestination = "dashboard") {
                composable("dashboard") { DashboardScreen(nav) }
                composable("proof") {
                    viewModel.loadProblem("limits", "beginner")
                    ProofScreen(viewModel)
                }
            }
        }
    }
}
