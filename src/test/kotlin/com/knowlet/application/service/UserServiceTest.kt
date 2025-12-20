package com.knowlet.application.service

import com.knowlet.application.port.input.UserUseCase
import com.knowlet.application.port.output.UserRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.User
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

class UserServiceTest {
    private lateinit var userRepository: UserRepositoryPort
    private lateinit var userService: UserService

    @BeforeEach
    fun setUp() {
        userRepository = mockk()
        userService = UserService(userRepository)
    }

    @Test
    fun `createUser should create and save new user`() {
        val command =
            UserUseCase.CreateUserCommand(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
            )

        val savedUser =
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

        every { userRepository.save(any()) } returns savedUser

        val result = userService.createUser(command)

        assertThat(result.username).isEqualTo("testuser")
        assertThat(result.firstName).isEqualTo("Test")
        assertThat(result.lastName).isEqualTo("User")
        verify { userRepository.save(any()) }
    }

    @Test
    fun `getUserById should return user when found`() {
        val userId = UUID.randomUUID()
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                id = userId,
            )

        every { userRepository.findById(userId) } returns user

        val result = userService.getUserById(userId)

        assertThat(result).isEqualTo(user)
        verify { userRepository.findById(userId) }
    }

    @Test
    fun `getUserById should return null when user not found`() {
        val userId = UUID.randomUUID()

        every { userRepository.findById(userId) } returns null

        val result = userService.getUserById(userId)

        assertThat(result).isNull()
        verify { userRepository.findById(userId) }
    }

    @Test
    fun `updateUser should update and save user`() {
        val userId = UUID.randomUUID()
        val existingUser =
            User(
                username = "testuser",
                firstName = "OldFirst",
                lastName = "OldLast",
                email = "test@example.com",
                phone = "1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now().minusDays(1),
                id = userId,
            )

        val command =
            UserUseCase.UpdateUserCommand(
                firstName = "NewFirst",
                lastName = "NewLast",
                phone = "+0987654321",
                lastSeen = LocalDateTime.now(),
            )

        val updatedUser =
            existingUser.copy(
                firstName = "NewFirst",
                lastName = "NewLast",
                phone = "+0987654321",
                lastSeen = command.lastSeen!!,
            )

        every { userRepository.findById(userId) } returns existingUser
        every { userRepository.save(any()) } returns updatedUser

        val result = userService.updateUser(userId, command)

        assertThat(result.firstName).isEqualTo("NewFirst")
        assertThat(result.lastName).isEqualTo("NewLast")
        assertThat(result.phone).isEqualTo("+0987654321")
        verify { userRepository.findById(userId) }
        verify { userRepository.save(any()) }
    }

    @Test
    fun `updateUser should throw exception when user not found`() {
        val userId = UUID.randomUUID()
        val command =
            UserUseCase.UpdateUserCommand(
                firstName = "NewFirst",
                lastName = "NewLast",
                phone = "+0987654321",
            )

        every { userRepository.findById(userId) } returns null

        assertThrows<EntityNotFoundException> {
            userService.updateUser(userId, command)
        }
    }

    @Test
    fun `deleteUser should soft delete active user`() {
        val userId = UUID.randomUUID()
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                id = userId,
            )

        every { userRepository.findById(userId) } returns user
        every { userRepository.save(any()) } returns user.copy(deletedAt = LocalDateTime.now())

        userService.deleteUser(userId)

        verify { userRepository.findById(userId) }
        verify { userRepository.save(any()) }
    }

    @Test
    fun `deleteUser should throw exception when user not found`() {
        val userId = UUID.randomUUID()

        every { userRepository.findById(userId) } returns null

        assertThrows<EntityNotFoundException> {
            userService.deleteUser(userId)
        }
    }

    @Test
    fun `getAllUsers should return only active users`() {
        val activeUser =
            User(
                username = "active",
                firstName = "Active",
                lastName = "User",
                email = "active@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                id = UUID.randomUUID(),
            )

        val deletedUser =
            User(
                username = "deleted",
                firstName = "Deleted",
                lastName = "User",
                email = "deleted@example.com",
                phone = "+0987654321",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                deletedAt = LocalDateTime.now(),
                id = UUID.randomUUID(),
            )

        every { userRepository.findAll() } returns listOf(activeUser, deletedUser)

        val result = userService.getAllUsers()

        assertThat(result).hasSize(1)
        assertThat(result.first()).isEqualTo(activeUser)
        verify { userRepository.findAll() }
    }

    @Test
    fun `updateUser should handle lastSeen update correctly`() {
        val userId = UUID.randomUUID()
        val existingUser =
            User(
                username = "testuser",
                firstName = "OldFirst",
                lastName = "OldLast",
                email = "test@example.com",
                phone = "1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now().minusDays(1),
                id = userId,
            )

        val newLastSeen = LocalDateTime.now()
        val command =
            UserUseCase.UpdateUserCommand(
                firstName = "NewFirst",
                lastName = "NewLast",
                phone = "+0987654321",
                lastSeen = newLastSeen,
            )

        val updatedUser =
            existingUser.copy(
                firstName = "NewFirst",
                lastName = "NewLast",
                phone = "+0987654321",
                lastSeen = newLastSeen,
            )

        every { userRepository.findById(userId) } returns existingUser
        every { userRepository.save(any()) } returns updatedUser

        val result = userService.updateUser(userId, command)

        assertThat(result.lastSeen).isEqualTo(newLastSeen)
        verify { userRepository.findById(userId) }
        verify { userRepository.save(any()) }
    }

    @Test
    fun `updateUser should keep existing lastSeen when not provided`() {
        val userId = UUID.randomUUID()
        val existingLastSeen = LocalDateTime.now().minusHours(1)
        val existingUser =
            User(
                username = "testuser",
                firstName = "OldFirst",
                lastName = "OldLast",
                email = "test@example.com",
                phone = "1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = existingLastSeen,
                id = userId,
            )

        val command =
            UserUseCase.UpdateUserCommand(
                firstName = "NewFirst",
                lastName = "NewLast",
                phone = "+0987654321",
            )

        val updatedUser =
            existingUser.copy(
                firstName = "NewFirst",
                lastName = "NewLast",
                phone = "+0987654321",
            )

        every { userRepository.findById(userId) } returns existingUser
        every { userRepository.save(any()) } returns updatedUser

        val result = userService.updateUser(userId, command)

        assertThat(result.lastSeen).isEqualTo(existingLastSeen)
        verify { userRepository.findById(userId) }
        verify { userRepository.save(any()) }
    }

    @Test
    fun `deleteUser should not delete already deleted user`() {
        val userId = UUID.randomUUID()
        val deletedUser =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                deletedAt = LocalDateTime.now().minusDays(1),
                id = userId,
            )

        every { userRepository.findById(userId) } returns deletedUser

        userService.deleteUser(userId)

        verify { userRepository.findById(userId) }
        verify(exactly = 0) { userRepository.save(any()) }
    }

    @Test
    fun `getAllUsers should return empty list when no users exist`() {
        every { userRepository.findAll() } returns emptyList()

        val result = userService.getAllUsers()

        assertThat(result).isEmpty()
        verify { userRepository.findAll() }
    }

    @Test
    fun `getAllUsers should filter out all deleted users`() {
        val deletedUser1 =
            User(
                username = "deleted1",
                firstName = "Deleted",
                lastName = "User1",
                email = "deleted1@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                deletedAt = LocalDateTime.now(),
                id = UUID.randomUUID(),
            )

        val deletedUser2 =
            User(
                username = "deleted2",
                firstName = "Deleted",
                lastName = "User2",
                email = "deleted2@example.com",
                phone = "+0987654321",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                deletedAt = LocalDateTime.now().minusHours(1),
                id = UUID.randomUUID(),
            )

        every { userRepository.findAll() } returns listOf(deletedUser1, deletedUser2)

        val result = userService.getAllUsers()

        assertThat(result).isEmpty()
        verify { userRepository.findAll() }
    }
}
