package com.knowlet.application.service

import com.knowlet.application.port.input.CreatePublicationCommand
import com.knowlet.application.port.input.CreatePublicationUseCase
import com.knowlet.application.port.input.DeletePublicationCommand
import com.knowlet.application.port.input.DeletePublicationUseCase
import com.knowlet.application.port.input.GetPublicationUseCase
import com.knowlet.application.port.input.UpdatePublicationCommand
import com.knowlet.application.port.input.UpdatePublicationUseCase
import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.exception.EntityAlreadyExistsException
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.PublicationEntity
import com.knowlet.domain.service.PublicationEntityFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
@Transactional
class PublicationEntityService(
    private val publicationRepositoryPort: PublicationRepositoryPort
) : CreatePublicationUseCase,
    GetPublicationUseCase,
    UpdatePublicationUseCase,
    DeletePublicationUseCase {
    override fun createPublication(command: CreatePublicationCommand): PublicationEntity {
        validatePublicationUnique(command.demoId)

        val publicationEntity = PublicationEntityFactory.create(
            name = command.name,
            description = command.description,
            authorId = command.authorId,
            demoId = command.demoId
        )

        return publicationRepositoryPort.save(publicationEntity)
    }

    @Transactional(readOnly = true)
    override fun getById(id: UUID): PublicationEntity {
        return publicationRepositoryPort.findById(id)
            ?: throw EntityNotFoundException(
                "Publication with id: $id does not exist"
            )
    }

    @Transactional(readOnly = true)
    override fun getAll(): List<PublicationEntity> = publicationRepositoryPort.findAll()

    @Transactional(readOnly = true)
    override fun existsById(id: UUID): Boolean = publicationRepositoryPort.existsById(id)

    @Transactional(readOnly = true)
    override fun getByAuthorId(authorId: UUID): List<PublicationEntity> = publicationRepositoryPort.findByAuthorId(authorId)

    override fun deletePublication(command: DeletePublicationCommand) {
        val publicationId = command.id

        if (!publicationRepositoryPort.existsById(publicationId)) {
            throw EntityNotFoundException(
                "Publication with id: $publicationId does not exist"
            )
        }

        publicationRepositoryPort.deleteById(publicationId)
    }

    private fun validatePublicationUnique(demoId: UUID) {
        if (publicationRepositoryPort.existsByDemoId(demoId)) {
            throw EntityAlreadyExistsException(
                "Publication with demo '$demoId' already exists"
            )
        }
    }

    override fun updatePublication(command: UpdatePublicationCommand): PublicationEntity {
        val existingPublication = getById(command.id)

        command.demoId?.let { newDemoId ->
            if (newDemoId != existingPublication.demoId) {
                validatePublicationUnique(newDemoId)
            }
        }

        val updatedPublication = existingPublication.copy(
            name = command.name ?: existingPublication.name,
            description = command.description ?: existingPublication.description,
            authorId = command.authorId ?: existingPublication.authorId,
            demoId = command.demoId ?: existingPublication.demoId,
        )

        return publicationRepositoryPort.save(updatedPublication)
    }
}
