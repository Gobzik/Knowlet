package com.knowlet.application.service

import com.knowlet.application.port.input.AuthUseCase
import com.knowlet.application.port.output.UserRepositoryPort
import com.knowlet.common.util.JwtService
import com.knowlet.domain.model.User
import com.knowlet.infrastructure.persistence.entity.UserPasswordJpaEntity
import com.knowlet.infrastructure.persistence.repository.UserPasswordJpaRepository
import com.knowlet.presentation.dto.AuthResponseDto
import com.knowlet.presentation.dto.LoginRequestDto
import com.knowlet.presentation.dto.RegisterRequestDto
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDateTime
import java.util.*

@Service
@Transactional
class AuthService(
    private val userRepository: UserRepositoryPort,
    private val userPasswordRepository: UserPasswordJpaRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtService: JwtService,
    private val authenticationManager: AuthenticationManager,
    private val tokenBlacklistService: TokenBlacklistService,
) : AuthUseCase {
    override fun register(request: RegisterRequestDto): User {
        val newUser =
            User(
                username = request.username,
                firstName = request.firstName,
                lastName = request.lastName,
                email = request.email,
                phone = request.phone,
                birthday = request.birthday,
                lastSeen = LocalDateTime.now(),
                passwordHash = request.password,
            )
        val savedUser = userRepository.save(newUser)

        val hashedPassword = passwordEncoder.encode(request.password)
        val userPassword =
            UserPasswordJpaEntity(
                id = UUID.randomUUID(),
                userId = savedUser.id,
                passwordHash = hashedPassword,
            )
        userPasswordRepository.save(userPassword)

        return savedUser
    }

    override fun login(request: LoginRequestDto): AuthResponseDto {
        val key = request.identifier

        val user =
            userRepository.findByUsername(request.identifier)
                ?: userRepository.findByEmail(request.identifier)
                ?: throw UsernameNotFoundException("User not found")

        try {
            authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken(
                    user.username,
                    request.password,
                ),
            )

            val updatedUser = user.copy(lastSeen = LocalDateTime.now())
            userRepository.save(updatedUser)

            val accessToken = jwtService.generateToken(user)
            val refreshToken = jwtService.generateRefreshToken(user)

            return AuthResponseDto(accessToken, refreshToken)
        } catch (e: Exception) {
            throw RuntimeException("Invalid credentials")
        }
    }

    override fun refreshToken(refreshToken: String): AuthResponseDto {
        val username = jwtService.extractUsername(refreshToken)
        val user =
            userRepository.findByUsername(username)
                ?: throw UsernameNotFoundException("User not found")

        if (jwtService.isTokenValid(refreshToken, user)) {
            val newAccessToken = jwtService.generateToken(user)
            val newRefreshToken = jwtService.generateRefreshToken(user)

            val expirationDate = jwtService.extractExpirationDate(refreshToken)
            val expirationMillis = expirationDate.time
            tokenBlacklistService.blacklistToken(refreshToken, expirationMillis)

            return AuthResponseDto(newAccessToken, newRefreshToken)
        } else {
            throw RuntimeException("Invalid or expired refresh token")
        }
    }

    override fun logout(accessToken: String) {
        val expirationDate = jwtService.extractExpirationDate(accessToken)
        val expirationMillis = expirationDate.time

        tokenBlacklistService.blacklistToken(accessToken, expirationMillis)
    }
}
