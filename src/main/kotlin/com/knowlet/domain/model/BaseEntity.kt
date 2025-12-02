package com.knowlet.domain.model

import java.time.LocalDateTime
import java.util.*

/**
 * Base entity with common fields for all domain entities
 */
abstract class BaseEntity(
    val id: UUID = UUID.randomUUID(),
    createdAt: LocalDateTime = LocalDateTime.now(),
    deletedAt: LocalDateTime? = null
) : BaseAuditEntity(createdAt, deletedAt)
