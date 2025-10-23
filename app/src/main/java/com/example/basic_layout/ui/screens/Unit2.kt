package com.example.basic_layout.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.example.basic_layout.ui.components.PreviousButton

@Composable
fun Unit2Screen(navController : NavController) {

    Column {
        PreviousButton(navController)
        Text("UNIT 2")

    }
}