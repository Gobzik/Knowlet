package com.knowlet.domain.service

import com.knowlet.domain.exception.ValidationException
import com.knowlet.domain.model.ExampleEntity
import java.util.UUID

/**
 * Domain service for complex business logic that doesn't fit in a single entity
 * Domain services contain business logic that involves multiple entities or complex rules
 *
 * Using Kotlin 'object' for stateless singleton (no framework dependency)
 * Uses modern Kotlin patterns: require, takeIf, takeUnless, extension functions
 */
object ExampleDomainService {
    private const val MAX_NAME_LENGTH = 100
    private const val MAX_DESCRIPTION_LENGTH = 1000

    fun validateAndCreate(name: String, description: String?): ExampleEntity {
        require(name.isNotBlank()) {
            "Name cannot be blank"
        }

        require(name.length <= MAX_NAME_LENGTH) {
            "Name cannot exceed $MAX_NAME_LENGTH characters"
        }

        description?.takeIf { it.length > MAX_DESCRIPTION_LENGTH }?.let {
            throw ValidationException("Description cannot exceed $MAX_DESCRIPTION_LENGTH characters")
        }

        return ExampleEntity(
            id = UUID.randomUUID().toString(),
            name = name.trim(),
            description = description?.trim()
        )
    }
}
