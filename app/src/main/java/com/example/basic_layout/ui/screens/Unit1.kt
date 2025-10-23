package com.example.basic_layout.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.basic_layout.ui.components.PreviousButton
import com.example.basic_layout.ui.theme.BasicLayoutTheme

@Composable
fun Unit1Screen(navController: NavController) {
    GreetingText(navController, message = "Happy Birthday Sam!", from = "From Ronel")
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BirthdayCardPreview() {
    BasicLayoutTheme {
        GreetingText(null, message = "Happy Birthday Sam!", from = "From Ronel")
    }
}

@Composable
fun GreetingText(navController: NavController?, message : String, from : String, modifier : Modifier = Modifier) {
    Column {
        PreviousButton(navController)
        Box {
            Column(
                modifier = modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = message,
                    fontSize = 80.sp,
                    lineHeight = 116.sp,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = from,
                    fontSize = 36.sp,
                    textAlign = TextAlign.End,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)

                )

            }
        }
    }
}


@Composable
fun BusinessCardApp() {

}


