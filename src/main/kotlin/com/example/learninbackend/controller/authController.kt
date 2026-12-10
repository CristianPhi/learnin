package com.example.learninbackend.controller

import com.example.learninbackend.model.Session
import com.example.learninbackend.model.User
import com.example.learninbackend.repository.SessionRepository
import com.example.learninbackend.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.UUID

data class AuthRequest(
    val username: String = "User Testing",
    val email: String,
    val password: String,
    val phone: String? = null,
    val role: String = "PARENT"
)

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val username: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val bio: String? = null,
    val city: String? = null,
    val role: String? = null,
    val token: String? = null
)

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userRepository: UserRepository,
    private val sessionRepository: SessionRepository
) {
    private fun issueToken(user: User): String {
        val token = UUID.randomUUID().toString()
        sessionRepository.save(Session(token = token, userId = user.id!!))
        return token
    }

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
            phone = request.phone,
            role = if (request.role == "") "PARENT" else request.role
        )
        val saved = userRepository.save(newUser)
        val token = issueToken(saved)
        return ResponseEntity.ok(
            AuthResponse(
                success = true,
                message = "Registrasi Berhasil",
                username = saved.username,
                email = saved.email,
                phone = saved.phone,
                bio = saved.bio,
                city = saved.city,
                role = saved.role,
                token = token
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

        val token = issueToken(user)
        return ResponseEntity.ok(
            AuthResponse(
                success = true,
                message = "Login Berhasil",
                username = user.username,
                email = user.email,
                phone = user.phone,
                bio = user.bio,
                city = user.city,
                role = user.role,
                token = token
            )
        )
    }

    @GetMapping("/users")
    fun searchUsers(
        @RequestParam(required = false) role: String?,
        @RequestParam(required = false) query: String?
    ): ResponseEntity<List<User>> {
        return ResponseEntity.ok(userRepository.searchUsers(role, query))
    }
}