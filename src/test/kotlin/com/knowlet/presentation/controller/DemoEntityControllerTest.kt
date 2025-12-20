package com.knowlet.presentation.controller

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.knowlet.application.port.input.CreateDemoEntityUseCase
import com.knowlet.application.port.input.DeleteDemoEntityUseCase
import com.knowlet.application.port.input.GetDemoEntityUseCase
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.DemoEntity
import com.knowlet.presentation.dto.CreateDemoEntityRequest
import com.knowlet.presentation.dto.GenerateDemoRequest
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

class DemoEntityControllerTest {

    private val createDemoEntityUseCase: CreateDemoEntityUseCase = mockk()
    private val getDemoEntityUseCase: GetDemoEntityUseCase = mockk()
    private val deleteDemoEntityUseCase: DeleteDemoEntityUseCase = mockk()
    private val objectMapper: ObjectMapper = jacksonObjectMapper().apply {
        registerModule(JavaTimeModule())
    }
    private lateinit var mockMvc: MockMvc

    @BeforeEach
    fun setUp() {
        val controller = DemoEntityController(
            createDemoEntityUseCase,
            getDemoEntityUseCase,
            deleteDemoEntityUseCase
        )
        mockMvc = MockMvcBuilders.standaloneSetup(controller)
            .setControllerAdvice(GlobalExceptionHandler())
            .build()
    }

    @Nested
    inner class CreateDemoEntity {
        @Test
        fun `should create demo entity successfully`() {

            val request = CreateDemoEntityRequest(
                description = "Test Description",
                longDescription = "Test Long Description",
                demoPath = "/test/path",
                authIntegrated = true
            )

            val createdEntity = DemoEntity(
                id = UUID.randomUUID(),
                description = request.description,
                longDescription = request.longDescription,
                demoPath = request.demoPath,
                authIntegrated = request.authIntegrated,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now(),
                deletedAt = null
            )

            every { createDemoEntityUseCase.createDemoEntity(any()) } returns createdEntity


            mockMvc.perform(
                post("/api/v1/demo-entities")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request))
            )
                .andExpect(status().isCreated)
                .andExpect(header().string("Location", "/api/v1/demo-entities/${createdEntity.id}"))
                .andExpect(jsonPath("$.id").value(createdEntity.id.toString()))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.long_description").value("Test Long Description"))
                .andExpect(jsonPath("$.demo_path").value("/test/path"))
                .andExpect(jsonPath("$.auth_integrated").value(true))

