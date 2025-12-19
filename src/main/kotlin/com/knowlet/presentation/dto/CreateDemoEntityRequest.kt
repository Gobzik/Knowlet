package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.application.port.input.CreateDemoEntityCommand
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateDemoEntityRequest(

    @field:NotBlank(message = "Description is required")
    @field:Size(min = 1, max = 255, message = "Description must be between 1 and 255 characters")
    @param:JsonProperty("description")
    val description: String,

    @field:NotBlank(message = "Long description is required")
    @field:Size(min = 1, max = 5000, message = "Long description must be between 1 and 5000 characters")
    @param:JsonProperty("long_description")
    val longDescription: String,

    @field:NotBlank(message = "Demo path is required")
    @field:Size(min = 1, max = 500, message = "Demo path must be between 1 and 500 characters")
    @param:JsonProperty("demo_path")
    val demoPath: String,

    @param:JsonProperty("auth_integrated")
    val authIntegrated: Boolean = false,

    @param:JsonProperty("can_inject_auth")
    val canInjectAuth: Boolean = false,
) {
    fun toCommand(): CreateDemoEntityCommand {
        return CreateDemoEntityCommand(
            description = description,
            longDescription = longDescription,
            demoPath = demoPath,
            authIntegrated = authIntegrated,
            canInjectAuth = canInjectAuth
        )
    }
}
