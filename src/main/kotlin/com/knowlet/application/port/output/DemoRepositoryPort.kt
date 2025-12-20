package com.knowlet.application.port.output

import com.knowlet.domain.model.Demo
import java.util.UUID

interface DemoRepositoryPort {
    fun save(Demo: Demo): Demo

    fun findById(id: UUID): Demo?

    fun existsById(id: UUID): Boolean

    fun findByDemoPath(demoPath: String): Demo?

    fun existsByDemoPath(demoPath: String): Boolean

    fun findAll(): List<Demo>

    fun deleteById(id: UUID)
}
