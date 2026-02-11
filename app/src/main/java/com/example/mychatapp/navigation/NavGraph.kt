package com.example.mychatapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mychatapp.presentation.chat.ChatScreen
import com.example.mychatapp.presentation.login.LoginScreen
import com.example.mychatapp.presentation.register.RegisterScreen
import com.example.mychatapp.presentation.users.UsersScreen

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Screen.Register.route
    ) {
        composable(Screen.Register.route) {
            RegisterScreen(
                onSuccess = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onClickLogin = {
                    navController.navigate(Screen.Login.route)
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onSuccess = {
                    navController.navigate(Screen.Users.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Users.route) {
            UsersScreen(onUserClick = { userId ->
                navController.navigate(Screen.Chat.createRoute(userId))
            })
        }
        composable(
            Screen.Chat.route,
            arguments = listOf(
                navArgument("userId") { type = NavType.StringType }
            )) { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId") ?: return@composable
            ChatScreen(onBack = { navController.popBackStack() }, userId)
        }


    }
}