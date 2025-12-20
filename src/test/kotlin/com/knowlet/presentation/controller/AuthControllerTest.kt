package com.knowlet.presentation.controller

import com.fasterxml.jackson.databind.ObjectMapper
import com.knowlet.application.port.input.AuthUseCase
import com.knowlet.presentation.dto.*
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
import org.springframework.test.web.servlet.post
import java.time.LocalDate

@WebMvcTest(AuthController::class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {
    @Autowired
    private lateinit var mockMvc: MockMvc

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Autowired
    private lateinit var authUseCase: AuthUseCase

    @TestConfiguration
    class TestConfig {
        @Bean
        fun authUseCase(): AuthUseCase = mockk(relaxed = true)
    }

    @BeforeEach
    fun setUp() {
    }

    @Test
    fun `register should create user and return tokens`() {
        val request =
            RegisterRequestDto(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                password = "password123",
            )

        val authResponse = AuthResponseDto("access_token", "refresh_token")

        every { authUseCase.register(any()) } returns
            mockk {
                every { username } returns "testuser"
            }
        every { authUseCase.login(any()) } returns authResponse

        mockMvc
            .post("/api/v1/auth/register") {
                contentType = MediaType.APPLICATION_JSON
                content = objectMapper.writeValueAsString(request)
            }.andExpect {
                status { isCreated() }
                content { contentType(MediaType.APPLICATION_JSON) }
                jsonPath("$.accessToken") { value("access_token") }
                jsonPath("$.refreshToken") { value("refresh_token") }
            }
    }

    @Test
    fun `login should return tokens on successful authentication`() {
        val request =
            LoginRequestDto(
                identifier = "testuser",
                password = "password123",
            )

        val authResponse = AuthResponseDto("access_token", "refresh_token")

        every { authUseCase.login(request) } returns authResponse

        mockMvc
            .post("/api/v1/auth/login") {
                contentType = MediaType.APPLICATION_JSON
                content = objectMapper.writeValueAsString(request)
            }.andExpect {
                status { isOk() }
                content { contentType(MediaType.APPLICATION_JSON) }
                jsonPath("$.accessToken") { value("access_token") }
                jsonPath("$.refreshToken") { value("refresh_token") }
            }
    }

    @Test
    fun `logout should return no content`() {
        every { authUseCase.logout("access_token") } returns Unit

        mockMvc
            .post("/api/v1/auth/logout") {
                header("Authorization", "Bearer access_token")
            }.andExpect {
                status { isNoContent() }
            }
    }
}
