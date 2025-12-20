package com.knowlet.presentation.controller

import com.knowlet.application.port.input.AuthUseCase
import com.knowlet.presentation.dto.AuthResponseDto
import com.knowlet.presentation.dto.LoginRequestDto
import com.knowlet.presentation.dto.RefreshTokenRequestDto
import com.knowlet.presentation.dto.RegisterRequestDto
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val authUseCase: AuthUseCase,
) {
    @PostMapping("/register")
    fun register(
        @RequestBody request: RegisterRequestDto,
    ): ResponseEntity<AuthResponseDto> {
        val user = authUseCase.register(request)
        val loginRequest = LoginRequestDto(user.username, request.password)
        val response = authUseCase.login(loginRequest)
        return ResponseEntity(response, HttpStatus.CREATED)
    }

    @PostMapping("/login")
    fun login(
        @RequestBody request: LoginRequestDto,
    ): ResponseEntity<AuthResponseDto> {
        val response = authUseCase.login(request)
        return ResponseEntity.ok(response)
    }

    @PostMapping("/refresh-token")
    fun refreshToken(
        @RequestBody request: RefreshTokenRequestDto,
    ): ResponseEntity<AuthResponseDto> {
        val response = authUseCase.refreshToken(request.refreshToken)
        return ResponseEntity.ok(response)
    }

    @PostMapping("/logout")
    fun logout(
        @RequestHeader("Authorization") authHeader: String,
    ): ResponseEntity<Void> {
        val accessToken = authHeader.substringAfter("Bearer ")
        authUseCase.logout(accessToken)
        return ResponseEntity.noContent().build()
    }
}
