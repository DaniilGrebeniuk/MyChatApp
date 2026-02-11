package com.example.mychatapp.data.repository

import androidx.compose.runtime.snapshotFlow
import com.example.mychatapp.data.models.Message
import com.google.firebase.firestore.FirebaseFirestore

class ChatRepository {
     val firestore = FirebaseFirestore.getInstance()

    fun sendMessage(chatId: String, message: Message) {
        firestore.collection("chats")
            .document(chatId)
            .collection("messages")
            .add(message)
    }

    fun listenMessages(chatId: String, onUpdate: (List<Message>) -> Unit) {
        firestore.collection("chats")
            .document(chatId)
            .collection("messages")
            .orderBy("timestamp")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null) {
                    val messages = snapshot.toObjects(Message::class.java)
                    onUpdate(messages)
                }
            }
    }
}