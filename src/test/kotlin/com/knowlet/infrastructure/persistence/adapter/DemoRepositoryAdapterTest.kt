package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.domain.model.Demo
import com.knowlet.infrastructure.persistence.entity.DemoJpaEntity
import com.knowlet.infrastructure.persistence.mapper.DemoMapper
import com.knowlet.infrastructure.persistence.repository.DemoEntityJpaRepository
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

class DemoRepositoryAdapterTest {
    private val demoEntityJpaRepository: DemoEntityJpaRepository = mockk()
    private val demoMapper: DemoMapper = DemoMapper()
    private lateinit var adapter: DemoRepositoryAdapter

    @BeforeEach
    fun setUp() {
        adapter = DemoRepositoryAdapter(demoEntityJpaRepository, demoMapper)
    }

    @Nested
    inner class Save {
        @Test
        fun `should save demo entity`() {
            val domainEntity =
                Demo(
                    id = UUID.randomUUID(),
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = "/test/path",
                    authIntegrated = true,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val jpaEntity = demoMapper.toJpa(domainEntity)

            every { demoEntityJpaRepository.save(any()) } returns jpaEntity

            val result = adapter.save(domainEntity)

            assertNotNull(result)
            verify(exactly = 1) { demoEntityJpaRepository.save(any()) }
        }

        @Test
        fun `should map domain to JPA and back correctly`() {
            val domainEntity =
                Demo(
                    id = UUID.randomUUID(),
                    description = "Test",
                    longDescription = "Long Test",
                    demoPath = null,
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val jpaEntity = demoMapper.toJpa(domainEntity)
            every { demoEntityJpaRepository.save(any()) } returns jpaEntity

            val result = adapter.save(domainEntity)

            assertEquals(domainEntity.id, result.id)
            assertEquals(domainEntity.description, result.description)
            assertEquals(domainEntity.longDescription, result.longDescription)
        }
    }

    @Nested
    inner class FindById {
        @Test
        fun `should return demo entity when found`() {
            val id = UUID.randomUUID()
            val jpaEntity =
                DemoJpaEntity(
                    id = id,
                    description = "Test",
                    longDescription = "Long Test",
                    demoPath = "/test",
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { demoEntityJpaRepository.findById(id) } returns Optional.of(jpaEntity)

            val result = adapter.findById(id)

            assertNotNull(result)
            assertEquals(id, result.id)
            verify(exactly = 1) { demoEntityJpaRepository.findById(id) }
        }

        @Test
        fun `should return null when not found`() {
            val id = UUID.randomUUID()
            every { demoEntityJpaRepository.findById(id) } returns Optional.empty()

            val result = adapter.findById(id)

            assertNull(result)
            verify(exactly = 1) { demoEntityJpaRepository.findById(id) }
        }
    }

    @Nested
    inner class ExistsById {
        @Test
        fun `should return true when entity exists`() {
            val id = UUID.randomUUID()
            every { demoEntityJpaRepository.existsById(id) } returns true

            val result = adapter.existsById(id)

            assertTrue(result)
            verify(exactly = 1) { demoEntityJpaRepository.existsById(id) }
        }

        @Test
        fun `should return false when entity does not exist`() {
            val id = UUID.randomUUID()
            every { demoEntityJpaRepository.existsById(id) } returns false

            val result = adapter.existsById(id)

            assertFalse(result)
            verify(exactly = 1) { demoEntityJpaRepository.existsById(id) }
        }
    }

    @Nested
    inner class FindByDemoPath {
        @Test
        fun `should return demo entity when found by demo path`() {
            val demoPath = "/test/path"
            val jpaEntity =
                DemoJpaEntity(
                    id = UUID.randomUUID(),
                    description = "Test",
                    longDescription = "Long Test",
                    demoPath = demoPath,
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { demoEntityJpaRepository.findByDemoPath(demoPath) } returns jpaEntity

            val result = adapter.findByDemoPath(demoPath)

            assertNotNull(result)
            assertEquals(demoPath, result.demoPath)
            verify(exactly = 1) { demoEntityJpaRepository.findByDemoPath(demoPath) }
        }

        @Test
        fun `should return null when not found by demo path`() {
            val demoPath = "/non/existent"
            every { demoEntityJpaRepository.findByDemoPath(demoPath) } returns null

            val result = adapter.findByDemoPath(demoPath)

            assertNull(result)
            verify(exactly = 1) { demoEntityJpaRepository.findByDemoPath(demoPath) }
        }
    }

    @Nested
    inner class ExistsByDemoPath {
        @Test
        fun `should return true when entity exists by demo path`() {
            val demoPath = "/test/path"
            every { demoEntityJpaRepository.existsByDemoPath(demoPath) } returns true

            val result = adapter.existsByDemoPath(demoPath)

            assertTrue(result)
            verify(exactly = 1) { demoEntityJpaRepository.existsByDemoPath(demoPath) }
        }

        @Test
        fun `should return false when entity does not exist by demo path`() {
            val demoPath = "/non/existent"
            every { demoEntityJpaRepository.existsByDemoPath(demoPath) } returns false

            val result = adapter.existsByDemoPath(demoPath)

            assertFalse(result)
            verify(exactly = 1) { demoEntityJpaRepository.existsByDemoPath(demoPath) }
        }
    }

    @Nested
    inner class FindAll {
        @Test
        fun `should return all demo entities`() {
            val jpaEntities =
                listOf(
                    DemoJpaEntity(
                        id = UUID.randomUUID(),
                        description = "Test 1",
                        longDescription = "Long 1",
                        demoPath = "/test1",
                        authIntegrated = false,
                        createdAt = LocalDateTime.now(),
                        updatedAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                    DemoJpaEntity(
                        id = UUID.randomUUID(),
                        description = "Test 2",
                        longDescription = "Long 2",
                        demoPath = "/test2",
                        authIntegrated = true,
                        createdAt = LocalDateTime.now(),
                        updatedAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                )

            every { demoEntityJpaRepository.findAll() } returns jpaEntities

            val result = adapter.findAll()

            assertEquals(2, result.size)
            verify(exactly = 1) { demoEntityJpaRepository.findAll() }
        }

        @Test
        fun `should return empty list when no entities exist`() {
            every { demoEntityJpaRepository.findAll() } returns emptyList()

            val result = adapter.findAll()

            assertTrue(result.isEmpty())
            verify(exactly = 1) { demoEntityJpaRepository.findAll() }
        }
    }

    @Nested
    inner class DeleteById {
        @Test
        fun `should delete entity by id`() {
            val id = UUID.randomUUID()
            every { demoEntityJpaRepository.deleteById(id) } returns Unit

            adapter.deleteById(id)

            verify(exactly = 1) { demoEntityJpaRepository.deleteById(id) }
        }
    }
}
