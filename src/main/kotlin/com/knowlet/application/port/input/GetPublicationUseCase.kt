package com.knowlet.application.port.input

import com.knowlet.domain.model.PublicationEntity
import java.util.UUID

interface GetPublicationUseCase {
    fun getById(id: UUID): PublicationEntity?

    fun getAll(): List<PublicationEntity>

    fun existsById(id: UUID): Boolean

    fun getByAuthorId(authorId: UUID): List<PublicationEntity>
}
