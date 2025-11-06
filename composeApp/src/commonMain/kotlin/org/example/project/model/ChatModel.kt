package org.example.project.model

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

class ChatModel {
    val messages = mutableStateListOf<Message>()
    var isLoading = mutableStateOf(false)
    
    fun addMessage(message: Message) {
        messages.add(message)
    }
    
    fun setLoading(loading: Boolean) {
        isLoading.value = loading
    }
}

