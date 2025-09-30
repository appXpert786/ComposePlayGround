package com.example.composetutorial.ui.food_curier

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composetutorial.R
import com.example.composetutorial.ui.theme.BLACK
import com.example.composetutorial.ui.theme.Pink1
import com.example.composetutorial.ui.theme.Poppins
import com.example.composetutorial.ui.theme.color1
import com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicator
import com.tbuonomo.viewpagerdotsindicator.compose.model.DotGraphic
import com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType
import kotlinx.coroutines.launch

@Preview
@Composable
fun OnBoardingScreen() {
    val scope = rememberCoroutineScope()
    Box(modifier = Modifier.padding(horizontal = 16.dp)) {
        Image(
            painter = painterResource(R.drawable.bg_on_boarding),
            contentDescription = null, modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        val pages = listOf(
            R.drawable.iv_onboarding1,
            R.drawable.iv_on_boarding2
        )
        val pagerState = rememberPagerState(initialPage = 0, pageCount = { pages.size })
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                modifier = Modifier.padding(top = 24.dp),
                pageSpacing = 24.dp,
                state = pagerState,
                pageContent = { page ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally)
                    {
                        Image(
                            painter = painterResource(pages[page]), contentDescription = null,
                            modifier = Modifier.size(400.dp)
                        )

                        Spacer(Modifier.height(35.dp))
                        Text(
                            text = "Select the \n Favorities Menu",
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Bold,
                            fontSize = 22.sp,
                            color = BLACK,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(20.dp))

                        Text(
                            text = "Now eat well, don't leave the house, You can\n" +
                                    "choose your favorite food only with\n" +
                                    "one click",
                            fontSize = 12.sp,
                            fontFamily = Poppins,
                            fontWeight = FontWeight.Normal,
                            color = color1,
                            textAlign = TextAlign.Center
                        )

                    }

                }
            )


            Spacer(Modifier.height(52.dp))

            Button(
                {
                    val nextPage = if (pagerState.currentPage == pages.size - 1) {
                        0 // Go back to the first page
                    } else {
                        pagerState.currentPage + 1 // Go to the next page
                    }
                    scope.launch {
                        pagerState.animateScrollToPage(nextPage)
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent
                ),
                contentPadding = PaddingValues(), // remove extra padding
                shape = RoundedCornerShape(7.dp),
                modifier = Modifier
                    .width(157.dp)
                    .height(57.dp)
            )
            {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(Color(0xFFD61355), Color(0xFFFF0000))
                            ),
                            shape = RoundedCornerShape(7.dp)
                        )
                        .fillMaxWidth()
                        .padding(vertical = 12.dp), // padding inside gradient
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Next",
                        fontFamily = Poppins,
                        fontSize = 16.sp,
                        color = Color.White
                    )
                }

            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 26.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            )
            {
                Text(
                    text = "Skip",
                    fontFamily = Poppins,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = BLACK
                )
                Spacer(modifier = Modifier.weight(1f))

                DotsIndicator(
                    modifier = Modifier.weight(1f),
                    dotCount = pages.size,
                    type = BalloonIndicatorType(
                        dotsGraphic = DotGraphic(
                            color = Pink1,
                            size = 8.dp
                        ),
                        balloonSizeFactor = 2f
                    ),
                    dotSpacing = 20.dp,
                    pagerState = pagerState
                )
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(R.drawable.iv_next_onboard),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp)
                )
            }

        }
    }

}