package com.example.composetutorial.ui.screens.chat

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showBackground = true)
@Composable
fun ChatScreen(navController: NavController?=null) {
    Scaffold(topBar = {
        AppBarChat(navController)
    }, content = {innerPadding->
        ChatContent(modifier = Modifier.padding(innerPadding))
    }, modifier = Modifier, bottomBar = {
        ChatLayout()
    })
}