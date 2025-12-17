package com.knowlet.application.service

import com.knowlet.application.port.input.GetPublicationUseCase
import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.exception.PublicationNotFoundException
import com.knowlet.domain.model.PublicationEntity
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID


@Service
@Transactional(readOnly = true)
class GetPublicationService(
    private val publicationRepositoryPort: PublicationRepositoryPort
): GetPublicationUseCase {
    override fun getById(id: UUID): PublicationEntity? {
        return publicationRepositoryPort.findById(id)
            ?: throw PublicationNotFoundException("Publication with id $id not found")
    }

    override fun getAll(): List<PublicationEntity> {
        return publicationRepositoryPort.findAll()
    }

    override fun existsById(id: UUID): Boolean {
        return publicationRepositoryPort.existsById(id)
    }

    override fun getByAuthorId(authorId: UUID): List<PublicationEntity> {
        return publicationRepositoryPort.findByAuthorId(authorId)
    }
}
