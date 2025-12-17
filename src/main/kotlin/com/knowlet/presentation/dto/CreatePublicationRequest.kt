package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.application.port.input.CreatePublicationCommand
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.util.UUID

data class CreatePublicationRequest(

    @field:NotBlank(message = "Name is required")
    @field:Size(min = 1, max = 50, message = "Name must between 1 and 50 characters")
    @param:JsonProperty("name")
    val name: String,

    @field:NotBlank(message = "Description is required")
    @field:Size(min = 10, max = 255, message = "Description must between 1 and 255 characters")
    @param:JsonProperty("description")
    val description: String,

    @field:NotBlank(message = "Author id is required")
    @param:JsonProperty("author_id")
    val authorId: UUID,

    @field:NotBlank(message = "Demo id is required")
    @param:JsonProperty("demo_id")
    val demoId: UUID,
) {
    fun toCommand(): CreatePublicationCommand {
        return CreatePublicationCommand(
            name = name,
            description = description,
            authorId = authorId,
            demoId = demoId,
        )
    }
}
