package com.knowlet.domain.model

import java.time.LocalDateTime


abstract class BaseAuditEntity(
    val createdAt: LocalDateTime = LocalDateTime.now(),
    var deletedAt: LocalDateTime? = null
) {
    fun isActive(): Boolean = deletedAt == null

    fun softDelete() {
        deletedAt = LocalDateTime.now()
    }

    fun restore() {
        deletedAt = null
    }
}
