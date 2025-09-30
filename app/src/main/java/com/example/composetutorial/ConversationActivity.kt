package com.example.composetutorial

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composetutorial.ui.screens.chat.ChatScreen
import com.example.composetutorial.ui.screens.conversation.Conversations
import com.example.composetutorial.ui.screens.weather.SplashWeather
import com.example.composetutorial.ui.screens.weather.WeatherMainScreen
import com.example.composetutorial.ui.theme.ComposeTutorialTheme

data class Fruits(val image: Int, val name: String, val msg: String)

class ConversationActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeTutorialTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "splash_screen"
                ) {
                    composable("weather_screen") { WeatherMainScreen(navController) }
                    composable("splash_screen") { SplashWeather(navController) }
                    composable("chat") { ChatScreen(navController) }
                    composable("conversation") { Conversations(navController) }
                }
            }
        }
    }
}








