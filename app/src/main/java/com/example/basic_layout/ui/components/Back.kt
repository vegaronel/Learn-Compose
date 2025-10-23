package com.example.basic_layout.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun PreviousButton(navController: NavController?) {
    Box(modifier = Modifier.fillMaxWidth().padding(5.dp)) {
        Image(
            painter = painterResource(com.example.basic_layout.R.drawable.back),
            contentDescription = null,
            contentScale = ContentScale.FillHeight,
            modifier = Modifier
                .clickable(onClick = {
                    navController?.popBackStack()
            })
                .padding(10.dp)
                .width(24.dp).height(24.dp)
        )
    }

}

@Preview
@Composable
fun PreviewPreviousButton() {
    PreviousButton(null)
}