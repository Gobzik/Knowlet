package com.knowlet.infrastructure.persistence.repository

import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.model.PublicationEntity
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class PublicationRepositoryPortAdapter(
    private val publicationEntityRepository: PublicationEntityRepositoryImpl
) : PublicationRepositoryPort {

    override fun save(publication: PublicationEntity): PublicationEntity {
        return publicationEntityRepository.save(publication)
    }

    override fun findById(id: UUID): PublicationEntity? {
        return publicationEntityRepository.findById(id)
    }

    override fun existsById(id: UUID): Boolean {
        return publicationEntityRepository.existsById(id)
    }

    override fun findAll(): List<PublicationEntity> {
        return publicationEntityRepository.findAll()
    }

    override fun update(publication: PublicationEntity): PublicationEntity {
        return publicationEntityRepository.update(publication)
    }

    override fun findByAuthorId(authorId: UUID): List<PublicationEntity> {
        return publicationEntityRepository.findByAuthorId(authorId)
    }

    override fun existsByDemoId(demoId: UUID): Boolean {
        return publicationEntityRepository.existsByDemoId(demoId)
    }

    override fun deleteById(id: UUID) {
        publicationEntityRepository.deleteById(id)
    }
}
