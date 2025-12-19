package com.knowlet.application.port.input

import com.knowlet.domain.model.DemoEntity

interface CreateDemoEntityUseCase {
    fun createDemoEntity(command: CreateDemoEntityCommand): DemoEntity
}

data class CreateDemoEntityCommand(
    val description: String,
    val longDescription: String,
    val demoPath: String,
    val authIntegrated: Boolean = false,
    val canInjectAuth: Boolean = false,
)
