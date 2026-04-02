package com.example.agi.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.agi.data.UserManager
import com.example.agi.ui.screens.ChatScreen
import com.example.agi.ui.screens.LoginScreen
import com.example.agi.ui.viewmodel.ChatViewModel
import kotlinx.coroutines.launch

@Composable
fun AppNavGraph(
    navController: NavHostController,
    chatViewModel: ChatViewModel,
    userManager: UserManager,
    startScreen: String,
    savedUserName: String
) {
    val scope = rememberCoroutineScope()

    NavHost(navController = navController, startDestination = startScreen) {
        composable("login") {
            LoginScreen(
                initialName = savedUserName,
                onLoginSuccess = { enteredName ->
                    scope.launch {
                        userManager.saveUserName(enteredName)
                        navController.navigate("chat") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }
            )
        }

        composable("chat") {
            ChatScreen(
                viewModel = chatViewModel,
                currentUserName = savedUserName,
                onExit = {
                    navController.navigate("login") {
                        popUpTo("chat") { inclusive = true }
                    }
                }
            )
        }
    }
}
