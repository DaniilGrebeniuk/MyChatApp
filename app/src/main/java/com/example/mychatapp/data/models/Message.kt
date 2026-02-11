package com.example.mychatapp.data.models

data class Message(
    val senderId: String = "",
    val text: String = "",
    val senderNickName : String="",
    val timestamp : Long= System.currentTimeMillis()
    )