            verify(exactly = 1) { createDemoEntityUseCase.createDemoEntity(any()) }
        }

        @Test
        fun `should return bad request when validation fails`() {

            val invalidRequest = """
                {
                    "description": "",
                    "long_description": "",
                    "auth_integrated": false
                }
            """.trimIndent()


            mockMvc.perform(
                post("/api/v1/demo-entities")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(invalidRequest)
            )
                .andExpect(status().isBadRequest)
        }
    }

    @Nested
    inner class GetDemoEntityById {
        @Test
        fun `should return demo entity by id`() {

            val id = UUID.randomUUID()
            val entity = DemoEntity(
                id = id,
                description = "Test Description",
                longDescription = "Test Long Description",
                demoPath = "/test/path",
                authIntegrated = true,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now(),
                deletedAt = null
            )

            every { getDemoEntityUseCase.getById(id) } returns entity


            mockMvc.perform(get("/api/v1/demo-entities/$id"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.description").value("Test Description"))
                .andExpect(jsonPath("$.long_description").value("Test Long Description"))

            verify(exactly = 1) { getDemoEntityUseCase.getById(id) }
        }

        @Test
        fun `should return not found when entity does not exist`() {

            val id = UUID.randomUUID()
            every { getDemoEntityUseCase.getById(id) } throws EntityNotFoundException("Entity with id $id not found")


            mockMvc.perform(get("/api/v1/demo-entities/$id"))
                .andExpect(status().isNotFound)
                .andExpect(jsonPath("$.error").value("Entity Not Found"))

            verify(exactly = 1) { getDemoEntityUseCase.getById(id) }
        }
    }

    @Nested
    inner class GetDemoEntityByPath {
        @Test
        fun `should return demo entity by demo path`() {

            val demoPath = "test-path"
            val entity = DemoEntity(
                id = UUID.randomUUID(),
                description = "Test Description",
                longDescription = "Test Long Description",
                demoPath = demoPath,
                authIntegrated = false,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now(),
                deletedAt = null
            )

            every { getDemoEntityUseCase.getByDemoPath(demoPath) } returns entity


            mockMvc.perform(get("/api/v1/demo-entities/path/$demoPath"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.id").value(entity.id.toString()))
                .andExpect(jsonPath("$.demo_path").value(demoPath))

            verify(exactly = 1) { getDemoEntityUseCase.getByDemoPath(demoPath) }
        }
    }

    @Nested
    inner class GetAllDemoEntities {
        @Test
        fun `should return all demo entities with pagination`() {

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

            every { getDemoEntityUseCase.getAll() } returns entities


            mockMvc.perform(get("/api/v1/demo-entities?page=1&pageSize=10"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.data").isArray)
                .andExpect(jsonPath("$.meta.page").value(1))
                .andExpect(jsonPath("$.meta.perSize").value(10))

            verify(exactly = 1) { getDemoEntityUseCase.getAll() }
        }

        @Test
        fun `should use default pagination parameters`() {

            every { getDemoEntityUseCase.getAll() } returns emptyList()


            mockMvc.perform(get("/api/v1/demo-entities"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.meta.page").value(1))
                .andExpect(jsonPath("$.meta.perSize").value(10))
        }
    }

    @Nested
    inner class CheckDemoEntityExists {
        @Test
        fun `should return ok when entity exists`() {

            val id = UUID.randomUUID()
            every { getDemoEntityUseCase.existsById(id) } returns true


            mockMvc.perform(head("/api/v1/demo-entities/$id"))
                .andExpect(status().isOk)

            verify(exactly = 1) { getDemoEntityUseCase.existsById(id) }
        }

        @Test
        fun `should return not found when entity does not exist`() {

            val id = UUID.randomUUID()
            every { getDemoEntityUseCase.existsById(id) } returns false


            mockMvc.perform(head("/api/v1/demo-entities/$id"))
                .andExpect(status().isNotFound)

            verify(exactly = 1) { getDemoEntityUseCase.existsById(id) }
        }
    }

    @Nested
    inner class DeleteDemoEntity {
        @Test
        fun `should delete demo entity successfully`() {

            val id = UUID.randomUUID()
            every { deleteDemoEntityUseCase.deleteById(id) } returns true


            mockMvc.perform(delete("/api/v1/demo-entities/$id"))
                .andExpect(status().isNoContent)

            verify(exactly = 1) { deleteDemoEntityUseCase.deleteById(id) }
        }
    }

    @Nested
    inner class SearchDemoEntities {
        @Test
        fun `should search demo entities by description`() {

            val entity = DemoEntity(
                id = UUID.randomUUID(),
                description = "Test Description",
                longDescription = "Long Description",
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            every { getDemoEntityUseCase.getAll() } returns listOf(entity)


            mockMvc.perform(get("/api/v1/demo-entities/search?descriptionContains=Test"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.data").isArray)

            verify(exactly = 1) { getDemoEntityUseCase.getAll() }
        }

        @Test
        fun `should search demo entities by auth integrated`() {

            val entity = DemoEntity(
                id = UUID.randomUUID(),
                description = "Test",
                longDescription = "Long",
                authIntegrated = true,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now()
            )

            every { getDemoEntityUseCase.getAll() } returns listOf(entity)


            mockMvc.perform(get("/api/v1/demo-entities/search?authIntegrated=true"))
                .andExpect(status().isOk)

            verify(exactly = 1) { getDemoEntityUseCase.getAll() }
        }

        @Test
        fun `should use default pagination for search`() {

            every { getDemoEntityUseCase.getAll() } returns emptyList()


            mockMvc.perform(get("/api/v1/demo-entities/search"))
                .andExpect(status().isOk)
                .andExpect(jsonPath("$.meta.page").value(1))
                .andExpect(jsonPath("$.meta.perSize").value(20))
        }
    }

    @Nested
    inner class GenerateDemo {
        @Test
        fun `should generate demo`() {

            val request = GenerateDemoRequest(description = "Test Generation")


            mockMvc.perform(
                post("/api/v1/demo-entities/generate")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(request))
            )
                .andExpect(status().isNoContent)
        }
    }
}
