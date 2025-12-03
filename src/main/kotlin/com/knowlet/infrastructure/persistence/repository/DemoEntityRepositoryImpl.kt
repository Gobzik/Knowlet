package com.knowlet.infrastructure.persistence.repository

import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.model.DemoEntityRepository
import com.knowlet.infrastructure.persistence.mapper.DemoEntityMapper
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class DemoEntityRepositoryImpl(
    private val jpaRepository: DemoEntityJpaRepository
) : DemoEntityRepository {

    override fun save(demoEntity: DemoEntity): DemoEntity {
        val jpaEntity = DemoEntityMapper.toJpa(demoEntity)
        val savedEntity = jpaRepository.save(jpaEntity)
        return DemoEntityMapper.toDomain(savedEntity)
    }

    override fun findById(id: UUID): DemoEntity? {
        return jpaRepository.findById(id)
            .map { DemoEntityMapper.toDomain(it) }
            .orElse(null)
    }

    override fun findByDemoPath(demoPath: String): DemoEntity? {
        return jpaRepository.findByDemoPath(demoPath)
            ?.let { DemoEntityMapper.toDomain(it) }
    }

    override fun existsByDemoPath(demoPath: String): Boolean {
        return jpaRepository.existsByDemoPath(demoPath)
    }

    override fun findAll(): List<DemoEntity> {
        return jpaRepository.findAll().map { DemoEntityMapper.toDomain(it) }
    }

    override fun existsById(id: UUID): Boolean {
        return jpaRepository.existsById(id)
    }

    override fun deleteById(id: UUID) {
        return jpaRepository.deleteById(id)
    }

    override fun delete(demoEntity: DemoEntity) {
        val jpaEntity = DemoEntityMapper.toJpa(demoEntity)
        jpaRepository.delete(jpaEntity)
    }

}
