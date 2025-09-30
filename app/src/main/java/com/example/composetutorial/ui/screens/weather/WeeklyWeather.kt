package com.example.composetutorial.ui.screens.weather

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composetutorial.R
import com.example.composetutorial.ui.theme.Pink
import com.example.composetutorial.ui.theme.Poppins
import com.example.composetutorial.ui.theme.Purpole

@Preview
@Composable
fun WeeklyWeather() {
    val list = listOf(
        "19°C" to "Mon",
        "18°C" to "Tue",
        "17°C" to "Wed",
        "16°C" to "Thr",
        "15°C" to "Fri",
        "14°C" to "Sat",
        "13°C" to "Sun",
    )
    Column(
        modifier = Modifier
            .background(Purpole)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(45.dp))
        Text(
            "North America",
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal,
            fontSize = 24.sp,
            color = Color.White
        )

        Row {
            Text(
                "Max: 24°",
                fontFamily = Poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.width(30.dp))

            Text(
                "Min:18°",
                fontFamily = Poppins,
                fontWeight = FontWeight.Normal,
                fontSize = 24.sp,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(52.dp))
        Text(
            "7-Days Forecasts",
            fontFamily = Poppins,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = Color.White,
            modifier = Modifier
                .padding(start = 49.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Start
        )
        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(172.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.iv_previous),
                contentDescription = null
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(list) {
                    DailyWeather(it.first, it.second)
                }
            }
            Image(painter = painterResource(R.drawable.iv_next), contentDescription = null)
        }
        Spacer(Modifier.height(35.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(174.dp)
                .padding(horizontal = 20.dp)
                .background(color = Pink, shape = RoundedCornerShape(20.dp))
                .padding(20.dp)
        )
        {
            Column()
            {
                Row {
                    Image(
                        painter = painterResource(R.drawable.ic_air_quality),
                        contentDescription = null
                    )
                    Text(
                        text = "Air Quality",
                        fontSize = 18.sp,
                        fontFamily = Poppins,
                        fontWeight = FontWeight.Normal,
                        color = Color.White,
                        modifier = Modifier.padding(start = 12.dp)
                    )
                }

                Text(
                    text = "3-Low Health Risk",
                    fontSize = 28.sp,
                    fontFamily = Poppins,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White,
                    modifier = Modifier.padding(top = 17.dp)
                )
                Image(
                    painter = painterResource(R.drawable.ic_divider),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp, bottom = 10.dp)
                )


                Row(
                    verticalAlignment = Alignment.CenterVertically, // align text & image vertically
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "See more",
                        fontSize = 18.sp,
                        fontFamily = Poppins,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Image(painter = painterResource(R.drawable.iv_next), contentDescription = null)
                }


            }
        }

        Spacer(Modifier.height(43.dp))
        Row() {
            Box(
                modifier = Modifier
                    .width(160.dp)
                    .height(150.dp)
                    .border(
                        width = 1.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .background(
                        color = Pink,
                        shape = RoundedCornerShape(20.dp)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(5.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.ic_sun),
                            contentDescription = null
                        )

                        Text(
                            text = "Air Quality",
                            fontSize = 18.sp,
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Normal,
                            color = Color.White,
                            modifier = Modifier.padding(start = 5.dp)
                        )
                    }

                    Text(
                        text = "5:28 AM",
                        fontSize = 28.sp,
                        fontFamily = Poppins,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(top = 8.dp)
                    )


                    Text(
                        text = "Sunset: 7.25PM",
                        fontSize = 14.sp,
                        fontFamily = Poppins,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(top = 5.dp)
                    )

                }
            }


            /*uv*/
            Box(
                modifier = Modifier
                    .width(160.dp)
                    .height(150.dp)
                    .padding(start = 10.dp)
                    .border(
                        width = 1.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .background(
                        color = Pink,
                        shape = RoundedCornerShape(20.dp)
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(5.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.ic_sun),
                            contentDescription = null
                        )

                        Text(
                            text = "Air Quality",
                            fontSize = 18.sp,
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Normal,
                            color = Color.White,
                            modifier = Modifier.padding(start = 5.dp)
                        )
                    }

                    Text(
                        text = "4",
                        fontSize = 28.sp,
                        fontFamily = Poppins,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(top = 8.dp)
                    )


                    Text(
                        text = "Moderate",
                        fontSize = 28.sp,
                        fontFamily = Poppins,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White,
                        modifier = Modifier.padding(top = 5.dp)
                    )

                }
            }
        }
    }
}


@Preview
@Composable
fun DailyWeather(tem: String = "", day: String = "Mon") {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(172.dp)
    ) {
        Spacer(modifier = Modifier.width(7.dp))
        Box() {
            Image(
                painter = painterResource(R.drawable.bg_weather_daily),
                contentDescription = null
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.matchParentSize()
            ) {
                Spacer(modifier = Modifier.height(26.dp))
                Text(
                    tem,
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Medium,
                    fontSize = 20.sp,
                    color = Color.White
                )
                Image(
                    painter = painterResource(R.drawable.ic_cloud1), contentDescription = null,
                    modifier = Modifier.size(66.dp)
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    day,
                    fontFamily = Poppins,
                    fontWeight = FontWeight.Medium,
                    fontSize = 20.sp,
                    color = Color.White
                )
            }
        }
    }


}