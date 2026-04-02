package com.example.agi.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.agi.data.ChatRepository
import com.example.agi.data.MessageEntity
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatViewModel(private val repository: ChatRepository) : ViewModel() {

    val messages = repository.allMessages
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun sendMessage(text: String, userName: String) {
        if (text.isBlank()) return

        viewModelScope.launch {
            repository.saveMessage(MessageEntity(text = text, isFromUser = true))
            delay(1000)

            val agentResponse = "Агент: Привет, $userName! Я получил твое сообщение: \"$text\"."
            repository.saveMessage(MessageEntity(text = agentResponse, isFromUser = false))
        }
    }
}
