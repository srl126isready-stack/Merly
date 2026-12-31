
package com.siorlb.merly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF29213D)
private val Lavender = Color(0xFF9A7BE8)
private val Pale = Color(0xFFF1ECFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MerlyHome()
            }
        }
    }
}

@Composable
fun MerlyHome() {
    var message by remember { mutableStateOf("") }
    var reply by remember {
        mutableStateOf("Hey! I'm Merly. Your little corner of calm and creativity. 💜")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFF9F6FF), Color(0xFFECE4FF))
                )
            )
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = Lavender,
                modifier = Modifier.size(32.dp)
            )
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Merly", color = Ink, fontSize = 24.sp,
                    fontWeight = FontWeight.Bold)
                Text("Your AI companion", color = Lavender, fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFDCD0FF), Color(0xFFF0E9FF))
                    ),
                    RoundedCornerShape(30.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .background(Color.White.copy(alpha = 0.5f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Rounded.AutoAwesome,
                        contentDescription = "Merly character placeholder",
                        tint = Lavender,
                        modifier = Modifier.size(55.dp)
                    )
                }
                Spacer(Modifier.height(16.dp))
                Text("Merly is here ✨", color = Ink, fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold)
                Text("Your companion space", color = Ink, fontSize = 13.sp)
            }
        }

        Spacer(Modifier.height(18.dp))

        Text("A little chat", color = Ink, fontSize = 18.sp,
            fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(10.dp))

        Surface(
            color = Color.White.copy(alpha = 0.85f),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(reply, color = Ink, modifier = Modifier.padding(15.dp))
        }

        Spacer(Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Say something...") },
                shape = RoundedCornerShape(20.dp),
                maxLines = 2
            )
            IconButton(onClick = {
                if (message.isNotBlank()) {
                    reply = "I got your message! My AI brain is coming next. ✨"
                    message = ""
                }
            }) {
                Icon(Icons.Rounded.Send, contentDescription = "Send",
                    tint = Lavender)
            }
        }
    }
}
