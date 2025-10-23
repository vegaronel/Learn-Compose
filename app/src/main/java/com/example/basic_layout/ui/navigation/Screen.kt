package com.example.basic_layout.ui.navigation

sealed class Screen(val route : String) {
    object Home : Screen("home")
    object Unit1 : Screen("unit1")
    object Unit2 : Screen("unit2")
    object Unit3 : Screen("unit3")
}