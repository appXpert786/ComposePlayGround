package com.example.composetutorial.ui.food_curier

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.composetutorial.R
import com.example.composetutorial.ui.theme.Pink1
import com.example.composetutorial.ui.theme.Poppins

@Preview
@Composable
fun SplashFoodCourier() {
    Box {
        Image(painter = painterResource(R.drawable.bg_splash), contentDescription = null)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.align(Alignment.Center)
        ) {
            Image(
                painter = painterResource(R.drawable.splash_icon_food_courier),
                contentDescription = null
            )
            Text(
                text = "Food Couriers", color = Pink1,
                fontFamily = Poppins,
                fontWeight = FontWeight.Bold
            )

        }

    }
}