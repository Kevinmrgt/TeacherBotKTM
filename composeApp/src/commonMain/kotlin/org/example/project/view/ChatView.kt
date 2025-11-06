package org.example.project.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.example.project.controller.ChatController
import org.example.project.model.ChatModel
import org.example.project.model.Message

@Composable
fun ChatView(model: ChatModel, controller: ChatController) {
    var inputText by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(model.messages) { message ->
                MessageItem(message)
            }
        }
        
        if (model.isLoading.value) {
            Text(
                text = "Chargement...",
                modifier = Modifier.padding(8.dp)
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = inputText,
                onValueChange = { inputText = it },
                modifier = Modifier.weight(1f),
                enabled = !model.isLoading.value
            )
            
            Button(
                onClick = {
                    if (inputText.isNotBlank()) {
                        controller.sendMessage(inputText)
                        inputText = ""
                    }
                },
                enabled = !model.isLoading.value && inputText.isNotBlank()
            ) {
                Text("Envoyer")
            }
        }
    }
}

@Composable
fun MessageItem(message: Message) {
    val backgroundColor = if (message.role == "user") Color.LightGray else Color.White
    val alignment = if (message.role == "user") Alignment.CenterEnd else Alignment.CenterStart
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        contentAlignment = alignment
    ) {
        Card(
            modifier = Modifier.widthIn(max = 300.dp),
            colors = CardDefaults.cardColors(containerColor = backgroundColor)
        ) {
            Text(
                text = message.content,
                modifier = Modifier.padding(12.dp),
                color = Color.Black
            )
        }
    }
}

