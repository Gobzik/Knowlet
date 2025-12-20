package com.knowlet.presentation.dto

import jakarta.validation.Validation
import jakarta.validation.Validator
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.time.LocalDate

class AuthDtoValidationTest {
    private lateinit var validator: Validator

    @BeforeEach
    fun setUp() {
        val factory = Validation.buildDefaultValidatorFactory()
        validator = factory.validator
    }

    @Test
    fun `RegisterRequestDto should validate successfully with valid data`() {
        val dto =
            RegisterRequestDto(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                password = "password123",
            )

        val violations = validator.validate(dto)

        assertThat(violations).isEmpty()
    }

    @Test
    fun `RegisterRequestDto should fail validation with blank username`() {
        val dto =
            RegisterRequestDto(
                username = "",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                password = "password123",
            )

        val violations = validator.validate(dto)

        assertThat(violations).hasSize(1)
        assertThat(violations.first().message).isEqualTo("Username is required")
    }

    @Test
    fun `RegisterRequestDto should fail validation with invalid email`() {
        val dto =
            RegisterRequestDto(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "invalid-email",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                password = "password123",
            )

        val violations = validator.validate(dto)

        assertThat(violations).hasSize(1)
        assertThat(violations.first().message).isEqualTo("Email must be valid")
    }

    @Test
    fun `RegisterRequestDto should fail validation with short password`() {
        val dto =
            RegisterRequestDto(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                password = "123",
            )

        val violations = validator.validate(dto)

        assertThat(violations).hasSize(1)
        assertThat(violations.first().message).isEqualTo("Password must be at least 8 characters")
    }

    @Test
    fun `LoginRequestDto should validate successfully with valid data`() {
        val dto =
            LoginRequestDto(
                identifier = "testuser",
                password = "password123",
            )

        val violations = validator.validate(dto)

        assertThat(violations).isEmpty()
    }

    @Test
    fun `LoginRequestDto should fail validation with blank identifier`() {
        val dto =
            LoginRequestDto(
                identifier = "",
                password = "password123",
            )

        val violations = validator.validate(dto)

        assertThat(violations).hasSize(1)
        assertThat(violations.first().message).isEqualTo("Username or email is required")
    }

    @Test
    fun `RefreshTokenRequestDto should validate successfully with valid data`() {
        val dto = RefreshTokenRequestDto("refresh_token")

        val violations = validator.validate(dto)

        assertThat(violations).isEmpty()
    }

    @Test
    fun `RefreshTokenRequestDto should fail validation with blank token`() {
        val dto = RefreshTokenRequestDto("")

        val violations = validator.validate(dto)

        assertThat(violations).hasSize(1)
        assertThat(violations.first().message).isEqualTo("Refresh token is required")
    }
}
