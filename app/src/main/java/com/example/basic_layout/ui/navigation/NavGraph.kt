package com.example.basic_layout.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.basic_layout.ui.screens.HomeScreen
import com.example.basic_layout.ui.screens.Unit1Screen
import com.example.basic_layout.ui.screens.Unit2Screen

@Composable
fun LearnComposeNav() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToUnit1 = { navController.navigate(Screen.Unit1.route) },
                onNavigateToUnit2 = { navController.navigate(Screen.Unit2.route) },
                onNavigateToUnit3 = { navController.navigate(Screen.Unit3.route) },

            )
        }
        composable(Screen.Unit1.route) {
            Unit1Screen(navController)
        }
        composable(Screen.Unit2.route) {
            Unit2Screen(navController)
        }

    }

}