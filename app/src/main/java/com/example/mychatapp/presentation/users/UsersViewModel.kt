package com.example.mychatapp.presentation.users

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.mychatapp.data.models.User
import com.example.mychatapp.data.repository.UserRepository

class UsersViewModel : ViewModel() {
    private val repository = UserRepository()
    var users by mutableStateOf<List<User>>(emptyList())
        private set

    init {
        loadUsers()
    }

    private fun loadUsers() {
        repository.getUsers { users = it }
    }
}