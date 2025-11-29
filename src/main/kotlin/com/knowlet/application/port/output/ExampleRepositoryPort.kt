package com.knowlet.application.port.output

import com.knowlet.domain.model.ExampleEntity

/**
 * Output port (Repository interface)
 * Defines what data operations are needed (abstraction)
 * Implemented by infrastructure layer
 */
interface ExampleRepositoryPort {
    fun save(entity: ExampleEntity): ExampleEntity
    fun findById(id: String): ExampleEntity?
    fun findAll(): List<ExampleEntity>
    fun deleteById(id: String)
    fun existsById(id: String): Boolean
}
