package com.knowlet.application.port.input

import com.knowlet.domain.model.DemoEntity
import java.util.UUID

interface GetDemoEntityUseCase {
    fun getById(id: UUID): DemoEntity
    fun getByDemoPath(demoPath: String): DemoEntity
    fun getAll(): List<DemoEntity>
    fun existsById(id: UUID): Boolean
    fun existsByDemoPath(demoPath: String): Boolean
}
