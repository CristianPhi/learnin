package com.example.learninbackend.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "bookings")
data class Booking(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val teacherEmail: String = "",

    @Column(nullable = false)
    val parentEmail: String = "",

    @Column(nullable = false)
    val subject: String = "",

    @Column(nullable = false)
    val topic: String = "",

    @Column(nullable = false)
    val level: String = "",

    @Column(nullable = false)
    val schedule: String = "", // Contoh: "12 Des - 15 Des · 16:00 - 18:00"

    @Column(nullable = false)
    val location: String = "",

    @Column(nullable = false)
    val totalAmount: Long = 0,

    @Column(nullable = false)
    val status: String = "REQUESTED", // REQUESTED, AWAITING_PAYMENT, PAID, FINISHED, CANCELED

    val paymentMethod: String? = null,
    val receiptNumber: String? = null,
    val createdAt: LocalDateTime = LocalDateTime.now()
)