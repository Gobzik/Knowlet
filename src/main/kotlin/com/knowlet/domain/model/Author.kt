package com.knowlet.domain.model

import java.util.UUID

data class Author(
    val id: UUID,
    val userId: UUID,
) {
    fun updateUser(userId: UUID): Author = copy(userId = userId)
}
