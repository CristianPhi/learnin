package com.example.learninbackend.repository

import com.example.learninbackend.model.Course
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface CourseRepository: JpaRepository<Course, Long> {
    fun findByCategory(category: String): List<Course>
}