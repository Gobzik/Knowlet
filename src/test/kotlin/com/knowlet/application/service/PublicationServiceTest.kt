package com.knowlet.application.service

import com.knowlet.application.port.input.CreatePublicationUseCase.CreatePublicationCommand
import com.knowlet.application.port.input.DeletePublicationUseCase.DeletePublicationCommand
import com.knowlet.application.port.input.UpdatePublicationCommand
import com.knowlet.application.port.output.PublicationRepositoryPort
import com.knowlet.domain.exception.EntityAlreadyExistsException
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.Publication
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

class PublicationEntityServiceTest {
    private val publicationRepositoryPort: PublicationRepositoryPort = mockk()
    private lateinit var publicationEntityService: PublicationEntityService

    @BeforeEach
    fun setUp() {
        publicationEntityService = PublicationEntityService(publicationRepositoryPort)
    }

    @Nested
    inner class CreatePublication {
        @Test
        fun `should create publication successfully`() {
            val authorId = UUID.randomUUID()
            val demoId = UUID.randomUUID()
            val command =
                CreatePublicationCommand(
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = authorId,
                    demoId = demoId,
                )

            val expectedEntity =
                Publication(
                    id = UUID.randomUUID(),
                    name = command.name,
                    description = command.description,
                    authorId = command.authorId,
                    demoId = command.demoId,
                    createdAt = LocalDateTime.now(),
                )

            every { publicationRepositoryPort.existsByDemoId(demoId) } returns false
            every { publicationRepositoryPort.save(any()) } returns expectedEntity

            val result = publicationEntityService.createPublication(command)

            assertNotNull(result)
            assertEquals(command.name, result.name)
            assertEquals(command.description, result.description)
            assertEquals(authorId, result.authorId)
            assertEquals(demoId, result.demoId)
            verify(exactly = 1) { publicationRepositoryPort.existsByDemoId(demoId) }
            verify(exactly = 1) { publicationRepositoryPort.save(any()) }
        }

        @Test
        fun `should throw EntityAlreadyExistsException when demo already has publication`() {
            val demoId = UUID.randomUUID()
            val command =
                CreatePublicationCommand(
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = demoId,
                )

            every { publicationRepositoryPort.existsByDemoId(demoId) } returns true

            val exception =
                assertThrows<EntityAlreadyExistsException> {
                    publicationEntityService.createPublication(command)
                }
            assertTrue(exception.message!!.contains("Publication with demo '$demoId' already exists"))
            verify(exactly = 1) { publicationRepositoryPort.existsByDemoId(demoId) }
            verify(exactly = 0) { publicationRepositoryPort.save(any()) }
        }
    }

    @Nested
    inner class GetById {
        @Test
        fun `should return publication when found`() {
            val id = UUID.randomUUID()
            val expectedEntity =
                Publication(
                    id = id,
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                )

            every { publicationRepositoryPort.findById(id) } returns expectedEntity

            val result = publicationEntityService.getById(id)

            assertEquals(expectedEntity, result)
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
        }

        @Test
        fun `should throw EntityNotFoundException when not found`() {
            val id = UUID.randomUUID()
            every { publicationRepositoryPort.findById(id) } returns null

            val exception =
                assertThrows<EntityNotFoundException> {
                    publicationEntityService.getById(id)
                }
            assertTrue(exception.message!!.contains("Publication with id: $id does not exist"))
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
        }
    }

    @Nested
    inner class GetAll {
        @Test
        fun `should return all publications`() {
            val publications =
                listOf(
                    Publication(
                        id = UUID.randomUUID(),
                        name = "Publication 1",
                        description = "Description 1",
                        authorId = UUID.randomUUID(),
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                    ),
                    Publication(
                        id = UUID.randomUUID(),
                        name = "Publication 2",
                        description = "Description 2",
                        authorId = UUID.randomUUID(),
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                    ),
                )

            every { publicationRepositoryPort.findAll() } returns publications

            val result = publicationEntityService.getAll()

            assertEquals(2, result.size)
            assertEquals(publications, result)
            verify(exactly = 1) { publicationRepositoryPort.findAll() }
        }

        @Test
        fun `should return empty list when no publications exist`() {
            every { publicationRepositoryPort.findAll() } returns emptyList()

            val result = publicationEntityService.getAll()

            assertTrue(result.isEmpty())
            verify(exactly = 1) { publicationRepositoryPort.findAll() }
        }
    }

