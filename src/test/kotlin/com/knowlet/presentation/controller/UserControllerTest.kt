package com.knowlet.presentation.controller

import com.fasterxml.jackson.databind.ObjectMapper
import com.knowlet.application.port.input.UserUseCase
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.User
import com.knowlet.presentation.dto.CreateUserRequestDto
import com.knowlet.presentation.dto.UpdateUserRequestDto
import com.knowlet.presentation.dto.UserResponseDto
import com.knowlet.presentation.mapper.UserPresentationMapper
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.boot.test.context.TestConfiguration
import org.springframework.context.annotation.Bean
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.delete
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import org.springframework.test.web.servlet.put
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

@WebMvcTest(UserController::class)
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Autowired
    private lateinit var userUseCase: UserUseCase

    @Autowired
    private lateinit var mapper: UserPresentationMapper

    @TestConfiguration
    class TestConfig {
        @Bean
        fun userUseCase(): UserUseCase = mockk(relaxed = true)

        @Bean
        fun userPresentationMapper(): UserPresentationMapper = UserPresentationMapper()
    }

    private val testUser =
        User(
            username = "testuser",
            firstName = "Test",
            lastName = "User",
            email = "test@example.com",
            phone = "+1234567890",
            birthday = LocalDate.of(1990, 1, 1),
            lastSeen = LocalDateTime.now(),
            id = UUID.randomUUID(),
        )

    @BeforeEach
    fun setUp() {
        // Setup mocks
    }

    @Test
    fun `createUser should create and return user`() {
        val request =
            CreateUserRequestDto(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
            )

        every { userUseCase.createUser(any()) } returns testUser

        mockMvc
            .post("/api/v1/users") {
                contentType = MediaType.APPLICATION_JSON
                content = objectMapper.writeValueAsString(request)
            }.andExpect {
                status { isCreated() }
                content { contentType(MediaType.APPLICATION_JSON) }
                jsonPath("$.username") { value("testuser") }
                jsonPath("$.firstName") { value("Test") }
            }
    }

    @Test
    fun `getUserById should return user when found`() {
        every { userUseCase.getUserById(testUser.id) } returns testUser

        mockMvc
            .get("/api/v1/users/${testUser.id}") {
            }.andExpect {
                status { isOk() }
                jsonPath("$.id") { value(testUser.id.toString()) }
                jsonPath("$.username") { value("testuser") }
            }
    }

    @Test
    fun `getUserById should return 404 when user not found`() {
        val userId = UUID.randomUUID()
        every { userUseCase.getUserById(userId) } returns null

        mockMvc
            .get("/api/v1/users/$userId") {
            }.andExpect {
                status { isNotFound() }
            }
    }

    @Test
    fun `getAllUsers should return list of users`() {
        val users = listOf(testUser)
        every { userUseCase.getAllUsers() } returns users

        mockMvc
            .get("/api/v1/users") {
            }.andExpect {
                status { isOk() }
                jsonPath("$[0].username") { value("testuser") }
            }
    }

    @Test
    fun `updateUser should update and return user`() {
        val request =
            UpdateUserRequestDto(
                firstName = "Updated",
                lastName = "User",
                phone = "+0987654321",
            )

        val updatedUser = testUser.copy(firstName = "Updated", phone = "+0987654321")
        every { userUseCase.updateUser(testUser.id, any()) } returns updatedUser

        mockMvc
            .put("/api/v1/users/${testUser.id}") {
                contentType = MediaType.APPLICATION_JSON
                content = objectMapper.writeValueAsString(request)
            }.andExpect {
                status { isOk() }
                jsonPath("$.firstName") { value("Updated") }
                jsonPath("$.phone") { value("+0987654321") }
            }
    }

    @Test
    fun `updateUser should return 404 when user not found`() {
        val userId = UUID.randomUUID()
        val request =
            UpdateUserRequestDto(
                firstName = "Updated",
                lastName = "User",
                phone = "+0987654321",
            )

        every { userUseCase.updateUser(userId, any()) } throws EntityNotFoundException("User not found")

        mockMvc
            .put("/api/v1/users/$userId") {
                contentType = MediaType.APPLICATION_JSON
                content = objectMapper.writeValueAsString(request)
            }.andExpect {
                status { isNotFound() }
            }
    }

    @Test
    fun `deleteUser should return no content on success`() {
        every { userUseCase.deleteUser(testUser.id) } returns Unit

        mockMvc
            .delete("/api/v1/users/${testUser.id}") {
            }.andExpect {
                status { isNoContent() }
            }
    }

    @Test
    fun `deleteUser should return 404 when user not found`() {
        val userId = UUID.randomUUID()
        every { userUseCase.deleteUser(userId) } throws EntityNotFoundException("User not found")

        mockMvc
            .delete("/api/v1/users/$userId") {
            }.andExpect {
                status { isNotFound() }
            }
    }
}
