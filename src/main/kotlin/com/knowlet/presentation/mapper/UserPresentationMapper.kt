package com.knowlet.presentation.mapper

import com.knowlet.application.port.input.UserUseCase
import com.knowlet.domain.model.User
import com.knowlet.presentation.dto.CreateUserRequestDto
import com.knowlet.presentation.dto.UpdateUserRequestDto
import com.knowlet.presentation.dto.UserResponseDto
import org.springframework.stereotype.Component

@Component
class UserPresentationMapper {
    fun toResponseDto(user: User): UserResponseDto =
        UserResponseDto(
            id = user.id,
            createdAt = user.createdAt,
            deletedAt = user.deletedAt,
            username = user.username,
            firstName = user.firstName,
            lastName = user.lastName,
            email = user.email,
            phone = user.phone,
            birthday = user.birthday,
            lastSeen = user.lastSeen,
        )

    fun toCreateCommand(dto: CreateUserRequestDto): UserUseCase.CreateUserCommand =
        UserUseCase.CreateUserCommand(
            username = dto.username,
            firstName = dto.firstName,
            lastName = dto.lastName,
            email = dto.email,
            phone = dto.phone,
            birthday = dto.birthday,
        )

    fun toUpdateCommand(dto: UpdateUserRequestDto): UserUseCase.UpdateUserCommand =
        UserUseCase.UpdateUserCommand(
            firstName = dto.firstName,
            lastName = dto.lastName,
            phone = dto.phone,
        )
}
