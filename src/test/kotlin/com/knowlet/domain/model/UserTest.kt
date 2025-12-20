package com.knowlet.domain.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

class UserTest {
    @Test
    fun `should implement UserDetails correctly`() {
        val birthday = LocalDate.of(1990, 1, 1)
        val lastSeen = LocalDateTime.now()
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
                passwordHash = "hashedpassword",
            )

        assertThat(user.username).isEqualTo("testuser")
        assertThat(user.password).isEqualTo("hashedpassword")
        assertThat(user.authorities).isEmpty()
        assertThat(user.isAccountNonExpired).isTrue()
        assertThat(user.isAccountNonLocked).isTrue()
        assertThat(user.isCredentialsNonExpired).isTrue()
        assertThat(user.isEnabled).isTrue()
    }

    @Test
    fun `should create user with default values`() {
        val birthday = LocalDate.of(1990, 1, 1)
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = LocalDateTime.now(),
            )

        assertThat(user.id).isNotNull()
        assertThat(user.createdAt).isNotNull()
        assertThat(user.deletedAt).isNull()
        assertThat(user.passwordHash).isNull()
    }

    @Test
    fun `should support data class operations`() {
        val birthday = LocalDate.of(1990, 1, 1)
        val lastSeen = LocalDateTime.now()
        val user1 =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
            )
        val user2 = user1.copy(username = "newuser")

        assertThat(user1.username).isEqualTo("testuser")
        assertThat(user2.username).isEqualTo("newuser")
        assertThat(user1).isNotEqualTo(user2)
    }

    @Test
    fun `should handle password hash correctly`() {
        val birthday = LocalDate.of(1990, 1, 1)
        val lastSeen = LocalDateTime.now()
        val userWithPassword =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
                passwordHash = "hashedpassword",
            )

        val userWithoutPassword =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
            )

        assertThat(userWithPassword.password).isEqualTo("hashedpassword")
        assertThat(userWithoutPassword.password).isNull()
    }

    @Test
    fun `should have correct default authorities`() {
        val birthday = LocalDate.of(1990, 1, 1)
        val lastSeen = LocalDateTime.now()
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
            )

        assertThat(user.authorities).isEmpty()
    }

    @Test
    fun `should be enabled by default`() {
        val birthday = LocalDate.of(1990, 1, 1)
        val lastSeen = LocalDateTime.now()
        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
            )

        assertThat(user.isEnabled).isTrue()
        assertThat(user.isAccountNonExpired).isTrue()
        assertThat(user.isAccountNonLocked).isTrue()
        assertThat(user.isCredentialsNonExpired).isTrue()
    }

    @Test
    fun `should generate unique IDs for different users`() {
        val birthday = LocalDate.of(1990, 1, 1)
        val lastSeen = LocalDateTime.now()
        val user1 =
            User(
                username = "user1",
                firstName = "Test",
                lastName = "User",
                email = "user1@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
            )
        val user2 =
            User(
                username = "user2",
                firstName = "Test",
                lastName = "User",
                email = "user2@example.com",
                phone = "+1234567890",
                birthday = birthday,
                lastSeen = lastSeen,
            )

        assertThat(user1.id).isNotEqualTo(user2.id)
    }
}
