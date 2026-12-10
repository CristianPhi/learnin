package com.example.learninbackend.controller

import com.example.learninbackend.model.Booking
import com.example.learninbackend.repository.BookingRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

data class BookingOfferRequest(
    val teacherEmail: String,
    val parentEmail: String,
    val subject: String,
    val topic: String,
    val level: String,
    val schedule: String,
    val location: String,
    val totalAmount: Long
)

data class PaymentRequest(val paymentMethod: String)

@RestController
@RequestMapping("/api/bookings")
class bookingController(private val repo: BookingRepository) {

    // Guru kirim penawaran booking
    @PostMapping("/offer")
    fun createOffer(@RequestBody req: BookingOfferRequest): ResponseEntity<Booking> {
        val saved = repo.save(
            Booking(
                teacherEmail = req.teacherEmail,
                parentEmail = req.parentEmail,
                subject = req.subject,
                topic = req.topic,
                level = req.level,
                schedule = req.schedule,
                location = req.location,
                totalAmount = req.totalAmount,
                status = "REQUESTED"
            )
        )
        return ResponseEntity.ok(saved)
    }

    // Orang tua terima penawaran
    @PostMapping("/{id}/book")
    fun acceptOffer(@PathVariable id: Long): ResponseEntity<Booking> {
        val b = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(repo.save(b.copy(status = "AWAITING_PAYMENT")))
    }

    // Orang tua tolak penawaran (guru bisa buat ulang)
    @PostMapping("/{id}/cancel")
    fun declineOffer(@PathVariable id: Long): ResponseEntity<Booking> {
        val b = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(repo.save(b.copy(status = "CANCELED")))
    }

    // Orang tua bayar
    @PostMapping("/{id}/pay")
    fun payBooking(@PathVariable id: Long, @RequestBody req: PaymentRequest): ResponseEntity<Booking> {
        val b = repo.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(
            repo.save(b.copy(status = "PAID", paymentMethod = req.paymentMethod, receiptNumber = "INV-${System.currentTimeMillis()}"))
        )
    }

    @GetMapping("/parent/{email}")
    fun getParentBookings(@PathVariable email: String): ResponseEntity<List<Booking>> =
        ResponseEntity.ok(repo.findByParentEmailIgnoreCaseOrderByCreatedAtDesc(email))

    @GetMapping("/teacher/{email}")
    fun getTeacherBookings(@PathVariable email: String): ResponseEntity<List<Booking>> =
        ResponseEntity.ok(repo.findByTeacherEmailIgnoreCaseOrderByCreatedAtDesc(email))
}