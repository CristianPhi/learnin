package com.example.learninbackend.repository

import com.example.learninbackend.model.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long> {
    fun findByEmail(email: String): User?
    fun findByRole(role: String): List<User>

    @Query(
        "SELECT u FROM User u WHERE " +
                "(:role IS NULL OR :role = '' OR LOWER(u.role) = LOWER(:role)) AND " +
                "(:query IS NULL OR :query = '' OR LOWER(u.username) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(u.city) LIKE LOWER(CONCAT('%', :query, '%')))"
    )
    fun searchUsers(
        @Param("role") role: String?,
        @Param("query") query: String?
    ): List<User>
}