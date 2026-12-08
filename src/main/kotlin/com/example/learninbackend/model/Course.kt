package com.example.learninbackend.model

import jakarta.persistence.*
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType

@Entity
@Table(name = "Courses")
data class Course(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val subject: String = "",

    @Column(nullable = false)
    val category: String = "",

    @Column(nullable = false, unique = true)
    val totalModules: Int = 0,

    @Column(nullable = false)
    val description: String = ""
)