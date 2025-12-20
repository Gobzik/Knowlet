package com.knowlet.presentation.dto

import com.knowlet.application.port.input.CreatePublicationUseCase.CreatePublicationCommand
import com.knowlet.application.port.input.UpdatePublicationCommand
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.util.UUID

data class CreatePublicationRequest(
    @field:NotBlank(message = "Name cannot be blank")
    val name: String,
    @field:NotBlank(message = "Description cannot be blank")
    val description: String,
    @field:NotNull(message = "Author ID cannot be null")
    var authorId: UUID,
    @field:NotNull(message = "Demo ID cannot be null")
    var demoId: UUID,
) {
    fun toCommand(): CreatePublicationCommand =
        CreatePublicationCommand(
            name = name,
            description = description,
            authorId = authorId,
            demoId = demoId,
        )
}

data class UpdatePublicationRequest(
    val name: String? = null,
    val description: String? = null,
    val authorId: UUID? = null,
    val demoId: UUID? = null,
) {
    fun toCommand(id: UUID): UpdatePublicationCommand =
        UpdatePublicationCommand(
            id = id,
            name = name,
            description = description,
            authorId = authorId,
            demoId = demoId,
        )
}
