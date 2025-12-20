package com.knowlet.application.port.input

import com.knowlet.domain.model.Demo
import java.util.UUID

interface GetDemoUseCase {
    fun getById(id: UUID): Demo

    fun getByDemoPath(demoPath: String): Demo

    fun getAll(): List<Demo>

    fun existsById(id: UUID): Boolean

    fun existsByDemoPath(demoPath: String): Boolean
}
