package com.knowlet.domain.model

import com.knowlet.common.util.IdGenerator
import java.time.LocalDateTime
import java.util.*

open class BaseEntity(
    open val id: UUID = IdGenerator.generateUUID(),
    override val createdAt: LocalDateTime = LocalDateTime.now(),
    override var deletedAt: LocalDateTime? = null,
) : BaseAuditEntity(createdAt, deletedAt)
