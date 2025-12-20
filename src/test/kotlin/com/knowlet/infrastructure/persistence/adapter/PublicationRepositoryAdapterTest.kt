package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.domain.model.Publication
import com.knowlet.infrastructure.persistence.entity.PublicationJpaEntity
import com.knowlet.infrastructure.persistence.mapper.PublicationEntityMapper
import com.knowlet.infrastructure.persistence.repository.PublicationEntityJpaRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import java.time.LocalDateTime
import java.util.Optional
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PublicationRepositoryAdapterTest {
    private val publicationEntityJpaRepository: PublicationEntityJpaRepository = mockk()
    private val publicationEntityMapper: PublicationEntityMapper = PublicationEntityMapper()
    private lateinit var adapter: PublicationRepositoryAdapter

    @BeforeEach
    fun setUp() {
        adapter = PublicationRepositoryAdapter(publicationEntityJpaRepository, publicationEntityMapper)
    }

    @Nested
    inner class Save {
        @Test
        fun `should save publication entity`() {
            val domainEntity =
                Publication(
                    id = UUID.randomUUID(),
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val jpaEntity = publicationEntityMapper.toJpa(domainEntity)
            every { publicationEntityJpaRepository.save(any()) } returns jpaEntity

            val result = adapter.save(domainEntity)

            assertNotNull(result)
            verify(exactly = 1) { publicationEntityJpaRepository.save(any()) }
        }

        @Test
        fun `should map domain to JPA and back correctly`() {
            val domainEntity =
                Publication(
                    id = UUID.randomUUID(),
                    name = "Test",
                    description = "Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val jpaEntity = publicationEntityMapper.toJpa(domainEntity)
            every { publicationEntityJpaRepository.save(any()) } returns jpaEntity

            val result = adapter.save(domainEntity)

            assertEquals(domainEntity.id, result.id)
            assertEquals(domainEntity.name, result.name)
            assertEquals(domainEntity.description, result.description)
        }
    }

    @Nested
    inner class FindById {
        @Test
        fun `should return publication entity when found`() {
            val id = UUID.randomUUID()
            val jpaEntity =
                PublicationJpaEntity(
                    id = id,
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { publicationEntityJpaRepository.findById(id) } returns Optional.of(jpaEntity)

            val result = adapter.findById(id)

            assertNotNull(result)
            assertEquals(id, result.id)
            verify(exactly = 1) { publicationEntityJpaRepository.findById(id) }
        }

        @Test
        fun `should return null when not found`() {
            val id = UUID.randomUUID()
            every { publicationEntityJpaRepository.findById(id) } returns Optional.empty()

            val result = adapter.findById(id)

            assertNull(result)
            verify(exactly = 1) { publicationEntityJpaRepository.findById(id) }
        }
    }

    @Nested
    inner class FindAll {
        @Test
        fun `should return all publication entities`() {
            val jpaEntities =
                listOf(
                    PublicationJpaEntity(
                        id = UUID.randomUUID(),
                        name = "Publication 1",
                        description = "Description 1",
                        authorId = UUID.randomUUID(),
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                    PublicationJpaEntity(
                        id = UUID.randomUUID(),
                        name = "Publication 2",
                        description = "Description 2",
                        authorId = UUID.randomUUID(),
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                )

            every { publicationEntityJpaRepository.findAll() } returns jpaEntities

            val result = adapter.findAll()

            assertEquals(2, result.size)
            verify(exactly = 1) { publicationEntityJpaRepository.findAll() }
        }

        @Test
        fun `should return empty list when no entities exist`() {
            every { publicationEntityJpaRepository.findAll() } returns emptyList()

            val result = adapter.findAll()

            assertTrue(result.isEmpty())
            verify(exactly = 1) { publicationEntityJpaRepository.findAll() }
        }
    }

    @Nested
    inner class ExistsById {
        @Test
        fun `should return true when entity exists`() {
            val id = UUID.randomUUID()
            every { publicationEntityJpaRepository.existsById(id) } returns true

            val result = adapter.existsById(id)

            assertTrue(result)
            verify(exactly = 1) { publicationEntityJpaRepository.existsById(id) }
        }

        @Test
        fun `should return false when entity does not exist`() {
            val id = UUID.randomUUID()
            every { publicationEntityJpaRepository.existsById(id) } returns false

            val result = adapter.existsById(id)

            assertFalse(result)
            verify(exactly = 1) { publicationEntityJpaRepository.existsById(id) }
        }
    }

    @Nested
    inner class DeleteById {
        @Test
        fun `should delete entity by id`() {
            val id = UUID.randomUUID()
            every { publicationEntityJpaRepository.deleteById(id) } returns Unit

            adapter.deleteById(id)

            verify(exactly = 1) { publicationEntityJpaRepository.deleteById(id) }
        }
    }

    @Nested
    inner class Update {
        @Test
        fun `should update publication entity`() {
            val domainEntity =
                Publication(
                    id = UUID.randomUUID(),
                    name = "Updated Publication",
                    description = "Updated Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val jpaEntity = publicationEntityMapper.toJpa(domainEntity)
            every { publicationEntityJpaRepository.save(any()) } returns jpaEntity

            val result = adapter.update(domainEntity)

            assertNotNull(result)
            verify(exactly = 1) { publicationEntityJpaRepository.save(any()) }
        }
    }

    @Nested
    inner class FindByAuthorId {
        @Test
        fun `should return publications by author id`() {
            val authorId = UUID.randomUUID()
            val jpaEntities =
                listOf(
                    PublicationJpaEntity(
                        id = UUID.randomUUID(),
                        name = "Publication 1",
                        description = "Description 1",
                        authorId = authorId,
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                    PublicationJpaEntity(
                        id = UUID.randomUUID(),
                        name = "Publication 2",
                        description = "Description 2",
                        authorId = authorId,
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                )

            every { publicationEntityJpaRepository.findByAuthorId(authorId) } returns jpaEntities

            val result = adapter.findByAuthorId(authorId)

            assertEquals(2, result.size)
            assertTrue(result.all { it.authorId == authorId })
            verify(exactly = 1) { publicationEntityJpaRepository.findByAuthorId(authorId) }
        }

        @Test
        fun `should return empty list when author has no publications`() {
            val authorId = UUID.randomUUID()
            every { publicationEntityJpaRepository.findByAuthorId(authorId) } returns emptyList()

            val result = adapter.findByAuthorId(authorId)

            assertTrue(result.isEmpty())
            verify(exactly = 1) { publicationEntityJpaRepository.findByAuthorId(authorId) }
        }
    }

    @Nested
    inner class ExistsByDemoId {
        @Test
        fun `should return true when publication exists by demo id`() {
            val demoId = UUID.randomUUID()
            every { publicationEntityJpaRepository.existsByDemoId(demoId) } returns true

            val result = adapter.existsByDemoId(demoId)

            assertTrue(result)
            verify(exactly = 1) { publicationEntityJpaRepository.existsByDemoId(demoId) }
        }

        @Test
        fun `should return false when publication does not exist by demo id`() {
            val demoId = UUID.randomUUID()
            every { publicationEntityJpaRepository.existsByDemoId(demoId) } returns false

            val result = adapter.existsByDemoId(demoId)

            assertFalse(result)
            verify(exactly = 1) { publicationEntityJpaRepository.existsByDemoId(demoId) }
        }
    }
}
