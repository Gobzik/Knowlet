package com.knowlet.application.port.input

import java.util.UUID

interface DeleteDemoEntityUseCase {
    fun deleteById(id: UUID): Boolean
    fun deleteByDemoPath(demoPath: String): Boolean
}
