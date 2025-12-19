package com.knowlet.application.port.input

import com.knowlet.domain.model.DemoEntity
import java.time.LocalDateTime

interface CreateDemoEntityUseCase {
    fun createDemoEntity(command: CreateDemoEntityCommand): DemoEntity
}

data class CreateDemoEntityCommand(
    val description: String,
    val longDescription: String,
    val demoPath: String,
    val authIntegrated: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now(),
    val deletedAt: LocalDateTime? = null,
)
