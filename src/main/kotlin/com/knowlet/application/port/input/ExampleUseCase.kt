package com.knowlet.application.port.input

import com.knowlet.domain.model.ExampleEntity

/**
 * Input port (Use Case interface)
 * Defines what the application can do (business operations)
 */
interface ExampleUseCase {
    fun createExample(name: String, description: String?): ExampleEntity
    fun getExampleById(id: String): ExampleEntity
    fun getAllExamples(): List<ExampleEntity>
    fun updateExample(id: String, name: String, description: String?): ExampleEntity
    fun deleteExample(id: String)
}
