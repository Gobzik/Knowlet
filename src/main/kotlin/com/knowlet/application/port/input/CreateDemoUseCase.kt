package com.knowlet.application.port.input

import com.knowlet.domain.model.Demo
import java.time.LocalDateTime

interface CreateDemoUseCase {
    fun createDemoEntity(command: CreateDemoEntityCommand): Demo

    data class CreateDemoEntityCommand(
        val description: String,
        val longDescription: String,
        val demoPath: String,
        val authIntegrated: Boolean = false,
        val createdAt: LocalDateTime = LocalDateTime.now(),
        val updatedAt: LocalDateTime = LocalDateTime.now(),
        val deletedAt: LocalDateTime? = null,
    )
}
