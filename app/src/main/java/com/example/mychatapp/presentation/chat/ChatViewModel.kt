package com.example.mychatapp.presentation.chat

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mychatapp.data.models.Message
import com.example.mychatapp.data.repository.ChatRepository
import com.example.mychatapp.data.repository.UserRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class ChatViewModel : ViewModel() {
    private val repository = ChatRepository()
    private val bd = repository.firestore
    var messages by mutableStateOf<List<Message>>(emptyList())
        private set
    var input by mutableStateOf("")
    var chatPartnerName by mutableStateOf("")
        private set


    fun startListening(chatId: String) {
        repository.listenMessages(chatId) {
            messages = it
        }
    }

    fun send(chatId: String) {
        viewModelScope.launch {
            try {
                val currentUser = FirebaseAuth.getInstance().currentUser?.uid ?: return@launch
                val userDoc = FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(currentUser)
                    .get()
                    .await()

                val nickName = userDoc.getString("nickname") ?: "Unknow"
                if (input.isBlank()) return@launch
                val message = Message(
                    senderId = currentUser,
                    text = input,
                    senderNickName = nickName,
                    timestamp = System.currentTimeMillis()
                )
                repository.sendMessage(chatId, message)
                input = ""
            } catch (e: Exception) {
                Log.e("ChatViewModel", "Send message failed:  $e")
            }
        }
    }

    fun loadChatPartner(chatId: String) {
        val currentUser = FirebaseAuth.getInstance().currentUser?.uid ?: return
        val uids = chatId.split("-")
        val partnerUid = uids.first { it != currentUser }
        bd.collection("users")
            .document(partnerUid)
            .get()
            .addOnSuccessListener { document ->
                chatPartnerName = document.getString("nickname") ?: ""
            }
    }

}