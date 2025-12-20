package com.knowlet.presentation.mapper

import com.knowlet.application.port.input.UserUseCase
import com.knowlet.domain.model.User
import com.knowlet.presentation.dto.CreateUserRequestDto
import com.knowlet.presentation.dto.UpdateUserRequestDto
import com.knowlet.presentation.dto.UserResponseDto
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

class UserPresentationMapperTest {
    private val mapper = UserPresentationMapper()

    @Test
    fun `toResponseDto should map User to UserResponseDto correctly`() {
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.of(2023, 12, 20, 10, 0),
                id = UUID.randomUUID(),
                createdAt = LocalDateTime.of(2023, 1, 1, 0, 0),
                deletedAt = null,
            )

        val result = mapper.toResponseDto(user)

        assertThat(result.id).isEqualTo(user.id)
        assertThat(result.createdAt).isEqualTo(user.createdAt)
        assertThat(result.deletedAt).isEqualTo(user.deletedAt)
        assertThat(result.username).isEqualTo("testuser")
        assertThat(result.firstName).isEqualTo("Test")
        assertThat(result.lastName).isEqualTo("User")
        assertThat(result.email).isEqualTo("test@example.com")
        assertThat(result.phone).isEqualTo("+1234567890")
        assertThat(result.birthday).isEqualTo(LocalDate.of(1990, 1, 1))
        assertThat(result.lastSeen).isEqualTo(LocalDateTime.of(2023, 12, 20, 10, 0))
    }

    @Test
    fun `toCreateCommand should map CreateUserRequestDto to CreateUserCommand correctly`() {
        val dto =
            CreateUserRequestDto(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
            )

        val result = mapper.toCreateCommand(dto)

        assertThat(result.username).isEqualTo("testuser")
        assertThat(result.firstName).isEqualTo("Test")
        assertThat(result.lastName).isEqualTo("User")
        assertThat(result.email).isEqualTo("test@example.com")
        assertThat(result.phone).isEqualTo("+1234567890")
        assertThat(result.birthday).isEqualTo(LocalDate.of(1990, 1, 1))
    }

    @Test
    fun `toUpdateCommand should map UpdateUserRequestDto to UpdateUserCommand correctly`() {
        val dto =
            UpdateUserRequestDto(
                firstName = "Updated",
                lastName = "User",
                phone = "+0987654321",
            )

        val result = mapper.toUpdateCommand(dto)

        assertThat(result.firstName).isEqualTo("Updated")
        assertThat(result.lastName).isEqualTo("User")
        assertThat(result.phone).isEqualTo("+0987654321")
        assertThat(result.lastSeen).isNull()
    }

    @Test
    fun `toResponseDto should handle deleted user correctly`() {
        val deletedAt = LocalDateTime.of(2023, 12, 20, 12, 0)
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.of(2023, 12, 20, 10, 0),
                id = UUID.randomUUID(),
                createdAt = LocalDateTime.of(2023, 1, 1, 0, 0),
                deletedAt = deletedAt,
            )

        val result = mapper.toResponseDto(user)

        assertThat(result.deletedAt).isEqualTo(deletedAt)
    }
}
