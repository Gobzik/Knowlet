package com.knowlet.application.service

import com.knowlet.application.port.input.ExampleUseCase
import com.knowlet.application.port.output.ExampleRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.exception.ValidationException
import com.knowlet.domain.model.ExampleEntity
import com.knowlet.domain.service.ExampleDomainService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

/**
 * Application service implementing use cases
 * Contains application logic and orchestrates domain objects
 * This is the "Application" layer in Clean Architecture
 *
 * Uses modern Kotlin patterns: expression bodies, null safety, elvis operator
 */
@Service
@Transactional(readOnly = true)
class ExampleService(
    private val repository: ExampleRepositoryPort
) : ExampleUseCase {

    @Transactional
    override fun createExample(name: String, description: String?): ExampleEntity {
        val entity = ExampleDomainService.validateAndCreate(name, description)

        if (!entity.isValid()) {
            throw ValidationException("Entity validation failed")
        }

        return repository.save(entity)
    }

    override fun getExampleById(id: String): ExampleEntity =
        repository.findById(id)
            ?: throw EntityNotFoundException("Example with id $id not found")

    override fun getAllExamples(): List<ExampleEntity> = repository.findAll()

    @Transactional
    override fun updateExample(id: String, name: String, description: String?): ExampleEntity {
        val existing = repository.findById(id)
            ?: throw EntityNotFoundException("Example with id $id not found")

        val updated = ExampleDomainService.validateAndCreate(name, description)
            .copy(id = existing.id)

        return repository.save(updated)
    }

    @Transactional
    override fun deleteExample(id: String) {
        if (!repository.existsById(id)) {
            throw EntityNotFoundException("Example with id $id not found")
        }
        repository.deleteById(id)
    }
}
