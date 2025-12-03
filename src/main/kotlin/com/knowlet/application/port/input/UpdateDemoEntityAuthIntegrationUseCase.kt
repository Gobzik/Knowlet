package com.knowlet.application.port.input

import com.knowlet.domain.model.DemoEntity
import java.util.UUID

interface UpdateDemoEntityAuthIntegrationUseCase {
    fun execute(command: UpdateDemoEntityAuthCommand): DemoEntity

    fun updateAuthIntegration(
        id: UUID,
        authIntegrated: Boolean,
        canInjectAuth: Boolean,
        ): DemoEntity {

        val command = UpdateDemoEntityAuthCommand(id, authIntegrated, canInjectAuth)
        return execute(command)
    }
}

data class UpdateDemoEntityAuthCommand(
    val id: UUID,
    val authIntegrated: Boolean,
    val canInjectAuth: Boolean,
) {
    init {
        if (canInjectAuth && !authIntegrated) {
            throw IllegalArgumentException(
                "Cannot set canInjectAuth=true when authIntegrated=false. " +
                    "Authentication must be integrated to inject credentials."
            )
        }
    }
}
