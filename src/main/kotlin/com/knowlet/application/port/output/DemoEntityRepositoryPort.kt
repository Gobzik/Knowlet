package com.knowlet.application.port.output

import com.knowlet.domain.model.DemoEntity
import java.util.UUID

interface DemoEntityRepositoryPort {

    fun save(demoEntity: DemoEntity): DemoEntity
    fun findById(id: UUID): DemoEntity?
    fun findByDemoPath(demoPath: String): DemoEntity?
    fun existsByDemoPath(demoPath: String): Boolean
}
