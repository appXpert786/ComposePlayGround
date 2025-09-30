package com.example.composetutorial.ui.screens.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composetutorial.R
import com.example.composetutorial.ui.theme.LightGrey

@Composable
fun ItemChatLeft(msg:String) {
    Row(verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(bottom = 5.dp).fillMaxWidth()) {
        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(50.dp))
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            msg,
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(LightGrey)
                .padding(all = 5.dp)
        )
    }
}

@Preview
@Composable
fun showItemChat(){
    ItemChatLeft("Hello princess")
}


@Composable
fun ItemChatRight(msg:String) {
    Row(verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.End,
        modifier = Modifier.padding(bottom = 5.dp).fillMaxWidth()) {
        Text(
            msg,
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .background(LightGrey)
                .padding(all = 5.dp)
        )

        Spacer(modifier = Modifier.width(5.dp))

        Image(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(50.dp))
        )


    }
}