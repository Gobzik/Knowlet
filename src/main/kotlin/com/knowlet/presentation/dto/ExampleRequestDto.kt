package com.knowlet.presentation.dto

import jakarta.validation.constraints.NotBlank

/**
 * Request DTO for API input
 */
data class ExampleRequestDto(
    @field:NotBlank(message = "Name is required")
    val name: String,

    val description: String?
)
