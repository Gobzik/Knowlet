package com.knowlet.domain.service

import com.knowlet.domain.exception.InvalidDemoEntityDataException
import com.knowlet.domain.model.DemoEntity
import java.util.UUID

class DemoEntityFactory {
    companion object {
        fun create(
            description: String,
            longDescription: String,
            demoPath: String,
            authIntegrated: Boolean = false,
            canInjectAuth: Boolean = false,
        ): DemoEntity {
            validate(description, longDescription, demoPath)

            return DemoEntity(
                id = UUID.randomUUID(),
                description = description,
                longDescription = longDescription,
                demoPath = demoPath,
                authIntegrated = authIntegrated,
                canInjectAuth = canInjectAuth,
            )
        }

        private fun validate(
            description: String,
            longDescription: String,
            demoPath: String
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

            if (demoPath.isBlank()) {
                errors.add("Demo path must not be blank")
            }
            if (demoPath.length > 500) {
                errors.add("Demo path must not exceed 500 characters")
            }
            if (!demoPath.contains("://")) {
                errors.add("Demo path must be a valid S3 path")
            }

            if (errors.isNotEmpty()) {
                throw InvalidDemoEntityDataException(
                    message = "Invalid demo entity data",
                    errors = errors
                )
            }
        }

        fun reconstitute(
            id: UUID,
            description: String,
            longDescription: String,
            demoPath: String,
            authIntegrated: Boolean = false,
            canInjectAuth: Boolean = false,
            ): DemoEntity {

            return DemoEntity(
                id = id,
                description = description,
                longDescription = longDescription,
                demoPath = demoPath,
                authIntegrated = authIntegrated,
                canInjectAuth = canInjectAuth,
            )
        }
    }
}
