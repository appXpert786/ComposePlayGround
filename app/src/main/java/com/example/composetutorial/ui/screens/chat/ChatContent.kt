package com.example.composetutorial.ui.screens.chat

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ChatContent(modifier: Modifier) {
    data class Message(val me: Boolean, val msg: String)
    val msgList = listOf(
        Message(true,"Hello Princess"),
        Message(false,"How are you My Love"),
        Message(true,"Hello Princess"),
        Message(false,"How are you My Love"),
        Message(true,"Hello Princess"),
        Message(false,"R kya chal ra life me"),
        Message(true,"Hello Princess"),
        Message(false,"R kya chal ra life me"))
    LazyColumn(modifier.fillMaxWidth()) {
        items(msgList){
            if(it.me){
                ItemChatLeft(it.msg)
            }else{
                ItemChatRight(it.msg)
            }
        }
    }
}