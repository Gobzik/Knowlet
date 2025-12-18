package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.Author
import com.knowlet.infrastructure.persistence.entity.AuthorJpaEntity

object AuthorMapper {
    fun toJpa(author: Author): AuthorJpaEntity =
        AuthorJpaEntity(
            id = author.id,
            userId = author.userId,
        )

    fun toDomain(entity: AuthorJpaEntity): Author =
        Author(
            id = entity.id,
            userId = entity.userId,
        )
}
