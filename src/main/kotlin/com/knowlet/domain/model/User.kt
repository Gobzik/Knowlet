package com.knowlet.domain.model

import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*


data class User(
    val id: UUID = UUID.randomUUID(),
    val createdAt: LocalDateTime = LocalDateTime.now(),
    var deletedAt: LocalDateTime? = null
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val birthday: LocalDate,
    var lastSeen: LocalDateTime
) {
    // Method to check is active (not deleted)
    fun isActive(): Boolean = deletedAt == null

    // Method to soft deletion
    fun softDelete() {
        deletedAt = LocalDateTime.now()
    }

    // Method to restoring user
    fun restore() {
        deletedAt = null
    }
}
