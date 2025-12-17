package com.knowlet.application.port.input

import java.util.UUID

interface DeleteDemoEntityUseCase {
    fun deleteDemoEntity(command: DeleteDemoEntityCommand)
}

data class DeleteDemoEntityCommand(
    val id: UUID,
)
