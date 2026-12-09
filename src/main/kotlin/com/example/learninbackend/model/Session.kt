package com.example.learninbackend.model
import jakarta.persistence.*
import java.util.UUID

@Entity
@Table(name = "sessions")
class Session (
    @Id
    val token: String = UUID.randomUUID().toString(),

    @Column(nullable = false)
    val userId: Long = 0
)