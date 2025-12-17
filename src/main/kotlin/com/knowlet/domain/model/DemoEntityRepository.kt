package com.knowlet.domain.model

import java.util.UUID

interface DemoEntityRepository {
    fun save(demoEntity: DemoEntity): DemoEntity

    fun findById(id: UUID): DemoEntity?

    fun findByDemoPath(demoPath: String): DemoEntity?

    fun existsByDemoPath(demoPath: String): Boolean

    fun findAll(): List<DemoEntity>

    fun existsById(id: UUID): Boolean

    fun deleteById(id: UUID)

    fun delete(demoEntity: DemoEntity)
}
