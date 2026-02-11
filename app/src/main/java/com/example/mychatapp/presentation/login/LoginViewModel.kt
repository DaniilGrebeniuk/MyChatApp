package com.example.mychatapp.presentation.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.mychatapp.data.models.LoginState
import com.google.firebase.auth.FirebaseAuth

class LoginViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()

    var state by mutableStateOf(LoginState())
        private set

    fun onEmailChange(value: String) {
        state = state.copy(email = value)
    }

    fun onPasswordChange(value: String) {
        state = state.copy(password = value)
    }

    fun login(onSuccess: () -> Unit) {
        if (state.email.isBlank() || state.password.isBlank()) {
            state = state.copy(error = "Поля не могут быть пустыми")
            return
        }

        state = state.copy(loading = true, error = null)
        auth.signInWithEmailAndPassword(state.email, state.password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    state = state.copy(loading = false)
                    onSuccess()
                } else {
                    state = state.copy(
                        loading = false,
                        error = task.exception?.message
                    )
                }
            }
    }
}