    @Nested
    inner class ExistsById {
        @Test
        fun `should return true when publication exists`() {
            val id = UUID.randomUUID()
            every { publicationRepositoryPort.existsById(id) } returns true

            val result = publicationEntityService.existsById(id)

            assertTrue(result)
            verify(exactly = 1) { publicationRepositoryPort.existsById(id) }
        }

        @Test
        fun `should return false when publication does not exist`() {
            val id = UUID.randomUUID()
            every { publicationRepositoryPort.existsById(id) } returns false

            val result = publicationEntityService.existsById(id)

            assertFalse(result)
            verify(exactly = 1) { publicationRepositoryPort.existsById(id) }
        }
    }

    @Nested
    inner class GetByAuthorId {
        @Test
        fun `should return publications by author id`() {
            val authorId = UUID.randomUUID()
            val publications =
                listOf(
                    Publication(
                        id = UUID.randomUUID(),
                        name = "Publication 1",
                        description = "Description 1",
                        authorId = authorId,
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                    ),
                    Publication(
                        id = UUID.randomUUID(),
                        name = "Publication 2",
                        description = "Description 2",
                        authorId = authorId,
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                    ),
                )

            every { publicationRepositoryPort.findByAuthorId(authorId) } returns publications

            val result = publicationEntityService.getByAuthorId(authorId)

            assertEquals(2, result.size)
            assertTrue(result.all { it.authorId == authorId })
            verify(exactly = 1) { publicationRepositoryPort.findByAuthorId(authorId) }
        }

        @Test
        fun `should return empty list when author has no publications`() {
            val authorId = UUID.randomUUID()
            every { publicationRepositoryPort.findByAuthorId(authorId) } returns emptyList()

            val result = publicationEntityService.getByAuthorId(authorId)

            assertTrue(result.isEmpty())
            verify(exactly = 1) { publicationRepositoryPort.findByAuthorId(authorId) }
        }
    }

