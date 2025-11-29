package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.ExampleEntity
import com.knowlet.infrastructure.persistence.entity.ExampleJpaEntity
import java.util.*

/**
 * Mapper between domain entities and JPA entities
 * This adapter handles the conversion between layers
 * Uses extension functions for more idiomatic Kotlin
 */
object ExampleMapper {

    fun ExampleEntity.toJpaEntity(): ExampleJpaEntity = ExampleJpaEntity(
        id = UUID.fromString(id),
        name = name,
        description = description
    )

    fun ExampleJpaEntity.toDomainEntity(): ExampleEntity = ExampleEntity(
        id = id.toString(),
        name = name,
        description = description
    )
}
