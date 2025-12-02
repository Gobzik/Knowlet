package com.knowlet.domain.model

import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*


data class User(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val birthday: LocalDate,
    var lastSeen: LocalDateTime
) : BaseEntity(id, createdAt, deletedAt) {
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
