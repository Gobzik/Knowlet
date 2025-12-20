package com.knowlet.presentation.dto

import jakarta.validation.constraints.NotBlank
import java.util.UUID

data class GenerateDemoRequest(
    @field:NotBlank(message = "Description cannot be blank")
    val description: String,

    val context: String? = null,
)

data class GenerateDemoResponse(
    val requestId: UUID,
    val status: String = "PROCESSING",
    val message: String = "Demo generation started",
    )
