package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.application.port.output.ExampleRepositoryPort
import com.knowlet.domain.model.ExampleEntity
import com.knowlet.infrastructure.persistence.mapper.ExampleMapper.toDomainEntity
import com.knowlet.infrastructure.persistence.mapper.ExampleMapper.toJpaEntity
import com.knowlet.infrastructure.persistence.repository.ExampleJpaRepository
import org.springframework.stereotype.Component
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.util.*

/**
 * Adapter implementing the output port (Repository Port)
 * This is the "Infrastructure" layer adapter in Hexagonal Architecture
 *
 * Responsibilities:
 * - Implements the output port interface
 * - Converts between domain entities and persistence entities
 * - Handles database operations
 *
 * Uses modern Kotlin patterns: extension functions, null safety, expression bodies
 */
@Component
@Transactional
class ExampleRepositoryAdapter(
    private val jpaRepository: ExampleJpaRepository
) : ExampleRepositoryPort {

    override fun save(entity: ExampleEntity): ExampleEntity {
        val existingJpa = jpaRepository.findById(UUID.fromString(entity.id)).orElse(null)

        val jpaEntity = existingJpa?.copy(
            name = entity.name,
            description = entity.description,
            updatedAt = LocalDateTime.now()
        ) ?: entity.toJpaEntity()

        return jpaRepository.save(jpaEntity).toDomainEntity()
    }

    override fun findById(id: String): ExampleEntity? =
        jpaRepository.findById(UUID.fromString(id))
            .map { it.toDomainEntity() }
            .orElse(null)

    override fun findAll(): List<ExampleEntity> =
        jpaRepository.findAll().map { it.toDomainEntity() }

    override fun deleteById(id: String) {
        jpaRepository.deleteById(UUID.fromString(id))
    }

    override fun existsById(id: String): Boolean =
        jpaRepository.existsById(UUID.fromString(id))
}