    @Nested
    inner class UpdatePublication {
        @Test
        fun `should update publication successfully`() {
            val id = UUID.randomUUID()
            val existingEntity =
                Publication(
                    id = id,
                    name = "Original Name",
                    description = "Original Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                )

            val command =
                UpdatePublicationCommand(
                    id = id,
                    name = "Updated Name",
                    description = "Updated Description",
                )

            val updatedEntity =
                existingEntity.copy(
                    name = command.name!!,
                    description = command.description!!,
                )

            every { publicationRepositoryPort.findById(id) } returns existingEntity
            every { publicationRepositoryPort.save(any()) } returns updatedEntity

            val result = publicationEntityService.updatePublication(command)

            assertEquals("Updated Name", result.name)
            assertEquals("Updated Description", result.description)
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
            verify(exactly = 1) { publicationRepositoryPort.save(any()) }
        }

        @Test
        fun `should update only provided fields`() {
            val id = UUID.randomUUID()
            val originalAuthorId = UUID.randomUUID()
            val originalDemoId = UUID.randomUUID()
            val existingEntity =
                Publication(
                    id = id,
                    name = "Original Name",
                    description = "Original Description",
                    authorId = originalAuthorId,
                    demoId = originalDemoId,
                    createdAt = LocalDateTime.now(),
                )

            val command =
                UpdatePublicationCommand(
                    id = id,
                    name = "Updated Name",
                )

            val updatedEntity = existingEntity.copy(name = command.name!!)

            every { publicationRepositoryPort.findById(id) } returns existingEntity
            every { publicationRepositoryPort.save(any()) } returns updatedEntity

            val result = publicationEntityService.updatePublication(command)

            assertEquals("Updated Name", result.name)
            assertEquals("Original Description", result.description)
            assertEquals(originalAuthorId, result.authorId)
            assertEquals(originalDemoId, result.demoId)
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
            verify(exactly = 1) { publicationRepositoryPort.save(any()) }
        }

        @Test
        fun `should validate uniqueness when updating demo id`() {
            val id = UUID.randomUUID()
            val originalDemoId = UUID.randomUUID()
            val newDemoId = UUID.randomUUID()
            val existingEntity =
                Publication(
                    id = id,
                    name = "Test",
                    description = "Test",
                    authorId = UUID.randomUUID(),
                    demoId = originalDemoId,
                    createdAt = LocalDateTime.now(),
                )

            val command =
                UpdatePublicationCommand(
                    id = id,
                    demoId = newDemoId,
                )

            val updatedEntity = existingEntity.copy(demoId = newDemoId)

            every { publicationRepositoryPort.findById(id) } returns existingEntity
            every { publicationRepositoryPort.existsByDemoId(newDemoId) } returns false
            every { publicationRepositoryPort.save(any()) } returns updatedEntity

            val result = publicationEntityService.updatePublication(command)

            assertEquals(newDemoId, result.demoId)
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
            verify(exactly = 1) { publicationRepositoryPort.existsByDemoId(newDemoId) }
            verify(exactly = 1) { publicationRepositoryPort.save(any()) }
        }

        @Test
        fun `should not validate uniqueness when demo id unchanged`() {
            val id = UUID.randomUUID()
            val demoId = UUID.randomUUID()
            val existingEntity =
                Publication(
                    id = id,
                    name = "Test",
                    description = "Test",
                    authorId = UUID.randomUUID(),
                    demoId = demoId,
                    createdAt = LocalDateTime.now(),
                )

            val command =
                UpdatePublicationCommand(
                    id = id,
                    demoId = demoId,
                )

            val updatedEntity = existingEntity.copy(name = "Updated")

            every { publicationRepositoryPort.findById(id) } returns existingEntity
            every { publicationRepositoryPort.save(any()) } returns updatedEntity

            val result = publicationEntityService.updatePublication(command)

            assertEquals(demoId, result.demoId)
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
            verify(exactly = 0) { publicationRepositoryPort.existsByDemoId(any()) }
            verify(exactly = 1) { publicationRepositoryPort.save(any()) }
        }

        @Test
        fun `should throw EntityAlreadyExistsException when updating to existing demo id`() {
            val id = UUID.randomUUID()
            val originalDemoId = UUID.randomUUID()
            val newDemoId = UUID.randomUUID()
            val existingEntity =
                Publication(
                    id = id,
                    name = "Test",
                    description = "Test",
                    authorId = UUID.randomUUID(),
                    demoId = originalDemoId,
                    createdAt = LocalDateTime.now(),
                )

            val command =
                UpdatePublicationCommand(
                    id = id,
                    demoId = newDemoId,
                )

            every { publicationRepositoryPort.findById(id) } returns existingEntity
            every { publicationRepositoryPort.existsByDemoId(newDemoId) } returns true

            val exception =
                assertThrows<EntityAlreadyExistsException> {
                    publicationEntityService.updatePublication(command)
                }
            assertTrue(exception.message!!.contains("Publication with demo '$newDemoId' already exists"))
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
            verify(exactly = 1) { publicationRepositoryPort.existsByDemoId(newDemoId) }
            verify(exactly = 0) { publicationRepositoryPort.save(any()) }
        }

        @Test
        fun `should throw EntityNotFoundException when updating non-existent publication`() {
            val id = UUID.randomUUID()
            val command = UpdatePublicationCommand(id = id, name = "Updated")

            every { publicationRepositoryPort.findById(id) } returns null

            val exception =
                assertThrows<EntityNotFoundException> {
                    publicationEntityService.updatePublication(command)
                }
            assertTrue(exception.message!!.contains("Publication with id: $id does not exist"))
            verify(exactly = 1) { publicationRepositoryPort.findById(id) }
            verify(exactly = 0) { publicationRepositoryPort.save(any()) }
        }
    }

    @Nested
    inner class DeletePublication {
        @Test
        fun `should delete publication successfully when exists`() {
            val id = UUID.randomUUID()
            val command = DeletePublicationCommand(id = id)

            every { publicationRepositoryPort.existsById(id) } returns true
            every { publicationRepositoryPort.deleteById(id) } returns Unit

            publicationEntityService.deletePublication(command)

            verify(exactly = 1) { publicationRepositoryPort.existsById(id) }
            verify(exactly = 1) { publicationRepositoryPort.deleteById(id) }
        }

        @Test
        fun `should throw EntityNotFoundException when deleting non-existent publication`() {
            val id = UUID.randomUUID()
            val command = DeletePublicationCommand(id = id)

            every { publicationRepositoryPort.existsById(id) } returns false

            val exception =
                assertThrows<EntityNotFoundException> {
                    publicationEntityService.deletePublication(command)
                }
            assertTrue(exception.message!!.contains("Publication with id: $id does not exist"))
            verify(exactly = 1) { publicationRepositoryPort.existsById(id) }
            verify(exactly = 0) { publicationRepositoryPort.deleteById(id) }
        }
    }
}
