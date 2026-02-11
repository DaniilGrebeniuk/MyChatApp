package com.example.mychatapp.presentation.users

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.firebase.auth.FirebaseAuth

@Composable
fun UsersScreen(
    viewModel: UsersViewModel = viewModel(),
    onUserClick: (String) -> Unit
) {
    val users = viewModel.users
    val currentUser = FirebaseAuth.getInstance().currentUser?.uid
    Column(
        Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        Spacer(Modifier.height(16.dp))

        Text(
            text = "Users : ",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))
        LazyColumn {
            items(users.filter { it.uid != currentUser }) { user ->
                Card(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable { onUserClick(user.uid) }
                ) {
                    Text(
                        text = user.email,
                        Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}