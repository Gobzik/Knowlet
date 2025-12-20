package com.knowlet.application.service

import com.knowlet.application.port.output.UserRepositoryPort
import com.knowlet.common.util.JwtService
import com.knowlet.domain.model.User
import com.knowlet.infrastructure.persistence.repository.UserPasswordJpaRepository
import com.knowlet.presentation.dto.AuthResponseDto
import com.knowlet.presentation.dto.LoginRequestDto
import com.knowlet.presentation.dto.RegisterRequestDto
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

class AuthServiceTest {
    private lateinit var userRepository: UserRepositoryPort
    private lateinit var userPasswordRepository: UserPasswordJpaRepository
    private lateinit var passwordEncoder: PasswordEncoder
    private lateinit var jwtService: JwtService
    private lateinit var authenticationManager: AuthenticationManager
    private lateinit var tokenBlacklistService: TokenBlacklistService
    private lateinit var authService: AuthService

    @BeforeEach
    fun setUp() {
        userRepository = mockk()
        userPasswordRepository = mockk()
        passwordEncoder = mockk()
        jwtService = mockk()
        authenticationManager = mockk()
        tokenBlacklistService = mockk()

        authService =
            AuthService(
                userRepository,
                userPasswordRepository,
                passwordEncoder,
                jwtService,
                authenticationManager,
                tokenBlacklistService,
            )
    }

    @Test
    fun `register should create new user and save password`() {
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

        val savedUser =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now(),
                passwordHash = "password123",
                id = UUID.randomUUID(),
            )

        every { userRepository.save(any()) } returns savedUser
        every { passwordEncoder.encode("password123") } returns "hashedpassword"
        every { userPasswordRepository.save(any()) } returns mockk()

        val result = authService.register(request)

        assertThat(result.username).isEqualTo("testuser")
        assertThat(result.email).isEqualTo("test@example.com")
        verify { userRepository.save(any()) }
        verify { passwordEncoder.encode("password123") }
        verify { userPasswordRepository.save(any()) }
    }

    @Test
    fun `login should authenticate user and return tokens`() {
        val request =
            LoginRequestDto(
                identifier = "testuser",
                password = "password123",
            )

        val user =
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

        every { userRepository.findByUsername("testuser") } returns user
        every { authenticationManager.authenticate(any<UsernamePasswordAuthenticationToken>()) } returns mockk()
        every { userRepository.save(any()) } returns user
        every { jwtService.generateToken(user) } returns "access_token"
        every { jwtService.generateRefreshToken(user) } returns "refresh_token"

        val result = authService.login(request)

        assertThat(result.accessToken).isEqualTo("access_token")
        assertThat(result.refreshToken).isEqualTo("refresh_token")
        verify { authenticationManager.authenticate(any<UsernamePasswordAuthenticationToken>()) }
        verify { jwtService.generateToken(user) }
        verify { jwtService.generateRefreshToken(user) }
    }

    @Test
    fun `login should throw exception when user not found`() {
        val request =
            LoginRequestDto(
                identifier = "nonexistent",
                password = "password123",
            )

        every { userRepository.findByUsername("nonexistent") } returns null
        every { userRepository.findByEmail("nonexistent") } returns null

        assertThrows<UsernameNotFoundException> {
            authService.login(request)
        }
    }

    @Test
    fun `refreshToken should generate new tokens and blacklist old one`() {
        val refreshToken = "old_refresh_token"
        val username = "testuser"
        val user =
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

        every { jwtService.extractUsername(refreshToken) } returns username
        every { userRepository.findByUsername(username) } returns user
        every { jwtService.isTokenValid(refreshToken, user) } returns true
        every { jwtService.generateToken(user) } returns "new_access_token"
        every { jwtService.generateRefreshToken(user) } returns "new_refresh_token"
        every { jwtService.extractExpirationDate(refreshToken) } returns Date()
        every { tokenBlacklistService.blacklistToken(refreshToken, any()) } returns Unit

        val result = authService.refreshToken(refreshToken)

        assertThat(result.accessToken).isEqualTo("new_access_token")
        assertThat(result.refreshToken).isEqualTo("new_refresh_token")
        verify { tokenBlacklistService.blacklistToken(refreshToken, any()) }
    }

    @Test
    fun `logout should blacklist access token`() {
        val accessToken = "access_token"
        val expirationDate = Date()

        every { jwtService.extractExpirationDate(accessToken) } returns expirationDate
        every { tokenBlacklistService.blacklistToken(accessToken, expirationDate.time) } returns Unit

        authService.logout(accessToken)

        verify { tokenBlacklistService.blacklistToken(accessToken, expirationDate.time) }
    }

    @Test
    fun `login should update last seen when authentication succeeds`() {
        val request =
            LoginRequestDto(
                identifier = "testuser",
                password = "password123",
            )

        val user =
            User(
                username = "testuser",
                firstName = "Test",
                lastName = "User",
                email = "test@example.com",
                phone = "+1234567890",
                birthday = LocalDate.of(1990, 1, 1),
                lastSeen = LocalDateTime.now().minusDays(1),
                id = UUID.randomUUID(),
            )

        every { userRepository.findByUsername("testuser") } returns user
        every { authenticationManager.authenticate(any<UsernamePasswordAuthenticationToken>()) } returns mockk()
        every { userRepository.save(any()) } returns user
        every { jwtService.generateToken(user) } returns "access_token"
        every { jwtService.generateRefreshToken(user) } returns "refresh_token"

        authService.login(request)

        verify { userRepository.save(any()) }
    }

    @Test
    fun `login should find user by email when username not found`() {
        val request =
            LoginRequestDto(
                identifier = "test@example.com",
                password = "password123",
            )

        val user =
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

        every { userRepository.findByUsername("test@example.com") } returns null
        every { userRepository.findByEmail("test@example.com") } returns user
        every { authenticationManager.authenticate(any<UsernamePasswordAuthenticationToken>()) } returns mockk()
        every { userRepository.save(any()) } returns user
        every { jwtService.generateToken(user) } returns "access_token"
        every { jwtService.generateRefreshToken(user) } returns "refresh_token"

        val result = authService.login(request)

        assertThat(result.accessToken).isEqualTo("access_token")
        verify { userRepository.findByEmail("test@example.com") }
    }

    @Test
    fun `refreshToken should throw exception when token is invalid`() {
        val refreshToken = "invalid_refresh_token"
        val username = "testuser"

        every { jwtService.extractUsername(refreshToken) } returns username
        every { userRepository.findByUsername(username) } returns mockk()
        every { jwtService.isTokenValid(refreshToken, any()) } returns false

        assertThrows<RuntimeException> {
            authService.refreshToken(refreshToken)
        }
    }

    @Test
    fun `refreshToken should throw exception when user not found`() {
        val refreshToken = "refresh_token"
        val username = "nonexistent"

        every { jwtService.extractUsername(refreshToken) } returns username
        every { userRepository.findByUsername(username) } returns null

        assertThrows<UsernameNotFoundException> {
            authService.refreshToken(refreshToken)
        }
    }
}
