package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.Publication
import com.knowlet.infrastructure.persistence.entity.PublicationJpaEntity
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import java.time.LocalDateTime
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PublicationEntityMapperTest {
    private lateinit var mapper: PublicationEntityMapper

    @BeforeEach
    fun setUp() {
        mapper = PublicationEntityMapper()
    }

    @Nested
    inner class ToDomain {
        @Test
        fun `should map JPA entity to domain entity`() {
            val id = UUID.randomUUID()
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()
            val createdAt = LocalDateTime.now()

            val jpaEntity =
                PublicationJpaEntity(
                    id = id,
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = authorId,
                    demoId = demoId,
                    createdAt = createdAt,
                    deletedAt = null,
                )

            val result = mapper.toDomain(jpaEntity)

            assertEquals(id, result.id)
            assertEquals("Test Publication", result.name)
            assertEquals("Test Description", result.description)
            assertEquals(authorId, result.authorId)
            assertEquals(demoId, result.demoId)
            assertEquals(createdAt, result.createdAt)
            assertNull(result.deletedAt)
        }

        @Test
        fun `should map JPA entity with deleted at timestamp`() {
            val deletedAt = LocalDateTime.now()
            val jpaEntity =
                PublicationJpaEntity(
                    id = UUID.randomUUID(),
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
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
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()
            val createdAt = LocalDateTime.now()

            val domainEntity =
                Publication(
                    id = id,
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = authorId,
                    demoId = demoId,
                    createdAt = createdAt,
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val result = mapper.toJpa(domainEntity)

            assertEquals(id, result.id)
            assertEquals("Test Publication", result.name)
            assertEquals("Test Description", result.description)
            assertEquals(authorId, result.authorId)
            assertEquals(demoId, result.demoId)
            assertEquals(createdAt, result.createdAt)
            assertNull(result.deletedAt)
        }

        @Test
        fun `should map domain entity with deleted at timestamp`() {
            val deletedAt = LocalDateTime.now()
            val domainEntity =
                Publication(
                    id = UUID.randomUUID(),
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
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
                PublicationJpaEntity(
                    id = UUID.randomUUID(),
                    name = "Original Publication",
                    description = "Original Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.of(2024, 1, 1, 12, 0),
                    deletedAt = LocalDateTime.of(2024, 1, 3, 12, 0),
                )

            val domain = mapper.toDomain(originalJpa)
            val backToJpa = mapper.toJpa(domain)

            assertEquals(originalJpa.id, backToJpa.id)
            assertEquals(originalJpa.name, backToJpa.name)
            assertEquals(originalJpa.description, backToJpa.description)
            assertEquals(originalJpa.authorId, backToJpa.authorId)
            assertEquals(originalJpa.demoId, backToJpa.demoId)
            assertEquals(originalJpa.createdAt, backToJpa.createdAt)
            assertEquals(originalJpa.deletedAt, backToJpa.deletedAt)

            assertEquals(originalJpa.createdAt, domain.updatedAt)
        }
    }
}
