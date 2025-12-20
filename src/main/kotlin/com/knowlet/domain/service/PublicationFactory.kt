package com.knowlet.domain.service

import com.knowlet.domain.exception.ValidationException
import com.knowlet.domain.model.Publication
import java.time.LocalDateTime
import java.util.UUID

class PublicationFactory {
    companion object {
        fun create(
            description: String,
            demoId: UUID,
            authorId: UUID,
            name: String,
        ): Publication {
            validate(description)

            return Publication(
                description = description,
                demoId = demoId,
                authorId = authorId,
                id = UUID.randomUUID(),
                createdAt = LocalDateTime.now(),
                deletedAt = null,
                name = name,
            )
        }

        fun validate(description: String) {
            val errors = mutableListOf<String>()

            if (description.isBlank()) {
                errors.add("Description must not be blank")
            }

            if (description.length > 255) {
                errors.add("Description too long")
            }

            if (errors.isNotEmpty()) {
                throw ValidationException(
                    message = "Invalid publication entity data",
                )
            }
        }
    }
}
