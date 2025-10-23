package com.example.basic_layout.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basic_layout.ui.components.CardUnit
import com.example.basic_layout.ui.theme.Primary

@Composable
fun HomeScreen(onNavigateToUnit1: () -> Unit, onNavigateToUnit2: () -> Unit, onNavigateToUnit3: () -> Unit) {
    Column(modifier = Modifier.background(Primary)) {
        Text("Learn Compose", fontSize = 24.sp, modifier = Modifier.padding(10.dp).background(Primary))
        LazyVerticalGrid(
            columns = GridCells.Fixed(1),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            content = {
            items(8){
                CardUnit(it+1, onNavigateToUnit1, onNavigateToUnit2, onNavigateToUnit3)
            }
        })
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewHome() {
    HomeScreen(onNavigateToUnit1 = {}, onNavigateToUnit2 = {}, onNavigateToUnit3 = {})
}

