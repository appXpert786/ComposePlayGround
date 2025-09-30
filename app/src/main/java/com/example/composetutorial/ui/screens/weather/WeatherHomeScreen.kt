package com.example.composetutorial.ui.screens.weather

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.composetutorial.R
import com.example.composetutorial.ui.theme.Poppins
import com.example.composetutorial.ui.theme.PoppinsMedium
import com.example.composetutorial.ui.theme.Purpole

data class Weather(var temp: String, var time: String)

@Preview
@Composable
fun WeatherMainScreen(navController: NavController?=null) {
    BackHandler {
        navController?.navigate("conversation")
        // Handle back press here
//        navController?.popBackStack() // go back to previous screen
    }
    val hourlyWeatherList = remember {
        listOf(
            Weather("19°C", "15.00"),
            Weather("18°C", "16.00"),
            Weather("20°C", "17.00"),
            Weather("13°C", "18.00"),
        )
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .background(Purpole)
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.ic_cloud),
            contentDescription = null,
            modifier = Modifier
                .size(240.dp)
        )
        Text(
            text = "19°",
            fontSize = 64.sp,
            fontFamily = PoppinsMedium,
            color = Color.White
        )
        Text(
            text = "Precipitations",
            fontSize = 24.sp,
            color = Color.White
        )
        Text(
            text = "Max: 24°   Min:18°",
            fontSize = 24.sp,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(46.dp))
        Image(
            painter = painterResource(R.drawable.ic_house),
            contentDescription = null,

            modifier = Modifier
                .size(100.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 39.dp, top = 12.dp, end = 39.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Today",
                fontSize = 20.sp,
                color = Color.White,
                fontFamily = PoppinsMedium
            )

            Text(
                text = "July, 21",
                fontSize = 20.sp,
                color = Color.White,
                fontFamily = PoppinsMedium
            )
        }
        HorizontalDivider(
            color = Color.White,     // Line color
            thickness = 1.dp,       // Line thickness
            modifier = Modifier.padding(top = 12.dp) // optional padding
        )


        LazyRow(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(hourlyWeatherList) {
                HourlyWeather(it.temp, it.time)
            }
        }

    }

}

@Composable
fun HourlyWeather(temp: String, time: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(start = 33.dp, end = 33.dp, top = 29.dp)
    ) {
        Text(
            text = temp,
            color = Color.White,
            fontFamily = Poppins,
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium
        )
        Image(
            painter = painterResource(R.drawable.ic_cloud1),
            contentDescription = null,
            modifier = Modifier
                .size(66.dp)
                .padding(top = 2.dp)
        )
        Text(
            text = time,
            color = Color.White,
            fontFamily = Poppins,
            fontSize = 20.sp,
            modifier = Modifier.padding(4.dp),
            fontWeight = FontWeight.Medium
        )
    }
}