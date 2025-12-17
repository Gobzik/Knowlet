package com.knowlet.presentation.exception

import com.knowlet.domain.exception.DomainException
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.exception.ValidationException
import com.knowlet.presentation.dto.ErrorResponseDto
import jakarta.validation.ConstraintViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.context.request.WebRequest
import org.springframework.web.servlet.NoHandlerFoundException

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(NoHandlerFoundException::class)
    fun handleNoHandlerFoundException(
        ex: NoHandlerFoundException,
        request: WebRequest,
    ): ResponseEntity<ErrorResponseDto> {
        val errorResponse =
            ErrorResponseDto(
                status = HttpStatus.NOT_FOUND.value(),
                error = "Not Found",
                message =
                    "The requested endpoint '${ex.requestURL}' was not found." +
                        " Please check the URL and try again.",
                path = request.getDescription(false).removePrefix("uri="),
            )
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse)
    }

    @ExceptionHandler(EntityNotFoundException::class)
    fun handleEntityNotFoundException(
        ex: EntityNotFoundException,
        request: WebRequest,
    ): ResponseEntity<ErrorResponseDto> {
        val errorResponse =
            ErrorResponseDto(
                status = HttpStatus.NOT_FOUND.value(),
                error = "Entity Not Found",
                message = ex.message ?: "The requested entity was not found",
                path = request.getDescription(false).removePrefix("uri="),
            )
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse)
    }

    @ExceptionHandler(ValidationException::class)
    fun handleValidationException(
        ex: ValidationException,
        request: WebRequest,
    ): ResponseEntity<ErrorResponseDto> {
        val errorResponse =
            ErrorResponseDto(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Validation Error",
                message = ex.message ?: "Validation failed",
                path = request.getDescription(false).removePrefix("uri="),
            )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse)
    }

    @ExceptionHandler(DomainException::class)
    fun handleDomainException(
        ex: DomainException,
        request: WebRequest,
    ): ResponseEntity<ErrorResponseDto> {
        val errorResponse =
            ErrorResponseDto(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Domain Error",
                message = ex.message ?: "A domain error occurred",
                path = request.getDescription(false).removePrefix("uri="),
            )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleMethodArgumentNotValidException(
        ex: MethodArgumentNotValidException,
        request: WebRequest,
    ): ResponseEntity<ErrorResponseDto> {
        val errors = ex.bindingResult.fieldErrors.joinToString(", ") { "${it.field}: ${it.defaultMessage}" }
        val errorResponse =
            ErrorResponseDto(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Validation Error",
                message = errors,
                path = request.getDescription(false).removePrefix("uri="),
            )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse)
    }

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolationException(
        ex: ConstraintViolationException,
        request: WebRequest,
    ): ResponseEntity<ErrorResponseDto> {
        val errors = ex.constraintViolations.joinToString(", ") { "${it.propertyPath}: ${it.message}" }
        val errorResponse =
            ErrorResponseDto(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Validation Error",
                message = errors,
                path = request.getDescription(false).removePrefix("uri="),
            )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse)
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(
        ex: Exception,
        request: WebRequest,
    ): ResponseEntity<ErrorResponseDto> {
        val errorResponse =
            ErrorResponseDto(
                status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
                error = "Internal Server Error",
                message = ex.message ?: "An unexpected error occurred",
                path = request.getDescription(false).removePrefix("uri="),
            )
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse)
    }
}
