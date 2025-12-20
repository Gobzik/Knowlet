package com.knowlet.application.port.input

import com.knowlet.domain.model.Publication
import java.util.UUID

interface GetPublicationUseCase {
    fun getById(id: UUID): Publication

    fun getAll(): List<Publication>

    fun existsById(id: UUID): Boolean

    fun getByAuthorId(authorId: UUID): List<Publication>
}
