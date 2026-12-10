package com.example.learninbackend.controller

import com.example.learninbackend.model.ChatMessage
import com.example.learninbackend.repository.ChatHistoryRepository
import org.springframework.http.ResponseEntity
import org.springframework.messaging.handler.annotation.*
import org.springframework.messaging.simp.SimpMessagingTemplate
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/chat")
class chatController(
    private val chatMessageRepository: ChatHistoryRepository,
    private val messageTemplate: SimpMessagingTemplate
) {
    @MessageMapping("/chat.send")
    fun sendMessage(@Payload chatMessage: ChatMessage) {
        val savedMessages = chatMessageRepository.save(chatMessage)
        messageTemplate.convertAndSend(
            "/topic/messages/${savedMessages.receiverEmail}",
            savedMessages
        )
        messageTemplate.convertAndSend(
            "/topic/messages/${savedMessages.senderEmail}",
            savedMessages
        )
    }
    @GetMapping("/history")
    fun getChatHistory(
        @RequestParam user1: String,
        @RequestParam user2: String
    ): ResponseEntity<List<ChatMessage>> {
        val history = chatMessageRepository.findChatHistory(user1, user2)
        return ResponseEntity.ok(history)
    }

    @PostMapping("/send")
    fun sendChatHttp(@RequestBody chatMessage: ChatMessage): ResponseEntity<ChatMessage> {
        val saved = chatMessageRepository.save(chatMessage)
        messageTemplate.convertAndSend("/topic/messages/${saved.receiverEmail}", saved)
        messageTemplate.convertAndSend("/topic/messages/${saved.senderEmail}", saved)
        return ResponseEntity.ok(saved)
    }
}