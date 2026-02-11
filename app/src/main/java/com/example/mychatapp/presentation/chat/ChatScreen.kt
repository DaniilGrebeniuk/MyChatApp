package com.example.mychatapp.presentation.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mychatapp.data.models.Message
import com.example.mychatapp.data.utils.generateChatId
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date

@Composable
fun ChatScreen(
    onBack :() -> Unit,
    userId: String,
    viewModel: ChatViewModel = viewModel()
) {
    val currentUser = FirebaseAuth.getInstance().currentUser?.uid ?: return
    val chatId = generateChatId(currentUser, userId)
    val state = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val message = viewModel.messages

    LaunchedEffect(Unit) {
        viewModel.startListening(chatId)
    }
    LaunchedEffect(Unit) {
        viewModel.loadChatPartner(chatId)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding().statusBarsPadding()


    ) {
        ChatTopBar(viewModel.chatPartnerName,
            onBackClick = {onBack()})
        LazyColumn(
            state = state,
            modifier = Modifier
                .weight(1f),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(message) { msg ->
                val isMe = msg.senderId == currentUser
                val time = SimpleDateFormat(
                    "HH:mm",
                    java.util.Locale.getDefault()
                ).format(Date(msg.timestamp))
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                ) {

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        tonalElevation = 12.dp,
                        color = if (isMe) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                    {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                text = msg.text
                            )
                            Text(

                                text = time
                            )
                        }
                    }

                }
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            TextField(
                value = viewModel.input,
                onValueChange = { viewModel.input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Сообщение...") }
            )
            Spacer(Modifier.width(8.dp))
            Button(
                onClick = { viewModel.send(chatId = chatId) }
            ) {
                Text("Отправить")
            }
        }
    }
    LaunchedEffect(viewModel.messages.size) {
        if (viewModel.messages.isNotEmpty()) {
            scope.launch {
                state.scrollToItem(viewModel.messages.size - 1)

            }
        }
    }
}