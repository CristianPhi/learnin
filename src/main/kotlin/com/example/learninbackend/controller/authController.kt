    package com.example.learninbackend.controller

    import com.example.learninbackend.model.Session
    import com.example.learninbackend.model.User
    import com.example.learninbackend.repository.SessionRepository
    import com.example.learninbackend.repository.UserRepository
    import org.springframework.http.HttpStatus
    import org.springframework.http.ResponseEntity
    import org.springframework.web.bind.annotation.*


    data class AuthRequest(val username:String = "User Testing", val email:String, val password: String, val role: String)
    data class LoginRequest(val email: String, val password: String)
    data class AuthResponse(
        val success: Boolean,
        val message:String,
        val email:String? = null,
        val role: String? = null,
        val token: String? = null
    )

    @RestController
    @RequestMapping("/api/auth")
    class authController(private val userRepository: UserRepository, private val sessionRepository: SessionRepository) {
        @PostMapping("/register")
        fun register(@RequestBody request: AuthRequest): ResponseEntity<AuthResponse>{
            if(userRepository.findByEmail(request.email) != null){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    AuthResponse(false, "Email Sudah Terdaftar, " +
                            "silahkan masukan email lain"))
            }
            val newUser = User(
                username = request.username,
                email = request.email,
                password = request.password,
                role = request.role
            )
            userRepository.save(newUser)
            return ResponseEntity.ok(AuthResponse(true,
                "Registrasi Berhasil", newUser.email))
        }

        @PostMapping("/login")
        fun login(@RequestBody request: LoginRequest): ResponseEntity<AuthResponse>{
            val user = userRepository.findByEmail(request.email)?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                AuthResponse(false, "email tidak ditemukan"))
            if(user.password != request.password) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    AuthResponse(false, "Password Salah")
                )
            }
            val session = sessionRepository.save(Session(userId = user.id))
            return ResponseEntity.ok(
                AuthResponse(
                    true,
                        "Login Berhasil", user.email, role = user.role, session.token
                )
            )
        }
    }