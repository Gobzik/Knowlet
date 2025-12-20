package com.knowlet.presentation.dto

import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

data class UserResponseDto(
    val id: UUID,
    val createdAt: LocalDateTime,
    val deletedAt: LocalDateTime?,
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val birthday: LocalDate,
    val lastSeen: LocalDateTime,
)

data class CreateUserRequestDto(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val birthday: LocalDate,
)

data class UpdateUserRequestDto(
    val firstName: String,
    val lastName: String,
    val phone: String,
)
