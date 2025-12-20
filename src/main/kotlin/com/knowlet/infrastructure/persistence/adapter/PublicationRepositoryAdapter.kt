package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.model.Publication
import com.knowlet.infrastructure.persistence.mapper.PublicationEntityMapper
import com.knowlet.infrastructure.persistence.repository.PublicationEntityJpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class PublicationRepositoryAdapter(
    private val publicationEntityJpaRepository: PublicationEntityJpaRepository,
    private val publicationEntityMapper: PublicationEntityMapper,
) : PublicationRepositoryPort {
    override fun save(publication: Publication): Publication {
        val jpaEntity = publicationEntityMapper.toJpa(publication)
        val savedEntity = publicationEntityJpaRepository.save(jpaEntity)
        return publicationEntityMapper.toDomain(savedEntity)
    }

    override fun findById(id: UUID): Publication? =
        publicationEntityJpaRepository
            .findById(id)
            .map { publicationEntityMapper.toDomain(it) }
            .orElse(null)

    override fun findAll(): List<Publication> =
        publicationEntityJpaRepository
            .findAll()
            .map { publicationEntityMapper.toDomain(it) }

    override fun existsById(id: UUID): Boolean = publicationEntityJpaRepository.existsById(id)

    override fun deleteById(id: UUID) {
        publicationEntityJpaRepository.deleteById(id)
    }

    override fun update(publication: Publication): Publication = save(publication)

    override fun findByAuthorId(authorId: UUID): List<Publication> =
        publicationEntityJpaRepository
            .findByAuthorId(authorId)
            .map { publicationEntityMapper.toDomain(it) }

    override fun existsByDemoId(demoId: UUID): Boolean = publicationEntityJpaRepository.existsByDemoId(demoId)
}
