package com.siorlb.merly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.ImeAction
import kotlinx.coroutines.launch

private val Ink = Color(0xFF29213D)
private val Lavender = Color(0xFF9A7BE8)
private val Pale = Color(0xFFF1ECFF)
private val UserBubble = Color(0xFFE5DAFF)

private data class ChatMessage(val text: String, val fromUser: Boolean)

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
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Hey! I'm Merly. Your little corner of calm and creativity. 💜", false)
        )
    }

    val chatListState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val keyboardOpen = WindowInsets.ime.getBottom(LocalDensity.current) > 0

    fun sendMessage() {
        val sent = message.trim()
        if (sent.isNotEmpty()) {
            messages.add(ChatMessage(sent, true))
            messages.add(ChatMessage("I heard you! My proper AI brain is the next upgrade. For now, I'm still warming up. ✨", false))
            message = ""
            scope.launch { chatListState.animateScrollToItem(messages.lastIndex) }
        }
    }

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) chatListState.animateScrollToItem(messages.lastIndex)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFF9F6FF), Color(0xFFECE4FF))
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(Color.White.copy(alpha = 0.8f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, tint = Lavender)
            }
            Spacer(Modifier.width(10.dp))
            Column {
                Text("Merly", color = Ink, fontSize = 23.sp, fontWeight = FontWeight.Bold)
                Text("Your AI companion", color = Lavender, fontSize = 12.sp)
            }
            Spacer(Modifier.weight(1f))
            Surface(color = Color.White.copy(alpha = 0.72f), shape = CircleShape) {
                Text("● Online", color = Color(0xFF6C55B5), fontSize = 11.sp,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
            }
        }

        Spacer(Modifier.height(10.dp))

        // Stable character stage: the artwork keeps its own area while chat scrolls below.
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(if (keyboardOpen) 150.dp else 270.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFDCD0FF), Color(0xFFF5F0FF))
                    ),
                    RoundedCornerShape(28.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.merly_character),
                contentDescription = "Merly, the lavender-themed anime companion",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(Modifier.height(10.dp))

        // Chat gets a bounded, independently scrollable area instead of growing with messages.
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Text("A little chat", color = Ink, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))

            Surface(
                color = Color.White.copy(alpha = 0.78f),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                LazyColumn(
                    state = chatListState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(messages) { item ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = if (item.fromUser) Arrangement.End else Arrangement.Start
                        ) {
                            Surface(
                                color = if (item.fromUser) UserBubble else Pale,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.widthIn(max = 300.dp)
                            ) {
                                Text(
                                    item.text,
                                    color = Ink,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Say something to Merly...") },
                shape = RoundedCornerShape(20.dp),
                maxLines = 2,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { sendMessage() }),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Lavender,
                    unfocusedBorderColor = Lavender.copy(alpha = 0.45f),
                    focusedTextColor = Ink,
                    unfocusedTextColor = Ink
                )
            )
            Spacer(Modifier.width(6.dp))
            IconButton(
                onClick = { sendMessage() },
                enabled = message.isNotBlank(),
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        if (message.isNotBlank()) Lavender else Lavender.copy(alpha = 0.45f),
                        CircleShape
                    )
            ) {
                Icon(Icons.Rounded.Send, contentDescription = "Send message", tint = Color.White)
            }
        }
        }
    }
}
