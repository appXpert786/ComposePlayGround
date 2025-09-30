package com.example.composetutorial.ui.screens.conversation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.composetutorial.Fruits
import com.example.composetutorial.R

@Composable
fun Conversations(navController: NavController? = null) {
    val list = remember {
        listOf(
            Fruits(R.drawable.orange, "Orange", "Citric"),
            Fruits(R.drawable.mango, "Mango", "Sweet"),
            Fruits(R.drawable.bnana, "Banana", "Fiber"),
            Fruits(R.drawable.grapes, "Grapes", "Citric"),
            Fruits(R.drawable.strawberry, "Strawberry", "Sweet"),
            Fruits(R.drawable.apple, "Apple", "Citric"),
        )
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            MyAppBar()
        }, floatingActionButton = {
            MyFloatingActionButton()
        }) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(list) {
                ItemConversation(it,navController)
            }
        }
    }

}
