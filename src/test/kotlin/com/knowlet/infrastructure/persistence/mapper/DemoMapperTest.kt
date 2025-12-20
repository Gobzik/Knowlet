package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.Demo
import com.knowlet.infrastructure.persistence.entity.DemoJpaEntity
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import java.time.LocalDateTime
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class DemoMapperTest {
    private lateinit var mapper: DemoMapper

    @BeforeEach
    fun setUp() {
        mapper = DemoMapper()
    }

    @Nested
    inner class ToDomain {
        @Test
        fun `should map JPA entity to domain entity`() {
            val id = UUID.randomUUID()
            val createdAt = LocalDateTime.now()
            val updatedAt = LocalDateTime.now()
            val deletedAt: LocalDateTime? = null

            val jpaEntity =
                DemoJpaEntity(
                    id = id,
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = "/test/path",
                    authIntegrated = true,
                    createdAt = createdAt,
                    updatedAt = updatedAt,
                    deletedAt = deletedAt,
                )

            val result = mapper.toDomain(jpaEntity)

            assertEquals(id, result.id)
            assertEquals("Test Description", result.description)
            assertEquals("Test Long Description", result.longDescription)
            assertEquals("/test/path", result.demoPath)
            assertTrue(result.authIntegrated)
            assertEquals(createdAt, result.createdAt)
            assertEquals(updatedAt, result.updatedAt)
            assertNull(result.deletedAt)
        }

        @Test
        fun `should map JPA entity with null demo path`() {
            val jpaEntity =
                DemoJpaEntity(
                    id = UUID.randomUUID(),
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = "",
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val result = mapper.toDomain(jpaEntity)

            assertEquals("", result.demoPath)
        }

        @Test
        fun `should map JPA entity with deleted at timestamp`() {
            val deletedAt = LocalDateTime.now()
            val jpaEntity =
                DemoJpaEntity(
                    id = UUID.randomUUID(),
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = "/test",
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = deletedAt,
                )

            val result = mapper.toDomain(jpaEntity)

            assertEquals(deletedAt, result.deletedAt)
        }
    }

    @Nested
    inner class ToJpa {
        @Test
        fun `should map domain entity to JPA entity`() {
            val id = UUID.randomUUID()
            val createdAt = LocalDateTime.now()
            val updatedAt = LocalDateTime.now()

            val domainEntity =
                Demo(
                    id = id,
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = "/test/path",
                    authIntegrated = true,
                    createdAt = createdAt,
                    updatedAt = updatedAt,
                    deletedAt = null,
                )

            val result = mapper.toJpa(domainEntity)

            assertEquals(id, result.id)
            assertEquals("Test Description", result.description)
            assertEquals("Test Long Description", result.longDescription)
            assertEquals("/test/path", result.demoPath)
            assertTrue(result.authIntegrated)
            assertEquals(createdAt, result.createdAt)
            assertEquals(updatedAt, result.updatedAt)
            assertNull(result.deletedAt)
        }

        @Test
        fun `should map domain entity with null demo path to empty string`() {
            val domainEntity =
                Demo(
                    id = UUID.randomUUID(),
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = null,
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val result = mapper.toJpa(domainEntity)

            assertEquals("", result.demoPath)
        }

        @Test
        fun `should map domain entity with deleted at timestamp`() {
            val deletedAt = LocalDateTime.now()
            val domainEntity =
                Demo(
                    id = UUID.randomUUID(),
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = "/test",
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = deletedAt,
                )

            val result = mapper.toJpa(domainEntity)

            assertEquals(deletedAt, result.deletedAt)
        }

        @Test
        fun `should preserve all fields during round trip conversion`() {
            val originalJpa =
                DemoJpaEntity(
                    id = UUID.randomUUID(),
                    description = "Original Description",
                    longDescription = "Original Long Description",
                    demoPath = "/original/path",
                    authIntegrated = true,
                    createdAt = LocalDateTime.of(2024, 1, 1, 12, 0),
                    updatedAt = LocalDateTime.of(2024, 1, 2, 12, 0),
                    deletedAt = LocalDateTime.of(2024, 1, 3, 12, 0),
                )

            val domain = mapper.toDomain(originalJpa)
            val backToJpa = mapper.toJpa(domain)

            assertEquals(originalJpa.id, backToJpa.id)
            assertEquals(originalJpa.description, backToJpa.description)
            assertEquals(originalJpa.longDescription, backToJpa.longDescription)
            assertEquals(originalJpa.demoPath, backToJpa.demoPath)
            assertEquals(originalJpa.authIntegrated, backToJpa.authIntegrated)
            assertEquals(originalJpa.createdAt, backToJpa.createdAt)
            assertEquals(originalJpa.updatedAt, backToJpa.updatedAt)
            assertEquals(originalJpa.deletedAt, backToJpa.deletedAt)
        }
    }
}
