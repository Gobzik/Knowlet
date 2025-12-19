package com.knowlet.domain.exception

import java.util.UUID

/**
 * Base exception for domain layer
 */
open class DomainException(message: String) : RuntimeException(message)

class EntityNotFoundException(message: String) : DomainException(message)
class ValidationException(message: String) : DomainException(message)
class InvalidDemoEntityDataException(message: String) : DomainException(message)
class DemoEntityAlreadyExistsException(message: String): DomainException(message)
class DemoEntityNotFoundException (message: String): DomainException(message) {
    companion object {
        fun byId(entityId: UUID): DemoEntityNotFoundException {
            return DemoEntityNotFoundException(
                message = "Demo entity with ID '$entityId' not found",
            )
        }

        fun byDemoPath(demoPath: String): DemoEntityNotFoundException {
            return DemoEntityNotFoundException(
                message = "Demo entity with path '$demoPath' not found",
            )
        }
    }
}
