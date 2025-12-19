package com.knowlet.application.port.output

import com.knowlet.domain.model.DemoEntity
import org.springframework.context.annotation.Bean
import java.util.UUID


interface DemoEntityRepositoryPort {
    fun save(demoEntity: DemoEntity): DemoEntity
    fun findById(id: UUID): DemoEntity?
    fun existsById(id: UUID): Boolean
    fun findByDemoPath(demoPath: String): DemoEntity?
    fun existsByDemoPath(demoPath: String): Boolean
    fun findAll(): List<DemoEntity>
    fun deleteById(id: UUID)
}
