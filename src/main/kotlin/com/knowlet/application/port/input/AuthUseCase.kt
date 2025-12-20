package com.knowlet.application.port.input

import com.knowlet.domain.model.User
import com.knowlet.presentation.dto.AuthResponseDto
import com.knowlet.presentation.dto.LoginRequestDto
import com.knowlet.presentation.dto.RegisterRequestDto

interface AuthUseCase {
    fun register(request: RegisterRequestDto): User

    fun login(request: LoginRequestDto): AuthResponseDto

    fun refreshToken(refreshToken: String): AuthResponseDto

    fun logout(accessToken: String)
}
