package com.example.learninbackend.controller

import com.example.learninbackend.config.CurrentUser
import com.example.learninbackend.model.User
import com.example.learninbackend.repository.UserRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

data class ProfileRequest(
    val username: String,
    val bio: String? = null,
    val phone: String? = null,
    val city: String? = null
)

data class ProfileResponse(
    val username: String,
    val email: String,
    val role: String,
    val bio: String?,
    val phone: String?,
    val city: String?
)

@RestController
@RequestMapping("/api/me")
class ProfileController(
    private val users: UserRepository,
    private val currentUser: CurrentUser
) {
    private fun User.toResponse() = ProfileResponse(username, email, role, bio, phone, city)

    @GetMapping
    fun get(@RequestHeader("Authorization", required = false) auth: String?) =
        currentUser.from(auth).toResponse()

    @PutMapping
    fun update(
        @RequestHeader("Authorization", required = false) auth: String?,
        @RequestBody r: ProfileRequest
    ): ProfileResponse {
        val user = currentUser.from(auth)
        if (r.username.isBlank())
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Nama tidak boleh kosong")
        return users.save(
            user.copy(
                username = r.username.trim(),
                bio = r.bio?.trim(),
                phone = r.phone?.trim(),
                city = r.city?.trim()
            )
        ).toResponse()
    }
}