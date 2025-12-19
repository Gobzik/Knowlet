package com.knowlet.application.port.input

import com.knowlet.domain.model.DemoEntity
import java.util.UUID

interface UpdateDemoEntityAuthIntegrationUseCase {
    fun execute(command: UpdateDemoEntityAuthCommand): DemoEntity
}

data class UpdateDemoEntityAuthCommand(
    val id: UUID,
    val authIntegrated: Boolean,
    val canInjectAuth: Boolean,
)
