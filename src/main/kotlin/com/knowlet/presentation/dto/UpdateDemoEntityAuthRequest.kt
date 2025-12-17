package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.application.port.input.UpdateDemoEntityAuthCommand
import jakarta.validation.constraints.NotNull
import java.util.UUID

data class UpdateDemoEntityAuthRequest(

    @field:NotNull(message = "auth_integrated is required")
    @param:JsonProperty("auth_integrated")
    var authIntegrated: Boolean,

    @field:NotNull(message = "can_inject_auth is required")
    @param:JsonProperty("can_inject_auth")
    var canInjectAuth: Boolean,
) {
    fun toCommand(id: UUID): UpdateDemoEntityAuthCommand {
        return UpdateDemoEntityAuthCommand(
            id = id,
            authIntegrated = authIntegrated,
            canInjectAuth = canInjectAuth,
        )
    }
}
