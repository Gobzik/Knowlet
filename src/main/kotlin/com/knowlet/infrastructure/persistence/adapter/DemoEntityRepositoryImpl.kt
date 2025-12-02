package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.model.DemoEntityRepository
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class DemoEntityRepositoryImpl() : DemoEntityRepository {

    private val storage = mutableMapOf<UUID, DemoEntity>()

    override fun save(demoEntity: DemoEntity): DemoEntity {
        storage[demoEntity.id] = demoEntity
        return demoEntity
    }

    override fun findById(id: UUID): DemoEntity? {
        return storage[id]
    }

    override fun findByDemoPath(demoPath: String): DemoEntity? {
        return storage.values.find { it.demoPath == demoPath }
    }

    override fun existsByDemoPath(demoPath: String): Boolean {
        return storage.values.any { it.demoPath == demoPath }
    }

}
