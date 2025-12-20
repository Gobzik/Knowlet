package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.model.PublicationEntity
import com.knowlet.infrastructure.persistence.mapper.PublicationEntityMapper
import com.knowlet.infrastructure.persistence.repository.PublicationEntityJpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class PublicationRepositoryAdapter(
    private val publicationEntityJpaRepository: PublicationEntityJpaRepository,
    private val publicationEntityMapper: PublicationEntityMapper
): PublicationRepositoryPort {
    override fun save(publicationEntity: PublicationEntity): PublicationEntity {
        val jpaEntity = publicationEntityMapper.toJpa(publicationEntity)
        val savedEntity = publicationEntityJpaRepository.save(jpaEntity)
        return publicationEntityMapper.toDomain(savedEntity)
    }

    override fun findById(id: UUID): PublicationEntity? {
        return publicationEntityJpaRepository.findById(id)
            .map { publicationEntityMapper.toDomain(it) }
            .orElse(null)
    }

    override fun findAll(): List<PublicationEntity> {
        return publicationEntityJpaRepository.findAll()
            .map { publicationEntityMapper.toDomain(it) }
    }

    override fun existsById(id: UUID): Boolean {
        return publicationEntityJpaRepository.existsById(id)
    }

    override fun deleteById(id: UUID) {
        publicationEntityJpaRepository.deleteById(id)
    }

    override fun update(publication: PublicationEntity): PublicationEntity {
        return save(publication)
    }

    override fun findByAuthorId(authorId: UUID): List<PublicationEntity> {
        return publicationEntityJpaRepository.findByAuthorId(authorId)
            .map { publicationEntityMapper.toDomain(it) }
    }

    override fun existsByDemoId(demoId: UUID): Boolean {
        return publicationEntityJpaRepository.existsByDemoId(demoId)
    }
}
