package com.knowlet.domain.model

import java.time.LocalDateTime
import java.util.*

/**
 * Base entity with common fields for all domain entities
 */
open class BaseEntity(
    open val id: UUID = UUID.randomUUID(),
    override val createdAt: LocalDateTime = LocalDateTime.now(),
    override var deletedAt: LocalDateTime? = null
) : BaseAuditEntity(createdAt, deletedAt)
