package com.knowlet.application.port.input

import com.knowlet.domain.model.Publication
import java.time.LocalDateTime
import java.util.UUID

interface CreatePublicationUseCase {
    fun createPublication(command: CreatePublicationCommand): Publication

    data class CreatePublicationCommand(
        val name: String,
        val description: String,
        val authorId: UUID,
        val demoId: UUID,
        val createdAt: LocalDateTime = LocalDateTime.now(),
        val deletedAt: LocalDateTime? = null,
    )
}
