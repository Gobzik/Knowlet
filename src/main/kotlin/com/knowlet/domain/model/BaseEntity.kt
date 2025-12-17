package com.knowlet.domain.model

import java.time.LocalDateTime
import java.util.UUID

/**
 * Base entity with common fields for all domain entities
 */
abstract class BaseEntity(
    val id: UUID = UUID.randomUUID(),
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
)
