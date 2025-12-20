package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.application.port.output.DemoRepositoryPort
import com.knowlet.domain.model.Demo
import com.knowlet.infrastructure.persistence.mapper.DemoMapper
import com.knowlet.infrastructure.persistence.repository.DemoEntityJpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
class DemoRepositoryAdapter(
    private val demoEntityJpaRepository: DemoEntityJpaRepository,
    private val demoMapper: DemoMapper,
) : DemoRepositoryPort {
    override fun save(demo: Demo): Demo {
        val jpaEntity = demoMapper.toJpa(demo)
        val savedEntity = demoEntityJpaRepository.save(jpaEntity)
        return demoMapper.toDomain(savedEntity)
    }

    override fun findById(id: UUID): Demo? =
        demoEntityJpaRepository
            .findById(id)
            .map { demoMapper.toDomain(it) }
            .orElse(null)

    override fun existsById(id: UUID): Boolean = demoEntityJpaRepository.existsById(id)

    override fun findByDemoPath(demoPath: String): Demo? =
        demoEntityJpaRepository
            .findByDemoPath(demoPath)
            ?.let { demoMapper.toDomain(it) }

    override fun existsByDemoPath(demoPath: String): Boolean = demoEntityJpaRepository.existsByDemoPath(demoPath)

    override fun findAll(): List<Demo> =
        demoEntityJpaRepository
            .findAll()
            .map { demoMapper.toDomain(it) }

    override fun deleteById(id: UUID) {
        demoEntityJpaRepository.deleteById(id)
    }
}
