package com.knowlet.application.service

import com.knowlet.application.port.input.CreateDemoEntityCommand
import com.knowlet.application.port.input.UpdateDemoEntityCommand
import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.DemoEntity
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import java.time.LocalDateTime
import java.util.UUID

class DemoEntityServiceTest {

    private val demoEntityRepositoryPort: DemoEntityRepositoryPort = mockk()
    private lateinit var demoEntityService: DemoEntityService

    @BeforeEach
    fun setUp() {
        demoEntityService = DemoEntityService(demoEntityRepositoryPort)
    }

    @Nested
    inner class CreateDemoEntity {
        @Test
        fun `should create demo entity successfully`() {

            val command = CreateDemoEntityCommand(
                description = "Test Description",
                longDescription = "Test Long Description",
                demoPath = "/test/path",
                authIntegrated = true
            )

            val expectedEntity = DemoEntity(
                id = UUID.randomUUID(),
                description = command.description,
                longDescription = command.longDescription,
                demoPath = command.demoPath,
                authIntegrated = command.authIntegrated,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            every { demoEntityRepositoryPort.save(any()) } returns expectedEntity


            val result = demoEntityService.createDemoEntity(command)


            assertNotNull(result)
            assertEquals(command.description, result.description)
            assertEquals(command.longDescription, result.longDescription)
            assertEquals(command.demoPath, result.demoPath)
            assertEquals(command.authIntegrated, result.authIntegrated)
            verify(exactly = 1) { demoEntityRepositoryPort.save(any()) }
        }

        @Test
        fun `should create demo entity with minimal fields`() {

            val command = CreateDemoEntityCommand(
                description = "Minimal",
                longDescription = "Minimal Long",
                demoPath = ""
            )

            val expectedEntity = DemoEntity(
                id = UUID.randomUUID(),
                description = command.description,
                longDescription = command.longDescription,
                demoPath = null,
                authIntegrated = false,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            every { demoEntityRepositoryPort.save(any()) } returns expectedEntity


            val result = demoEntityService.createDemoEntity(command)


            assertNotNull(result)
            assertFalse(result.authIntegrated)
            verify(exactly = 1) { demoEntityRepositoryPort.save(any()) }
        }
    }

    @Nested
    inner class GetById {
        @Test
        fun `should return demo entity when found`() {

            val id = UUID.randomUUID()
            val expectedEntity = DemoEntity(
                id = id,
                description = "Test",
                longDescription = "Test Long",
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            every { demoEntityRepositoryPort.findById(id) } returns expectedEntity


            val result = demoEntityService.getById(id)


            assertEquals(expectedEntity, result)
            verify(exactly = 1) { demoEntityRepositoryPort.findById(id) }
        }

        @Test
        fun `should throw EntityNotFoundException when not found`() {

            val id = UUID.randomUUID()
            every { demoEntityRepositoryPort.findById(id) } returns null


            val exception = assertThrows<EntityNotFoundException> {
                demoEntityService.getById(id)
            }
            assertTrue(exception.message!!.contains("Entity with id $id not found"))
            verify(exactly = 1) { demoEntityRepositoryPort.findById(id) }
        }
    }

    @Nested
    inner class GetByDemoPath {
        @Test
        fun `should return demo entity when found by demo path`() {

            val demoPath = "/test/path"
            val expectedEntity = DemoEntity(
                id = UUID.randomUUID(),
                description = "Test",
                longDescription = "Test Long",
                demoPath = demoPath,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            every { demoEntityRepositoryPort.findByDemoPath(demoPath) } returns expectedEntity


            val result = demoEntityService.getByDemoPath(demoPath)


            assertEquals(expectedEntity, result)
            verify(exactly = 1) { demoEntityRepositoryPort.findByDemoPath(demoPath) }
        }

        @Test
        fun `should throw EntityNotFoundException when not found by demo path`() {

            val demoPath = "/non/existent"
            every { demoEntityRepositoryPort.findByDemoPath(demoPath) } returns null


            val exception = assertThrows<EntityNotFoundException> {
                demoEntityService.getByDemoPath(demoPath)
            }
            assertTrue(exception.message!!.contains("Entity with demoPath $demoPath not found"))
            verify(exactly = 1) { demoEntityRepositoryPort.findByDemoPath(demoPath) }
        }
    }

    @Nested
    inner class GetAll {
        @Test
        fun `should return all demo entities`() {

            val entities = listOf(
                DemoEntity(
                    id = UUID.randomUUID(),
                    description = "Test 1",
                    longDescription = "Long 1",
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now()
                ),
                DemoEntity(
                    id = UUID.randomUUID(),
                    description = "Test 2",
                    longDescription = "Long 2",
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now()
                )
            )

            every { demoEntityRepositoryPort.findAll() } returns entities


            val result = demoEntityService.getAll()


            assertEquals(2, result.size)
            assertEquals(entities, result)
            verify(exactly = 1) { demoEntityRepositoryPort.findAll() }
        }

        @Test
        fun `should return empty list when no entities exist`() {

            every { demoEntityRepositoryPort.findAll() } returns emptyList()


            val result = demoEntityService.getAll()


            assertTrue(result.isEmpty())
            verify(exactly = 1) { demoEntityRepositoryPort.findAll() }
        }
    }

    @Nested
    inner class ExistsById {
        @Test
        fun `should return true when entity exists`() {

            val id = UUID.randomUUID()
            every { demoEntityRepositoryPort.existsById(id) } returns true


            val result = demoEntityService.existsById(id)


            assertTrue(result)
            verify(exactly = 1) { demoEntityRepositoryPort.existsById(id) }
        }

        @Test
        fun `should return false when entity does not exist`() {

            val id = UUID.randomUUID()
            every { demoEntityRepositoryPort.existsById(id) } returns false


            val result = demoEntityService.existsById(id)


            assertFalse(result)
            verify(exactly = 1) { demoEntityRepositoryPort.existsById(id) }
        }
    }

    @Nested
    inner class ExistsByDemoPath {
        @Test
        fun `should return true when entity exists by demo path`() {

            val demoPath = "/test/path"
            every { demoEntityRepositoryPort.existsByDemoPath(demoPath) } returns true


            val result = demoEntityService.existsByDemoPath(demoPath)


            assertTrue(result)
            verify(exactly = 1) { demoEntityRepositoryPort.existsByDemoPath(demoPath) }
        }

        @Test
        fun `should return false when entity does not exist by demo path`() {

            val demoPath = "/non/existent"
            every { demoEntityRepositoryPort.existsByDemoPath(demoPath) } returns false


            val result = demoEntityService.existsByDemoPath(demoPath)


            assertFalse(result)
            verify(exactly = 1) { demoEntityRepositoryPort.existsByDemoPath(demoPath) }
        }
    }

    @Nested
    inner class UpdateDemoEntity {
        @Test
        fun `should update demo entity successfully`() {

            val id = UUID.randomUUID()
            val existingEntity = DemoEntity(
                id = id,
                description = "Original",
                longDescription = "Original Long",
                demoPath = "/original",
                authIntegrated = false,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            val command = UpdateDemoEntityCommand(
                id = id,
                description = "Updated",
                longDescription = "Updated Long",
                demoPath = "/updated",
                authIntegrated = true
            )

            val updatedEntity = existingEntity.copy(
                description = command.description!!,
                longDescription = command.longDescription!!,
                demoPath = command.demoPath,
                authIntegrated = command.authIntegrated!!
            )

            every { demoEntityRepositoryPort.findById(id) } returns existingEntity
            every { demoEntityRepositoryPort.save(any()) } returns updatedEntity


            val result = demoEntityService.updateDemoEntity(command)


            assertEquals("Updated", result.description)
            assertEquals("Updated Long", result.longDescription)
            assertEquals("/updated", result.demoPath)
            assertTrue(result.authIntegrated)
            verify(exactly = 1) { demoEntityRepositoryPort.findById(id) }
            verify(exactly = 1) { demoEntityRepositoryPort.save(any()) }
        }

        @Test
        fun `should update only provided fields`() {

            val id = UUID.randomUUID()
            val existingEntity = DemoEntity(
                id = id,
                description = "Original",
                longDescription = "Original Long",
                demoPath = "/original",
                authIntegrated = false,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            val command = UpdateDemoEntityCommand(
                id = id,
                description = "Updated",
                longDescription = null,
                demoPath = null
            )

            val updatedEntity = existingEntity.copy(description = command.description!!)

            every { demoEntityRepositoryPort.findById(id) } returns existingEntity
            every { demoEntityRepositoryPort.save(any()) } returns updatedEntity


            val result = demoEntityService.updateDemoEntity(command)


            assertEquals("Updated", result.description)
            assertEquals("Original Long", result.longDescription)
            assertEquals("/original", result.demoPath)
            verify(exactly = 1) { demoEntityRepositoryPort.findById(id) }
            verify(exactly = 1) { demoEntityRepositoryPort.save(any()) }
        }

        @Test
        fun `should throw EntityNotFoundException when updating non-existent entity`() {

            val id = UUID.randomUUID()
            val command = UpdateDemoEntityCommand(id = id, description = "Updated")

            every { demoEntityRepositoryPort.findById(id) } returns null


            val exception = assertThrows<EntityNotFoundException> {
                demoEntityService.updateDemoEntity(command)
            }
            assertTrue(exception.message!!.contains("Entity with id $id not found"))
            verify(exactly = 1) { demoEntityRepositoryPort.findById(id) }
            verify(exactly = 0) { demoEntityRepositoryPort.save(any()) }
        }
    }

    @Nested
    inner class DeleteById {
        @Test
        fun `should delete entity successfully when exists`() {

            val id = UUID.randomUUID()
            every { demoEntityRepositoryPort.existsById(id) } returns true
            every { demoEntityRepositoryPort.deleteById(id) } returns Unit


            val result = demoEntityService.deleteById(id)


            assertTrue(result)
            verify(exactly = 1) { demoEntityRepositoryPort.existsById(id) }
            verify(exactly = 1) { demoEntityRepositoryPort.deleteById(id) }
        }

        @Test
        fun `should return false when entity does not exist`() {

            val id = UUID.randomUUID()
            every { demoEntityRepositoryPort.existsById(id) } returns false


            val result = demoEntityService.deleteById(id)


            assertFalse(result)
            verify(exactly = 1) { demoEntityRepositoryPort.existsById(id) }
            verify(exactly = 0) { demoEntityRepositoryPort.deleteById(id) }
        }
    }

    @Nested
    inner class DeleteByDemoPath {
        @Test
        fun `should delete entity successfully when exists by demo path`() {

            val demoPath = "/test/path"
            val entity = DemoEntity(
                id = UUID.randomUUID(),
                description = "Test",
                longDescription = "Test Long",
                demoPath = demoPath,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            every { demoEntityRepositoryPort.findByDemoPath(demoPath) } returns entity
            every { demoEntityRepositoryPort.deleteById(entity.id) } returns Unit


            val result = demoEntityService.deleteByDemoPath(demoPath)


            assertTrue(result)
            verify(exactly = 1) { demoEntityRepositoryPort.findByDemoPath(demoPath) }
            verify(exactly = 1) { demoEntityRepositoryPort.deleteById(entity.id) }
        }

        @Test
        fun `should return false when entity does not exist by demo path`() {

            val demoPath = "/non/existent"
            every { demoEntityRepositoryPort.findByDemoPath(demoPath) } returns null


            val result = demoEntityService.deleteByDemoPath(demoPath)


            assertFalse(result)
            verify(exactly = 1) { demoEntityRepositoryPort.findByDemoPath(demoPath) }
            verify(exactly = 0) { demoEntityRepositoryPort.deleteById(any()) }
        }
    }
}
