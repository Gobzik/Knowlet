package com.knowlet.presentation.mapper

import com.knowlet.domain.model.ExampleEntity
import com.knowlet.presentation.dto.ExampleResponseDto

/**
 * Mapper between domain entities and DTOs
 * Uses extension functions for more idiomatic Kotlin
 */
object ExampleMapper {
    fun ExampleEntity.toResponseDto(): ExampleResponseDto = ExampleResponseDto(
        id = id,
        name = name,
        description = description
    )

    fun List<ExampleEntity>.toResponseDtoList(): List<ExampleResponseDto> = map { it.toResponseDto() }
}
