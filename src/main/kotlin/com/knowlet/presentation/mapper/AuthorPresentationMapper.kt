package com.knowlet.presentation.mapper

import com.knowlet.domain.model.Author
import com.knowlet.presentation.dto.AuthorDto

object AuthorPresentationMapper {
    fun toDto(author: Author): AuthorDto =
        AuthorDto(
            id = author.id,
            userId = author.userId,
        )
}
