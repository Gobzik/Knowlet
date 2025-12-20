package com.knowlet.application.port.input

import java.util.UUID

interface DeletePublicationUseCase {
    fun deletePublication(command: DeletePublicationCommand)

    data class DeletePublicationCommand(
        val id: UUID,
    )
}
