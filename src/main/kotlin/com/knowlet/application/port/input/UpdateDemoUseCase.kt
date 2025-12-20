package com.knowlet.application.port.input

import com.knowlet.domain.model.Demo
import java.time.LocalDateTime
import java.util.UUID

interface UpdateDemoUseCase {
    fun updateDemoEntity(command: UpdateDemoEntityCommand): Demo

    data class UpdateDemoEntityCommand(
        val id: UUID,
        val description: String? = null,
        val longDescription: String? = null,
        val demoPath: String? = null,
        val authIntegrated: Boolean? = null,
        val createdAt: LocalDateTime? = null,
        val updatedAt: LocalDateTime? = null,
        val deletedAt: LocalDateTime? = null,
    )
}
