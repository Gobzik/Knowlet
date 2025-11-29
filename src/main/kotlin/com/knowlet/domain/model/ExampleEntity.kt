package com.knowlet.domain.model

/**
 * Example domain entity
 * Domain entities should contain only business logic, no framework dependencies
 */
data class ExampleEntity(
    val id: String,
    val name: String,
    val description: String?
) {
    fun isValid(): Boolean {
        return name.isNotBlank()
    }
}
