package com.knowlet.infrastructure.persistence.repository

import com.knowlet.infrastructure.persistence.entity.ExampleJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

/**
 * Spring Data JPA Repository
 * Handles database operations
 */
@Repository
interface ExampleJpaRepository : JpaRepository<ExampleJpaEntity, UUID> {
    fun findByName(name: String): ExampleJpaEntity?
}
