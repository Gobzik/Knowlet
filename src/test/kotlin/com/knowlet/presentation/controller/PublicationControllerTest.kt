package com.knowlet.presentation.controller

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.knowlet.application.port.input.CreatePublicationUseCase
import com.knowlet.application.port.input.DeletePublicationUseCase
import com.knowlet.application.port.input.DeletePublicationUseCase.DeletePublicationCommand
import com.knowlet.application.port.input.GetPublicationUseCase
import com.knowlet.application.port.input.UpdatePublicationUseCase
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.Publication
import com.knowlet.presentation.dto.CreatePublicationRequest
import com.knowlet.presentation.dto.UpdatePublicationRequest
import com.knowlet.presentation.exception.GlobalExceptionHandler
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.*
import org.springframework.test.web.servlet.setup.MockMvcBuilders
import java.time.LocalDateTime
import java.util.UUID

class PublicationControllerTest {
    private val createPublicationUseCase: CreatePublicationUseCase = mockk()
    private val updatePublicationUseCase: UpdatePublicationUseCase = mockk()
    private val deletePublicationUseCase: DeletePublicationUseCase = mockk()
    private val getPublicationUseCase: GetPublicationUseCase = mockk()
    private val objectMapper: ObjectMapper =
        jacksonObjectMapper().apply {
            registerModule(JavaTimeModule())
        }
    private lateinit var mockMvc: MockMvc

    @BeforeEach
    fun setUp() {
        val controller =
            PublicationController(
                createPublicationUseCase,
                updatePublicationUseCase,
                deletePublicationUseCase,
                getPublicationUseCase,
            )
        mockMvc =
            MockMvcBuilders
                .standaloneSetup(controller)
                .setControllerAdvice(GlobalExceptionHandler())
                .build()
    }

