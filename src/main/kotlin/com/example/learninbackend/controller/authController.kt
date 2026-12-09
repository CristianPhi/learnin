package com.example.learninbackend.controller

import com.example.learninbackend.model.User
import com.example.learninbackend.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

data class AuthRequest(
    val username: String = "User Testing",
    val email: String,
    val password: String,
    val role: String = "PARENT"
)

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val email: String? = null,
    val role: String? = null,
    val token: String? = null
)

@RestController
@RequestMapping("/api/auth")
class AuthController(private val userRepository: UserRepository) {

    @PostMapping("/register")
    fun register(@RequestBody request: AuthRequest): ResponseEntity<AuthResponse> {
        if (userRepository.findByEmail(request.email) != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                AuthResponse(false, "Email Sudah Terdaftar, silahkan masukan email lain")
            )
        }
        val newUser = User(
            username = request.username,
            email = request.email,
            password = request.password,
            role = if(request.role == "") "PARENT" else request.role
        )
        userRepository.save(newUser)
        return ResponseEntity.ok(
            AuthResponse(
                success = true,
                message = "Registrasi Berhasil",
                email = newUser.email,
                role = newUser.role
            )
        )
    }

    @PostMapping("/login")
    fun login(@RequestBody request: AuthRequest): ResponseEntity<AuthResponse> {
        val user = userRepository.findByEmail(request.email)
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                AuthResponse(false, "Email tidak ditemukan")
            )

        if (user.password != request.password) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                AuthResponse(false, "Password Salah")
            )
        }

        return ResponseEntity.ok(
            AuthResponse(
                success = true,
                message = "Login Berhasil",
                email = user.email,
                role = user.role
            )
        )
    }
}