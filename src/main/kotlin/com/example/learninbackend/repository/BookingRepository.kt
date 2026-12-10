package com.example.learninbackend.repository

import com.example.learninbackend.model.Booking
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BookingRepository : JpaRepository<Booking, Long> {
    fun findByParentEmailIgnoreCaseOrderByCreatedAtDesc(parentEmail: String): List<Booking>
    fun findByTeacherEmailIgnoreCaseOrderByCreatedAtDesc(teacherEmail: String): List<Booking>
}