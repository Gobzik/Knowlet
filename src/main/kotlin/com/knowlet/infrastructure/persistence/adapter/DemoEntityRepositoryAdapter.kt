package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.model.DemoEntity
import com.knowlet.infrastructure.persistence.mapper.DemoEntityMapper
import com.knowlet.infrastructure.persistence.repository.DemoEntityJpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class DemoEntityRepositoryAdapter(
    private val demoEntityJpaRepository: DemoEntityJpaRepository,
    private val demoEntityMapper: DemoEntityMapper
): DemoEntityRepositoryPort {
    override fun save(demoEntity: DemoEntity): DemoEntity {
        val jpaEntity = demoEntityMapper.toJpa(demoEntity)
        val savedEntity = demoEntityJpaRepository.save(jpaEntity)
        return demoEntityMapper.toDomain(savedEntity)
    }

    override fun findById(id: UUID): DemoEntity? {
        return demoEntityJpaRepository.findById(id)
            .map { demoEntityMapper.toDomain(it) }
            .orElse(null)
    }

    override fun existsById(id: UUID): Boolean {
        return demoEntityJpaRepository.existsById(id)
    }

    override fun findByDemoPath(demoPath: String): DemoEntity? {
        return demoEntityJpaRepository.findByDemoPath(demoPath)
            ?.let { demoEntityMapper.toDomain(it) }
    }

    override fun existsByDemoPath(demoPath: String): Boolean {
        return demoEntityJpaRepository.existsByDemoPath(demoPath)
    }

    override fun findAll(): List<DemoEntity> {
        return demoEntityJpaRepository.findAll()
            .map { demoEntityMapper.toDomain(it) }
    }

    override fun deleteById(id: UUID) {
        demoEntityJpaRepository.deleteById(id)
    }
}
