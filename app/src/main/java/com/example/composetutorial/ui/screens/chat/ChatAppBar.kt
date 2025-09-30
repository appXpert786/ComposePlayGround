package com.example.composetutorial.ui.screens.chat

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.composetutorial.ui.theme.LightGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBarChat(navController: NavController?=null) {
    TopAppBar(
        title = {
            Text("Chat")
        }, modifier = Modifier,
        navigationIcon = {
            Image(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null,
                colorFilter = ColorFilter.tint(Color.White),
                modifier = Modifier.clickable(onClick = {
                    navController?.navigate("conversation")
                })
            )
        }, actions = {
            Text("Sign out", modifier = Modifier.clickable(onClick = {
                Log.d("TAG", "AbbBarChat: Sign out Clicked")
            }))
        }, colors = TopAppBarDefaults.topAppBarColors(
            containerColor = LightGreen,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
            actionIconContentColor = Color.White
        )
    )
}

@Preview
@Composable
fun AppBarChatPreview() {
    AppBarChat()
}