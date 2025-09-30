package com.example.composetutorial.ui.screens.chat

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composetutorial.R
import com.example.composetutorial.ui.theme.LightGreen

@Preview(showBackground = true)
@Composable
fun ChatLayout() {
    var msg by remember { mutableStateOf(TextFieldValue("")) }
    Row(modifier = Modifier.fillMaxWidth().padding(8.dp),verticalAlignment = Alignment.CenterVertically ) {
        Image(painter = painterResource(id = R.drawable.camera), contentDescription = null, modifier = Modifier.width(24.dp).height(24.dp))
        Image(painter = painterResource(id = R.drawable.folder), contentDescription = null,modifier = Modifier.padding(start=10.dp, end = 10.dp).width(24.dp).height(24.dp))
        OutlinedTextField(value = msg, onValueChange = {
            msg = it
        }, placeholder = {
            Text("Write something here...")
        },modifier= Modifier.weight(1f) .padding(end=10.dp),
        )
        Text("Send", modifier = Modifier.clickable(onClick = {
            Log.d("Send", "Msg sent")
        }), color = LightGreen)
    }
}