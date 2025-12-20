package com.knowlet.application.port.input

import com.knowlet.domain.model.Publication
import java.util.UUID

interface UpdatePublicationUseCase {
    fun updatePublication(command: UpdatePublicationCommand): Publication
}

data class UpdatePublicationCommand(
    val id: UUID,
    val name: String? = null,
    val description: String? = null,
    val authorId: UUID? = null,
    val demoId: UUID? = null,
)
