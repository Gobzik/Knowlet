package com.knowlet.application.service

import com.knowlet.application.exception.PublicationAlreadyExistsException
import com.knowlet.application.port.input.CreatePublicationCommand
import com.knowlet.application.port.input.CreatePublicationUseCase
import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.model.PublicationEntity
import com.knowlet.domain.service.PublicationEntityFactory
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class CreatePublicationService(
    private val publicationRepositoryPort: PublicationRepositoryPort,
) : CreatePublicationUseCase {
    override fun createPublication(command: CreatePublicationCommand): PublicationEntity {
        validateBusinessRules(command)

        val publicationEntity =
            PublicationEntityFactory.create(
                name = command.name,
                description = command.description,
                authorId = command.authorId,
                demoId = command.demoId,
            )

        return publicationRepositoryPort.save(publicationEntity)
    }

    private fun validateBusinessRules(command: CreatePublicationCommand) {
        val exists = publicationRepositoryPort.existsByDemoId(command.demoId)

        if (exists) {
            throw PublicationAlreadyExistsException(
                "Publication with demo '${command.demoId}' already exists",
            )
        }
    }
}
