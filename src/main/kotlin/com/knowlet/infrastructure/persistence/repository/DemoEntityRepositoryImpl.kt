package com.knowlet.infrastructure.persistence.repository

import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.model.DemoEntityRepository
import com.knowlet.infrastructure.persistence.mapper.DemoEntityMapper
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class DemoEntityRepositoryImpl(
    private val jpaRepository: DemoEntityJpaRepository,
) : DemoEntityRepository {
    override fun save(demoEntity: DemoEntity): DemoEntity {
        val jpaEntity = DemoEntityMapper.toJpa(demoEntity)
        val savedEntity = jpaRepository.save(jpaEntity)
        return DemoEntityMapper.toDomain(savedEntity)
    }

    override fun findById(id: UUID): DemoEntity? =
        jpaRepository
            .findById(id)
            .map { DemoEntityMapper.toDomain(it) }
            .orElse(null)

    override fun findByDemoPath(demoPath: String): DemoEntity? =
        jpaRepository
            .findByDemoPath(demoPath)
            ?.let { DemoEntityMapper.toDomain(it) }

    override fun existsByDemoPath(demoPath: String): Boolean = jpaRepository.existsByDemoPath(demoPath)

    override fun findAll(): List<DemoEntity> = jpaRepository.findAll().map { DemoEntityMapper.toDomain(it) }

    override fun existsById(id: UUID): Boolean = jpaRepository.existsById(id)

    override fun deleteById(id: UUID) = jpaRepository.deleteById(id)

    override fun delete(demoEntity: DemoEntity) {
        val jpaEntity = DemoEntityMapper.toJpa(demoEntity)
        jpaRepository.delete(jpaEntity)
    }
}
