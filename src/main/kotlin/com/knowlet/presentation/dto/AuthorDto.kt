package com.knowlet.presentation.dto

import java.util.UUID

data class AuthorDto(
    val id: UUID,
    val userId: UUID,
)

data class UpdateAuthorRequest(
    var userId: UUID = UUID.randomUUID(),
)
