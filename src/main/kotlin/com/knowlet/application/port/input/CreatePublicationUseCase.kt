package com.knowlet.application.port.input

import com.knowlet.domain.model.PublicationEntity
import java.util.UUID

interface CreatePublicationUseCase {
    fun createPublication(command: CreatePublicationCommand): PublicationEntity
}

data class CreatePublicationCommand(
    val name: String,
    val description: String,
    val authorId: UUID,
    val demoId: UUID,
) {
    init {
        require(name.isNotBlank()) { "Publication name cannot be blank" }
        require(description.isNotBlank()) { "Publication description cannot be blank" }
    }
}
