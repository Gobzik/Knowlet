package com.knowlet.infrastructure.persistence.repository

import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.model.PublicationEntity
import com.knowlet.domain.model.PublicationEntityRepository
import com.knowlet.infrastructure.persistence.mapper.PublicationMapper
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Component
import java.util.UUID


@Component
class PublicationEntityRepositoryImpl(
    private val jpaRepository: PublicationEntityJpaRepository
): PublicationEntityRepository {
    override fun save(publicationEntity: PublicationEntity): PublicationEntity {
        val jpaEntity = PublicationMapper.toJpa(publicationEntity)
        val saveEntity = jpaRepository.save(jpaEntity)
        return PublicationMapper.toDomain(saveEntity)
    }

    override fun findById(id: UUID): PublicationEntity? {
        return jpaRepository.findById(id)
            .map { PublicationMapper.toDomain(it) }
            .orElse(null)
    }

    override fun findAll(): List<PublicationEntity> {
        return jpaRepository.findAll().map { PublicationMapper.toDomain(it) }
    }

    override fun existsById(id: UUID): Boolean {
        return jpaRepository.existsById(id)
    }

    override fun deleteById(id: UUID) {
        jpaRepository.deleteById(id)
    }
}
