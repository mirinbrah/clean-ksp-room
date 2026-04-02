package com.example.agi.data

import kotlinx.coroutines.flow.Flow

class ChatRepository(private val dao: MessageDao) {
    val allMessages: Flow<List<MessageEntity>> = dao.getAllMessages()

    suspend fun saveMessage(message: MessageEntity) {
        dao.insertMessage(message)
    }
}