    @Nested
    inner class CreatePublication {
        @Test
        fun `should create publication successfully`() {
            val request =
                CreatePublicationRequest(
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                )

            val createdPublication =
                Publication(
                    id = UUID.randomUUID(),
                    name = request.name,
                    description = request.description,
                    authorId = request.authorId,
                    demoId = request.demoId,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { createPublicationUseCase.createPublication(any()) } returns createdPublication

            mockMvc
                .perform(
                    post("/api/v1/publications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)),
                ).andExpect(status().isCreated)
                .andExpect(header().string("Location", "/api/vq/publications/${createdPublication.id}"))
                .andExpect(jsonPath("$.id").value(createdPublication.id.toString()))
                .andExpect(jsonPath("$.name").value("Test Publication"))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.authorId").value(request.authorId.toString()))
                .andExpect(jsonPath("$.demoId").value(request.demoId.toString()))

            verify(exactly = 1) { createPublicationUseCase.createPublication(any()) }
        }

        @Test
        fun `should return bad request when validation fails`() {
            val invalidRequest =
                CreatePublicationRequest(
                    name = "",
                    description = "",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                )

            mockMvc
                .perform(
                    post("/api/v1/publications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)),
                ).andExpect(status().isBadRequest)
        }
    }

    @Nested
    inner class GetPublicationById {
        @Test
        fun `should return publication by id`() {
            val id = UUID.randomUUID()
            val publication =
                Publication(
                    id = id,
                    name = "Test Publication",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { getPublicationUseCase.getById(id) } returns publication

            mockMvc
                .perform(get("/api/v1/publications/$id"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.name").value("Test Publication"))
                .andExpect(jsonPath("$.description").value("Test Description"))

            verify(exactly = 1) { getPublicationUseCase.getById(id) }
        }

        @Test
        fun `should return not found when publication does not exist`() {
            val id = UUID.randomUUID()
            every { getPublicationUseCase.getById(id) } throws
                EntityNotFoundException("Publication with id: $id does not exist")

            mockMvc
                .perform(get("/api/v1/publications/$id"))
                .andExpect(status().isNotFound)
                .andExpect(jsonPath("$.error").value("Entity Not Found"))
                .andExpect(jsonPath("$.message").value("Publication with id: $id does not exist"))

            verify(exactly = 1) { getPublicationUseCase.getById(id) }
        }
    }

    @Nested
    inner class GetAllPublications {
        @Test
        fun `should return all publications with pagination`() {
            val publications =
                listOf(
                    Publication(
                        id = UUID.randomUUID(),
                        name = "Publication 1",
                        description = "Description 1",
                        authorId = UUID.randomUUID(),
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                        updatedAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                    Publication(
                        id = UUID.randomUUID(),
                        name = "Publication 2",
                        description = "Description 2",
                        authorId = UUID.randomUUID(),
                        demoId = UUID.randomUUID(),
                        createdAt = LocalDateTime.now(),
                        updatedAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                )

            every { getPublicationUseCase.getAll() } returns publications

            mockMvc
                .perform(get("/api/v1/publications?page=1&pageSize=10"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.publications").isArray)
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.pageSize").value(10))

            verify(exactly = 1) { getPublicationUseCase.getAll() }
        }

        @Test
        fun `should use default pagination parameters`() {
            every { getPublicationUseCase.getAll() } returns emptyList()

            mockMvc
                .perform(get("/api/v1/publications"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.pageSize").value(10))
        }
    }

    @Nested
    inner class GetPublicationsByAuthor {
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
                        updatedAt = LocalDateTime.now(),
                        deletedAt = null,
                    ),
                )

            every { getPublicationUseCase.getByAuthorId(authorId) } returns publications

            mockMvc
                .perform(get("/api/v1/publications/author/$authorId?page=1&pageSize=10"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.publications").isArray)

            verify(exactly = 1) { getPublicationUseCase.getByAuthorId(authorId) }
        }
    }

    @Nested
    inner class CheckPublicationExists {
        @Test
        fun `should return ok when publication exists`() {
            val id = UUID.randomUUID()
            every { getPublicationUseCase.existsById(id) } returns true

            mockMvc
                .perform(head("/api/v1/publications/$id"))
                .andExpect(status().isOk)

            verify(exactly = 1) { getPublicationUseCase.existsById(id) }
        }

        @Test
        fun `should return not found when publication does not exist`() {
            val id = UUID.randomUUID()
            every { getPublicationUseCase.existsById(id) } returns false

            mockMvc
                .perform(head("/api/v1/publications/$id"))
                .andExpect(status().isNotFound)

            verify(exactly = 1) { getPublicationUseCase.existsById(id) }
        }
    }

    @Nested
    inner class UpdatePublication {
        @Test
        fun `should update publication with PUT`() {
            val id = UUID.randomUUID()
            val request =
                UpdatePublicationRequest(
                    name = "Updated Publication",
                    description = "Updated Description",
                )

            val updatedPublication =
                Publication(
                    id = id,
                    name = request.name!!,
                    description = request.description!!,
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { updatePublicationUseCase.updatePublication(any()) } returns updatedPublication

            mockMvc
                .perform(
                    put("/api/v1/publications/$id")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)),
                ).andExpect(status().isOk)
                .andExpect(jsonPath("$.name").value("Updated Publication"))

            verify(exactly = 1) { updatePublicationUseCase.updatePublication(any()) }
        }

        @Test
        fun `should update publication with PATCH`() {
            val id = UUID.randomUUID()
            val request = UpdatePublicationRequest(name = "Patched Publication")

            val updatedPublication =
                Publication(
                    id = id,
                    name = request.name!!,
                    description = "Original",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { updatePublicationUseCase.updatePublication(any()) } returns updatedPublication

            mockMvc
                .perform(
                    patch("/api/v1/publications/$id")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)),
                ).andExpect(status().isOk)
                .andExpect(jsonPath("$.name").value("Patched Publication"))

            verify(exactly = 1) { updatePublicationUseCase.updatePublication(any()) }
        }
    }

    @Nested
    inner class DeletePublication {
        @Test
        fun `should delete publication successfully`() {
            val id = UUID.randomUUID()
            every { deletePublicationUseCase.deletePublication(any()) } returns Unit

            mockMvc
                .perform(delete("/api/v1/publications/$id"))
                .andExpect(status().isNoContent)

            verify(exactly = 1) { deletePublicationUseCase.deletePublication(any<DeletePublicationCommand>()) }
        }
    }

    @Nested
    inner class SearchPublications {
        @Test
        fun `should search publications by name`() {
            val publication =
                Publication(
                    id = UUID.randomUUID(),
                    name = "Test Publication",
                    description = "Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { getPublicationUseCase.getAll() } returns listOf(publication)

            mockMvc
                .perform(get("/api/v1/publications/search?nameContains=Test"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.publications").isArray)

            verify(exactly = 1) { getPublicationUseCase.getAll() }
        }

        @Test
        fun `should search publications by description`() {
            val publication =
                Publication(
                    id = UUID.randomUUID(),
                    name = "Test",
                    description = "Test Description",
                    authorId = UUID.randomUUID(),
                    demoId = UUID.randomUUID(),
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { getPublicationUseCase.getAll() } returns listOf(publication)

            mockMvc
                .perform(get("/api/v1/publications/search?descriptionContains=Test"))
                .andExpect(status().isOk)

            verify(exactly = 1) { getPublicationUseCase.getAll() }
        }

        @Test
        fun `should search publications by demo id`() {
            val demoId = UUID.randomUUID()
            val publication =
                Publication(
                    id = UUID.randomUUID(),
                    name = "Test",
                    description = "Description",
                    authorId = UUID.randomUUID(),
                    demoId = demoId,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            every { getPublicationUseCase.getAll() } returns listOf(publication)

            mockMvc
                .perform(get("/api/v1/publications/search?demoId=$demoId"))
                .andExpect(status().isOk)

            verify(exactly = 1) { getPublicationUseCase.getAll() }
        }

        @Test
        fun `should use default pagination for search`() {
            every { getPublicationUseCase.getAll() } returns emptyList()

            mockMvc
                .perform(get("/api/v1/publications/search"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.page").value(1))
                .andExpect(jsonPath("$.pageSize").value(20))
        }
    }
}
