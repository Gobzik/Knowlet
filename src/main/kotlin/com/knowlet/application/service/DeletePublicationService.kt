package com.knowlet.application.service

import com.knowlet.application.port.input.DeletePublicationCommand
import com.knowlet.application.port.input.DeletePublicationUseCase
import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.exception.PublicationNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class DeletePublicationService(
    private val publicationRepositoryPort: PublicationRepositoryPort,
) : DeletePublicationUseCase {
    override fun deletePublication(command: DeletePublicationCommand) {
        val publicationId = command.id
        val exists = publicationRepositoryPort.existsById(publicationId)

        if (!exists) {
            throw PublicationNotFoundException("Publication with id: $publicationId not found")
        }

        publicationRepositoryPort.deleteById(publicationId)
    }
}
