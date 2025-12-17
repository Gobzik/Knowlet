package com.knowlet.infrastructure.persistence.repository

import com.knowlet.domain.model.PublicationEntity
import com.knowlet.domain.model.PublicationEntityRepository
import com.knowlet.infrastructure.persistence.mapper.PublicationMapper
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class PublicationEntityRepositoryImpl(
    private val jpaRepository: PublicationEntityJpaRepository,
) : PublicationEntityRepository {
    override fun save(publicationEntity: PublicationEntity): PublicationEntity {
        val jpaEntity = PublicationMapper.toJpa(publicationEntity)
        val saveEntity = jpaRepository.save(jpaEntity)
        return PublicationMapper.toDomain(saveEntity)
    }

    override fun findById(id: UUID): PublicationEntity? =
        jpaRepository
            .findById(id)
            .map { PublicationMapper.toDomain(it) }
            .orElse(null)

    override fun findAll(): List<PublicationEntity> = jpaRepository.findAll().map { PublicationMapper.toDomain(it) }

    override fun existsById(id: UUID): Boolean = jpaRepository.existsById(id)

    override fun deleteById(id: UUID) {
        jpaRepository.deleteById(id)
    }

    override fun update(publication: PublicationEntity): PublicationEntity {
        return save(publication)
    }

    override fun findByAuthorId(authorId: UUID): List<PublicationEntity> {
        return jpaRepository.findByAuthorId(authorId)
            .map { PublicationMapper.toDomain(it) }
    }

    override fun existsByDemoId(demoId: UUID): Boolean {
        return jpaRepository.existsByDemoId(demoId)
    }
}
