package org.example.project.controller

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.example.project.createHttpClientEngine
import org.example.project.model.ChatModel
import org.example.project.model.Message

@Serializable
data class ChatRequest(
    val model: String,
    val messages: List<Message>
)

@Serializable
data class ChatResponse(
    val choices: List<Choice>
)

@Serializable
data class Choice(
    val message: Message
)

class ChatController(
    private val model: ChatModel
) {
    private val client = HttpClient(createHttpClientEngine()) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }
    
    private val apiKey = "2fd04Ly3pIesi3VqKXxCjBDS1sutyQrW"
    private val apiUrl = "https://api.mistral.ai/v1/chat/completions"
    
    fun sendMessage(content: String) {
        model.setLoading(true)
        model.addMessage(Message("user", content))
        
        CoroutineScope(Dispatchers.Default).launch {
            try {
                val systemMessage = Message("system", "Tu es un professeur de Kotlin expert. Réponds de manière claire et pédagogique.")
                val userMessages = model.messages.filter { it.role != "system" }
                val requestMessages = listOf(systemMessage) + userMessages
                
                val request = ChatRequest(
                    model = "mistral-small-latest",
                    messages = requestMessages
                )
                
                val response: ChatResponse = client.post(apiUrl) {
                    headers {
                        append(HttpHeaders.Authorization, "Bearer $apiKey")
                    }
                    contentType(ContentType.Application.Json)
                    setBody(request)
                }.body()
                
                val assistantMessage = response.choices.firstOrNull()?.message
                if (assistantMessage != null) {
                    model.addMessage(assistantMessage)
                } else {
                    model.addMessage(Message("assistant", "Erreur : AssistantMessageNull"))
                }
            } catch (e: Exception) {
                model.addMessage(Message("assistant", "Erreur : " + e.message))
            } finally {
                model.setLoading(false)
            }
        }
    }
}

