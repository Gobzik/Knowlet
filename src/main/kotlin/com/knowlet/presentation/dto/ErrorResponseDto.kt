package com.knowlet.presentation.dto

import java.time.LocalDateTime

/**
 * Standard error response DTO
 */
data class ErrorResponseDto(
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val status: Int,
    val error: String,
    val message: String,
    val path: String? = null
)
