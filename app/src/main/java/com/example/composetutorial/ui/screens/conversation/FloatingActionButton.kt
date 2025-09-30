package com.example.composetutorial.ui.screens.conversation

import android.util.Log
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.composetutorial.ui.theme.LightGreen

@Composable
fun MyFloatingActionButton() {
    FloatingActionButton(
        onClick = {
            Log.d("TAG", "FloatingActionButton")
        }, contentColor = Color.White,
        containerColor = LightGreen
    ) {
        Icon(Icons.Default.Add, contentDescription = "Add")
    }
}