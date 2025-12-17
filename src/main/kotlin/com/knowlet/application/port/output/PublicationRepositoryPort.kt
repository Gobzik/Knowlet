package com.knowlet.application.port.output

import com.knowlet.domain.model.PublicationEntity
import org.springframework.stereotype.Component
import java.util.UUID

@Component
interface PublicationRepositoryPort {
    fun save(publication: PublicationEntity): PublicationEntity

    fun findById(id: UUID): PublicationEntity?

    fun existsById(id: UUID): Boolean

    fun findAll(): List<PublicationEntity>

    fun update(publication: PublicationEntity): PublicationEntity

    fun findByAuthorId(authorId: UUID): List<PublicationEntity>

    fun existsByDemoId(demoId: UUID): Boolean

    fun deleteById(id: UUID)
}
