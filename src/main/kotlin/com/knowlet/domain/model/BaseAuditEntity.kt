package com.knowlet.domain.model

import java.time.LocalDateTime


open class BaseAuditEntity(
    open val createdAt: LocalDateTime = LocalDateTime.now(),
    open var deletedAt: LocalDateTime? = null
) {
    // Method to check is active (not deleted)
    fun isActive(): Boolean = deletedAt == null

    // Method to soft deletion
    fun softDelete() {
        deletedAt = LocalDateTime.now()
    }

    // Method to restoring user
    fun restore() {
        deletedAt = null
    }
}
