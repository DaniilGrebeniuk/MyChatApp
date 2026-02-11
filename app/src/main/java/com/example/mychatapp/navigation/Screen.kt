package com.example.mychatapp.navigation

sealed class Screen(val route: String) {
    object Register : Screen("register")
    object Login : Screen("login")
    object Users : Screen("users")
    object Chat : Screen("chat/{userId}"){
        fun createRoute(userId : String) ="chat/$userId"
    }

}