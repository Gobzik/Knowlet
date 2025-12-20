package com.knowlet.domain.model

import java.time.LocalDateTime
import java.util.UUID

data class PublicationEntity(
    val id: UUID,
    val name: String,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,
    val description: String,
    val demoId: UUID,
    val authorId: UUID,
)

