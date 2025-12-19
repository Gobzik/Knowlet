package com.knowlet.application.port.input

import com.knowlet.domain.model.DemoEntity
import java.util.UUID

interface UpdateDemoEntityUseCase {
    fun updateDemoEntity(command: UpdateDemoEntityCommand): DemoEntity
}

data class UpdateDemoEntityCommand(
    val id: UUID,
    val description: String? = null,
    val longDescription: String? = null,
    val demoPath: String? = null,
    val authIntegrated: Boolean? = null,
    val canInjectAuth: Boolean? = null,
)
