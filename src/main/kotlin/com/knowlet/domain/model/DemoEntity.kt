package com.knowlet.domain.model

import java.time.LocalDateTime
import java.util.UUID

data class DemoEntity(
    val id: UUID,
    val description: String,
    val longDescription: String,
    val demoPath: String? = null,
    val authIntegrated: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,
)
