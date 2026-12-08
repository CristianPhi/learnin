package com.example.learninbackend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "chat_messages")
data class ChatMessage(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val senderEmail: String = "",

    @Column(nullable = false)
    val receiverEmail: String = "",

    @Column(nullable = false)
    val content: String = "",

    @Column(nullable = false)
    val timestamp: LocalDateTime = LocalDateTime.now()
)
