package com.knowlet.domain.service

import com.knowlet.domain.exception.ValidationException
import com.knowlet.domain.model.DemoEntity
import java.time.LocalDateTime
import java.util.UUID

class DemoEntityFactory {
    companion object {
        fun create(
            description: String,
            longDescription: String,
            demoPath: String? = null,
            authIntegrated: Boolean = false,
            createdAt: LocalDateTime = LocalDateTime.now(),
            updatedAt: LocalDateTime = LocalDateTime.now(),
            deletedAt: LocalDateTime? = null,

            ): DemoEntity {
            validate(description, longDescription)

            return DemoEntity(
                id = UUID.randomUUID(),
                description = description,
                longDescription = longDescription,
                demoPath = demoPath,
                authIntegrated = authIntegrated,
                createdAt = createdAt,
                updatedAt = updatedAt,
                deletedAt = deletedAt,
            )
        }

        private fun validate(
            description: String,
            longDescription: String,
        ) {
            val errors = mutableListOf<String>()

            if (description.isBlank()) {
                errors.add("Description must not be blank")
            }
            if (description.length > 255) {
                errors.add("Description too long")
            }

            if (longDescription.isBlank()) {
                errors.add("Long description must not be blank")
            }
            if (longDescription.length > 5000) {
                errors.add("Long description must not exceed 5000 characters")
            }

            if (errors.isNotEmpty()) {
                throw ValidationException(
                    message = "Invalid demo entity data"
                )
            }
        }
    }
}
