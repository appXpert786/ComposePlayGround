package com.example.composetutorial.ui.screens.conversation

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.composetutorial.ui.theme.LightGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppBar() {
    TopAppBar(
        modifier = Modifier, title = {
            Text(text = "TopAppBar")
        }, navigationIcon = {
            IconButton(onClick = { /* maybe open drawer */ }) {
                Icon(Icons.Default.Menu, contentDescription = "Menu")
            }
        }, actions = {
            Text("SIGN OUT", modifier = Modifier.clickable {
                Log.d("TAG", "SIGN OUT")
            })
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = LightGreen,       // background color
            titleContentColor = Color.White,    // title text color
            actionIconContentColor = Color.White, // icons & actions color
            navigationIconContentColor = Color.White
        )
    )
}