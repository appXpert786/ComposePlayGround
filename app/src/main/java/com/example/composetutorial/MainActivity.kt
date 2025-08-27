package com.example.composetutorial

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import com.example.composetutorial.ui.theme.ComposeTutorialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
        setContent {
            ComposeTutorialTheme {
                    showAllChats(listOf(Messages("Msg","Lorem impsum long 1 is testing testing testing"),Messages("Msg1","Lorem impsum long 2 is testing testing testing")))
            }
        }
    }
}

@Composable
fun Greeting(title: String, msg: String, modifier: Modifier = Modifier) {
    Row(modifier = Modifier.padding(8.dp)) {
        Image(
            painter = painterResource(R.drawable.profile_smillling),
            contentDescription = null,
            modifier=modifier
                .size(80.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))

        var  isExpanded by remember { mutableStateOf(false) }
        val surfaceColor by animateColorAsState(
            if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        )
        Column(modifier = Modifier.clickable{isExpanded=!isExpanded}) {
            Text(
                text = title,
                modifier = modifier,
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.headlineLarge
            )
            Surface(shape = MaterialTheme.shapes.medium,
                shadowElevation = 1.dp,
                color = surfaceColor,
                modifier = Modifier
                    .animateContentSize()
                    .padding(1.dp)) {
                Text(text = msg,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines =if(isExpanded) Int.MAX_VALUE else 1
                )
            }
            }

    }


}
data class Messages(val title: String, val msg: String)
@Composable
fun showAllChats(messages: List<Messages>){
    LazyColumn {
        items(messages){message->
            Greeting(message.title,message.msg)
        }
    }
}

@Preview(showBackground = true, name = "Light Mode", showSystemUi = true)
//@Preview(
//    uiMode = Configuration.UI_MODE_NIGHT_YES,
//    name = "Dark Mode"
//)
@Composable
fun GreetingPreview() {
    ComposeTutorialTheme {
        showAllChats(listOf(Messages("Msg","Lorem impsum long 1 is testing testing testing"),Messages("Msg1","Lorem impsum long 2 is testing testing testing")))
    }
}

@Preview(showBackground = true, name = "Selectable Text", showSystemUi = true)
@Composable
fun SelectableText() {
    SelectionContainer {
        Text(
            text = "Text with Shadow",
            style = TextStyle(
                shadow = Shadow(
                    color = Color.Black,
                    offset = Offset(15f, 15f),
                    blurRadius = 15f
                )
            )
        )
    }
}
@Preview(showBackground = true, name = "Light Mode", showSystemUi = true)
@Composable
fun OverflowedText() {
        Text("Hello Compose ", maxLines = 2,
            modifier = Modifier
                .padding(20.dp)
                .background(color = Color.Cyan)
                .alpha(0.5f)
                .padding(16.dp).fillMaxWidth(0.5f)
                )
}