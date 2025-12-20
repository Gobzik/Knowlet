package com.knowlet.domain.exception

open class DomainException(
    message: String,
) : RuntimeException(message)

class EntityNotFoundException(
    message: String,
) : DomainException(message)

class ValidationException(
    message: String,
) : DomainException(message)

class EntityAlreadyExistsException(
    message: String,
) : DomainException(message)
