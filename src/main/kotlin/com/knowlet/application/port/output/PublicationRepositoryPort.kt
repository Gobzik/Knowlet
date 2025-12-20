package com.knowlet.application.port.output

import com.knowlet.domain.model.Publication
import java.util.UUID

interface PublicationRepositoryPort {
    fun save(publication: Publication): Publication

    fun findById(id: UUID): Publication?

    fun findAll(): List<Publication>

    fun existsById(id: UUID): Boolean

    fun deleteById(id: UUID)

    fun update(publication: Publication): Publication

    fun findByAuthorId(authorId: UUID): List<Publication>

    fun existsByDemoId(demoId: UUID): Boolean
}
