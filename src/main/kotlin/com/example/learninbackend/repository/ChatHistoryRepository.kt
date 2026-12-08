package com.example.learninbackend.repository

import com.example.learninbackend.model.ChatMessage
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository


@Repository
interface ChatHistoryRepository: JpaRepository<ChatMessage, Long> {
    @Query(
        "SELECT i FROM ChatMessage i WHERE " +
        "(i.senderEmail = :user1 AND i.receiverEmail = :user2) OR " +
        "(i.senderEmail = :user2 AND i.senderEmail = :user1) " +
        "ORDER BY i.timestamp ASC"
    )
    fun findChatHistory(
        @Param("user1") user1: String,
        @Param("user2") user2: String
    ): List<ChatMessage>
}