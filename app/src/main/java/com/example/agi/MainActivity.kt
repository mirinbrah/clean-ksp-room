package com.example.agi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.agi.data.AppDatabase
import com.example.agi.data.ChatRepository
import com.example.agi.data.UserManager
import com.example.agi.ui.navigation.AppNavGraph
import com.example.agi.ui.viewmodel.ChatViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "chat-database").build()
        val repository = ChatRepository(db.messageDao())
        val userManager = UserManager(applicationContext)

        val viewModelFactory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ChatViewModel(repository) as T
            }
        }
        val chatViewModel = ViewModelProvider(this, viewModelFactory)[ChatViewModel::class.java]

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val savedUserName by userManager.userNameFlow.collectAsState(initial = null)
                    val navController = rememberNavController()

                    if (savedUserName != null) {
                        AppNavGraph(
                            navController = navController,
                            chatViewModel = chatViewModel,
                            userManager = userManager,
                            startScreen = "login",
                            savedUserName = savedUserName!!
                        )
                    }
                }
            }
        }
    }
}
