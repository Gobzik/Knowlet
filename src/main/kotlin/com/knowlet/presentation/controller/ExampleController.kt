package com.knowlet.presentation.controller

import com.knowlet.application.port.input.ExampleUseCase
import com.knowlet.presentation.dto.ExampleRequestDto
import com.knowlet.presentation.dto.ExampleResponseDto
import com.knowlet.presentation.mapper.ExampleMapper.toResponseDto
import com.knowlet.presentation.mapper.ExampleMapper.toResponseDtoList
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.net.URI

/**
 * REST Controller (Presentation Layer)
 * Handles HTTP requests and responses
 * Uses modern Kotlin patterns: extension functions, data classes, null safety
 */
@RestController
@RequestMapping("/api/v1/examples")
class ExampleController(
    private val exampleUseCase: ExampleUseCase
) {

    @PostMapping
    fun createExample(@Valid @RequestBody request: ExampleRequestDto): ResponseEntity<ExampleResponseDto> {
        val entity = exampleUseCase.createExample(request.name, request.description)
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .location(URI.create("/api/v1/examples/${entity.id}"))
            .body(entity.toResponseDto())
    }

    @GetMapping("/{id}")
    fun getExampleById(@PathVariable id: String): ResponseEntity<ExampleResponseDto> =
        ResponseEntity.ok(exampleUseCase.getExampleById(id).toResponseDto())

    @GetMapping
    fun getAllExamples(): ResponseEntity<List<ExampleResponseDto>> =
        ResponseEntity.ok(exampleUseCase.getAllExamples().toResponseDtoList())

    @PutMapping("/{id}")
    fun updateExample(
        @PathVariable id: String,
        @Valid @RequestBody request: ExampleRequestDto
    ): ResponseEntity<ExampleResponseDto> =
        ResponseEntity.ok(
            exampleUseCase.updateExample(id, request.name, request.description).toResponseDto()
        )

    @DeleteMapping("/{id}")
    fun deleteExample(@PathVariable id: String): ResponseEntity<Void> {
        exampleUseCase.deleteExample(id)
        return ResponseEntity.noContent().build()
    }
}
