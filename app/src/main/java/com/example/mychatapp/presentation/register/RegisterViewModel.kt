package com.example.mychatapp.presentation.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.mychatapp.data.models.RegisterState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()
    var state by mutableStateOf(RegisterState())
        private set

    fun onEmailChange(value: String) {
        state = state.copy(email = value)
    }

    fun onPasswordChange(value: String) {
        state = state.copy(password = value)
    }
    fun onNickNameChange(value: String) {
        state = state.copy(nickName = value)
    }

    fun register() {
        if (state.email.isBlank() || state.password.isBlank()) {
            state = state.copy(error = "Поля не могут быть пустыми")
            return
        }
        state = state.copy(loading = true, error = null)

        auth.createUserWithEmailAndPassword(state.email, state.password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    saveUserToFirestore(auth.currentUser?.uid ?: "", state.email,state.nickName)
                } else {
                    state = state.copy(
                        loading = false,
                        error = task.exception?.message
                    )
                }

            }
    }

    private fun saveUserToFirestore(uid: String, email: String,nickName : String) {
        val db = FirebaseFirestore.getInstance()

        val user = hashMapOf(
            "uid" to uid,
            "email" to email,
            "nickname" to nickName
        )
        db.collection("users")
            .document(uid)
            .set(user)
            .addOnSuccessListener {
                state = state.copy(loading = false, success = true)
            }
            .addOnFailureListener {
                state = state.copy(loading = false, error = it.message)
            }

    }

}