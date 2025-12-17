package com.knowlet.domain.exception

/**
 * Base exception for domain layer
 */
open class DomainException(
    message: String,
) : RuntimeException(message)

class EntityNotFoundException(
    message: String,
) : DomainException(message)

class ValidationException(
    message: String,
) : DomainException(message)

class InvalidDemoEntityDataException(
    message: String,
    errors: MutableList<String>,
) : DomainException(message)

class InvalidPublicationEntityDataException(
    message: String,
    errors: MutableList<String>,
) : DomainException(message)
