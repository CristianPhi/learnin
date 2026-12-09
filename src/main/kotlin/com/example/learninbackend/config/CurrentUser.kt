package com.example.learninbackend.config

import com.example.learninbackend.model.User
import com.example.learninbackend.repository.SessionRepository
import com.example.learninbackend.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Component
import org.springframework.web.server.ResponseStatusException

@Component
class CurrentUser(
    private val sessions: SessionRepository,
    private val users: UserRepository
) {
    fun from(header: String?): User {
        val token = header?.removePrefix("Bearer ")?.trim()
        if (token.isNullOrBlank())
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token tidak ada")
        val session = sessions.findById(token).orElseThrow {
            ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token tidak valid")
        }
        return users.findById(session.userId).orElseThrow {
            ResponseStatusException(HttpStatus.UNAUTHORIZED, "User tidak ditemukan")
        }
    }
}