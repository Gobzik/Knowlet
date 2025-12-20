package com.knowlet.application.service

import com.knowlet.application.port.input.CreateDemoUseCase.CreateDemoEntityCommand
import com.knowlet.application.port.input.UpdateDemoUseCase.UpdateDemoEntityCommand
import com.knowlet.application.port.output.DemoRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.Demo
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.LocalDateTime
import java.util.UUID
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class DemoServiceTest {
    private val demoRepositoryPort: DemoRepositoryPort = mockk()
    private lateinit var demoService: DemoService

    @BeforeEach
    fun setUp() {
        demoService = DemoService(demoRepositoryPort)
    }

    @Nested
    inner class CreateDemoEntity {
        @Test
        fun `should create demo entity successfully`() {
            val command =
                CreateDemoEntityCommand(
                    description = "Test Description",
                    longDescription = "Test Long Description",
                    demoPath = "/test/path",
                    authIntegrated = true,
                )

            val expectedEntity =
                Demo(
                    id = UUID.randomUUID(),
                    description = command.description,
                    longDescription = command.longDescription,
                    demoPath = command.demoPath,
                    authIntegrated = command.authIntegrated,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                )

            every { demoRepositoryPort.save(any()) } returns expectedEntity

            val result = demoService.createDemoEntity(command)

            assertNotNull(result)
            assertEquals(command.description, result.description)
            assertEquals(command.longDescription, result.longDescription)
            assertEquals(command.demoPath, result.demoPath)
            assertEquals(command.authIntegrated, result.authIntegrated)
            verify(exactly = 1) { demoRepositoryPort.save(any()) }
        }

        @Test
        fun `should create demo entity with minimal fields`() {
            val command =
                CreateDemoEntityCommand(
                    description = "Minimal",
                    longDescription = "Minimal Long",
                    demoPath = "",
                )

            val expectedEntity =
                Demo(
                    id = UUID.randomUUID(),
                    description = command.description,
                    longDescription = command.longDescription,
                    demoPath = null,
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                )

            every { demoRepositoryPort.save(any()) } returns expectedEntity

            val result = demoService.createDemoEntity(command)

            assertNotNull(result)
            assertFalse(result.authIntegrated)
            verify(exactly = 1) { demoRepositoryPort.save(any()) }
        }
    }

    @Nested
    inner class GetById {
        @Test
        fun `should return demo entity when found`() {
            val id = UUID.randomUUID()
            val expectedEntity =
                Demo(
                    id = id,
                    description = "Test",
                    longDescription = "Test Long",
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                )

            every { demoRepositoryPort.findById(id) } returns expectedEntity

            val result = demoService.getById(id)

            assertEquals(expectedEntity, result)
            verify(exactly = 1) { demoRepositoryPort.findById(id) }
        }

        @Test
        fun `should throw EntityNotFoundException when not found`() {
            val id = UUID.randomUUID()
            every { demoRepositoryPort.findById(id) } returns null

            val exception =
                assertThrows<EntityNotFoundException> {
                    demoService.getById(id)
                }
            assertTrue(exception.message!!.contains("Entity with id $id not found"))
            verify(exactly = 1) { demoRepositoryPort.findById(id) }
        }
    }

    @Nested
    inner class GetByDemoPath {
        @Test
        fun `should return demo entity when found by demo path`() {
            val demoPath = "/test/path"
            val expectedEntity =
                Demo(
                    id = UUID.randomUUID(),
                    description = "Test",
                    longDescription = "Test Long",
                    demoPath = demoPath,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                )

            every { demoRepositoryPort.findByDemoPath(demoPath) } returns expectedEntity

            val result = demoService.getByDemoPath(demoPath)

            assertEquals(expectedEntity, result)
            verify(exactly = 1) { demoRepositoryPort.findByDemoPath(demoPath) }
        }

        @Test
        fun `should throw EntityNotFoundException when not found by demo path`() {
            val demoPath = "/non/existent"
            every { demoRepositoryPort.findByDemoPath(demoPath) } returns null

            val exception =
                assertThrows<EntityNotFoundException> {
                    demoService.getByDemoPath(demoPath)
                }
            assertTrue(exception.message!!.contains("Entity with demoPath $demoPath not found"))
            verify(exactly = 1) { demoRepositoryPort.findByDemoPath(demoPath) }
        }
    }

    @Nested
    inner class GetAll {
        @Test
        fun `should return all demo entities`() {
            val entities =
                listOf(
                    Demo(
                        id = UUID.randomUUID(),
                        description = "Test 1",
                        longDescription = "Long 1",
                        createdAt = LocalDateTime.now(),
                        updatedAt = LocalDateTime.now(),
                    ),
                    Demo(
                        id = UUID.randomUUID(),
                        description = "Test 2",
                        longDescription = "Long 2",
                        createdAt = LocalDateTime.now(),
                        updatedAt = LocalDateTime.now(),
                    ),
                )

            every { demoRepositoryPort.findAll() } returns entities

            val result = demoService.getAll()

            assertEquals(2, result.size)
            assertEquals(entities, result)
            verify(exactly = 1) { demoRepositoryPort.findAll() }
        }

        @Test
        fun `should return empty list when no entities exist`() {
            every { demoRepositoryPort.findAll() } returns emptyList()

            val result = demoService.getAll()

            assertTrue(result.isEmpty())
            verify(exactly = 1) { demoRepositoryPort.findAll() }
        }
    }

    @Nested
    inner class ExistsById {
        @Test
        fun `should return true when entity exists`() {
            val id = UUID.randomUUID()
            every { demoRepositoryPort.existsById(id) } returns true

            val result = demoService.existsById(id)

            assertTrue(result)
            verify(exactly = 1) { demoRepositoryPort.existsById(id) }
        }

        @Test
        fun `should return false when entity does not exist`() {
            val id = UUID.randomUUID()
            every { demoRepositoryPort.existsById(id) } returns false

            val result = demoService.existsById(id)

            assertFalse(result)
            verify(exactly = 1) { demoRepositoryPort.existsById(id) }
        }
    }

    @Nested
    inner class ExistsByDemoPath {
        @Test
        fun `should return true when entity exists by demo path`() {
            val demoPath = "/test/path"
            every { demoRepositoryPort.existsByDemoPath(demoPath) } returns true

            val result = demoService.existsByDemoPath(demoPath)

            assertTrue(result)
            verify(exactly = 1) { demoRepositoryPort.existsByDemoPath(demoPath) }
        }

        @Test
        fun `should return false when entity does not exist by demo path`() {
            val demoPath = "/non/existent"
            every { demoRepositoryPort.existsByDemoPath(demoPath) } returns false

            val result = demoService.existsByDemoPath(demoPath)

            assertFalse(result)
            verify(exactly = 1) { demoRepositoryPort.existsByDemoPath(demoPath) }
        }
    }

    @Nested
    inner class UpdateDemoEntity {
        @Test
        fun `should update demo entity successfully`() {
            val id = UUID.randomUUID()
            val existingEntity =
                Demo(
                    id = id,
                    description = "Original",
                    longDescription = "Original Long",
                    demoPath = "/original",
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                )

            val command =
                UpdateDemoEntityCommand(
                    id = id,
                    description = "Updated",
                    longDescription = "Updated Long",
                    demoPath = "/updated",
                    authIntegrated = true,
                )

            val updatedEntity =
                existingEntity.copy(
                    description = command.description!!,
                    longDescription = command.longDescription!!,
                    demoPath = command.demoPath,
                    authIntegrated = command.authIntegrated!!,
                )

            every { demoRepositoryPort.findById(id) } returns existingEntity
            every { demoRepositoryPort.save(any()) } returns updatedEntity

            val result = demoService.updateDemoEntity(command)

            assertEquals("Updated", result.description)
            assertEquals("Updated Long", result.longDescription)
            assertEquals("/updated", result.demoPath)
            assertTrue(result.authIntegrated)
            verify(exactly = 1) { demoRepositoryPort.findById(id) }
            verify(exactly = 1) { demoRepositoryPort.save(any()) }
        }

        @Test
        fun `should update only provided fields`() {
            val id = UUID.randomUUID()
            val existingEntity =
                Demo(
                    id = id,
                    description = "Original",
                    longDescription = "Original Long",
                    demoPath = "/original",
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                )

            val command =
                UpdateDemoEntityCommand(
                    id = id,
                    description = "Updated",
                    longDescription = null,
                    demoPath = null,
                )

            val updatedEntity = existingEntity.copy(description = command.description!!)

            every { demoRepositoryPort.findById(id) } returns existingEntity
            every { demoRepositoryPort.save(any()) } returns updatedEntity

            val result = demoService.updateDemoEntity(command)

            assertEquals("Updated", result.description)
            assertEquals("Original Long", result.longDescription)
            assertEquals("/original", result.demoPath)
            verify(exactly = 1) { demoRepositoryPort.findById(id) }
            verify(exactly = 1) { demoRepositoryPort.save(any()) }
        }

        @Test
        fun `should throw EntityNotFoundException when updating non-existent entity`() {
            val id = UUID.randomUUID()
            val command = UpdateDemoEntityCommand(id = id, description = "Updated")

            every { demoRepositoryPort.findById(id) } returns null

            val exception =
                assertThrows<EntityNotFoundException> {
                    demoService.updateDemoEntity(command)
                }
            assertTrue(exception.message!!.contains("Entity with id $id not found"))
            verify(exactly = 1) { demoRepositoryPort.findById(id) }
            verify(exactly = 0) { demoRepositoryPort.save(any()) }
        }
    }

    @Nested
    inner class DeleteById {
        @Test
        fun `should delete entity successfully when exists`() {
            val id = UUID.randomUUID()
            every { demoRepositoryPort.existsById(id) } returns true
            every { demoRepositoryPort.deleteById(id) } returns Unit

            val result = demoService.deleteById(id)

            assertTrue(result)
            verify(exactly = 1) { demoRepositoryPort.existsById(id) }
            verify(exactly = 1) { demoRepositoryPort.deleteById(id) }
        }

        @Test
        fun `should return false when entity does not exist`() {
            val id = UUID.randomUUID()
            every { demoRepositoryPort.existsById(id) } returns false

            val result = demoService.deleteById(id)

            assertFalse(result)
            verify(exactly = 1) { demoRepositoryPort.existsById(id) }
            verify(exactly = 0) { demoRepositoryPort.deleteById(id) }
        }
    }

    @Nested
    inner class DeleteByDemoPath {
        @Test
        fun `should delete entity successfully when exists by demo path`() {
            val demoPath = "/test/path"
            val entity =
                Demo(
                    id = UUID.randomUUID(),
                    description = "Test",
                    longDescription = "Test Long",
                    demoPath = demoPath,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                )

            every { demoRepositoryPort.findByDemoPath(demoPath) } returns entity
            every { demoRepositoryPort.deleteById(entity.id) } returns Unit

            val result = demoService.deleteByDemoPath(demoPath)

            assertTrue(result)
            verify(exactly = 1) { demoRepositoryPort.findByDemoPath(demoPath) }
            verify(exactly = 1) { demoRepositoryPort.deleteById(entity.id) }
        }

        @Test
        fun `should return false when entity does not exist by demo path`() {
            val demoPath = "/non/existent"
            every { demoRepositoryPort.findByDemoPath(demoPath) } returns null

            val result = demoService.deleteByDemoPath(demoPath)

            assertFalse(result)
            verify(exactly = 1) { demoRepositoryPort.findByDemoPath(demoPath) }
            verify(exactly = 0) { demoRepositoryPort.deleteById(any()) }
        }
    }
}
