package org.example.project

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.example.project.controller.ChatController
import org.example.project.model.ChatModel
import org.example.project.view.ChatView

fun main() = application {
    val model = ChatModel()
    val controller = ChatController(model)
    
    Window(
        onCloseRequest = ::exitApplication,
        title = "TeacherBotKMP",
    ) {
        MaterialTheme {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                ChatView(model, controller)
            }
        }
    }
}