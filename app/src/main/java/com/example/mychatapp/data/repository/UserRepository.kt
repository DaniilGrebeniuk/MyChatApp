package com.example.mychatapp.data.repository

import com.example.mychatapp.data.models.User
import com.google.firebase.firestore.FirebaseFirestore

class UserRepository {
    private val firestore = FirebaseFirestore.getInstance()

    fun getUsers(onResult: (List<User>) -> Unit) {
        firestore.collection("users")
            .get()
            .addOnSuccessListener { result ->
                val users = result.map { doc->
                    User(
                        uid = doc.getString("uid") ?:"",
                        email = doc.getString("email") ?: "",
                        userName = doc.getString("nickname") ?:""

                    )
                }
                onResult(users)
            }
    }
}