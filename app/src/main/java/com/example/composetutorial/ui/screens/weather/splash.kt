package com.example.composetutorial.ui.screens.weather

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.composetutorial.R
import com.example.composetutorial.ui.theme.Orange
import com.example.composetutorial.ui.theme.PoppinsBold
import com.example.composetutorial.ui.theme.PoppinsMedium
import com.example.composetutorial.ui.theme.Purpole
import kotlinx.coroutines.delay
@Preview
@Composable
fun SplashWeather(navController: NavController?=null) {
    LaunchedEffect(Unit) {
        delay(3000) // wait for 3 seconds
        navController?.navigate("weather_screen") {  // replace "home_screen" with your route
            popUpTo("splash_screen") { inclusive = true }
        }
    }
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Purpole)) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.ic_cloud),
                contentDescription = null,
                modifier = Modifier.size(250.dp)
            )
            Spacer(modifier = Modifier.padding(32.dp))
            Text(
                text = "Weather",
                modifier = Modifier,
                fontSize = 64.sp,
                fontFamily = PoppinsBold,
                color = Color.White
            )
            Text(
                "ForeCasts",
                fontSize = 64.sp,
                fontFamily = PoppinsMedium,
                color = Orange
            )
            Spacer(modifier = Modifier.padding(58.dp))
            Button(
                modifier = Modifier
                    .width(240.dp)
                    .height(64.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Orange),
                onClick = {
                    Log.d("TAG", "SplashWeather: Clicked")
                }) {
                Text(
                    text = "Get Start",
                    color = Purpole,
                    fontSize = 28.sp,
                    fontFamily = PoppinsBold
                )
            }
        }

    }
}