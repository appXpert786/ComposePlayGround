package com.example.composetutorial.ui.food_curier.sign_in

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composetutorial.R

@Preview
@Composable
fun AuthScreen() {
    Box() {
        Image(painter = painterResource(R.drawable.bg_on_boarding), contentDescription = null)

        Column() {
            Image(painter = painterResource(R.drawable.iv_on_boarding2), contentDescription = null)
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(1.dp)
                    .align(Alignment.CenterHorizontally)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFFFF0F0),
                                Color(0xFFFFDFDF)
                            )
                        ),
                        shape = RoundedCornerShape(7.dp)
                    )
            )

        }


    }
}