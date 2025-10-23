package com.example.basic_layout.ui.components
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.basic_layout.ui.theme.Highlight
import com.example.basic_layout.ui.theme.Secondary

@Composable
fun CardUnit(unitNumber : Int, onNavigateToUnit1: () -> Unit, onNavigateToUnit2: () -> Unit, onNavigateToUnit3: () -> Unit) {
    val imageList = listOf(
        com.example.basic_layout.R.drawable.img1,
        com.example.basic_layout.R.drawable.img2,
        com.example.basic_layout.R.drawable.img3,
        com.example.basic_layout.R.drawable.img4,
        com.example.basic_layout.R.drawable.img5,
        com.example.basic_layout.R.drawable.img6,
        com.example.basic_layout.R.drawable.img7,
        com.example.basic_layout.R.drawable.img8,
    )

    Box(contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxWidth()
        .height(170.dp)
        .clickable(onClick = {
            when (unitNumber) {
                1 -> {
                    onNavigateToUnit1()
                }
                2 -> {
                    onNavigateToUnit2()
                }
                3 -> {
                    onNavigateToUnit3()
                }
            }
        })
      ,

    ) {
        Box(modifier = Modifier.clip(RoundedCornerShape(10.dp))) {
            Image(painter = painterResource(imageList[unitNumber-1]), modifier = Modifier.fillMaxWidth(), contentScale = ContentScale.FillWidth, contentDescription = null)
        }


        Text(
            "Unit $unitNumber",
            fontSize = 44.sp,
            fontWeight = FontWeight.Bold,
            style = TextStyle(
                brush = Brush.linearGradient(
                    colors = listOf(Secondary, Highlight)
                )
            )
        )


    }
}