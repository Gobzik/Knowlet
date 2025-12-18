package com.knowlet.domain.model

import java.time.LocalDateTime


open class BaseAuditEntity(
    open val createdAt: LocalDateTime = LocalDateTime.now(),
    open var deletedAt: LocalDateTime? = null
) {
    fun isActive(): Boolean = deletedAt == null

    fun softDelete() {
        deletedAt = LocalDateTime.now()
    }

    fun restore() {
        deletedAt = null
    }
}
