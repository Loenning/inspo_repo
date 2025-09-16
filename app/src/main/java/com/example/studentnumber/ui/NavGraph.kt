package com.example.studentnumber.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studentnumber.ui.screens.AboutScreen
import com.example.studentnumber.ui.screens.GameScreen
import com.example.studentnumber.ui.screens.PreferencesScreen
import com.example.studentnumber.ui.screens.StartScreen
import com.example.studentnumber.viewmodel.GameViewModel

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val gameViewModel: GameViewModel = viewModel()
    NavHost(navController = navController, startDestination = "start") {
        composable("start") {
            StartScreen(navController)
        }
        composable("game") {
            GameScreen(navController, gameViewModel)
        }
        composable("preferences") {
            PreferencesScreen(navController, gameViewModel)
        }
        composable("about") {
            AboutScreen()
        }
    }
}

