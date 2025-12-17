package com.knowlet.domain.model

import java.util.UUID

interface PublicationEntityRepository {
    fun save(publicationEntity: PublicationEntity): PublicationEntity

    fun findById(id: UUID): PublicationEntity?

    fun findAll(): List<PublicationEntity>

    fun existsById(id: UUID): Boolean

    fun deleteById(id: UUID)
    fun update(publication: PublicationEntity): PublicationEntity
    fun findByAuthorId(authorId: UUID): List<PublicationEntity>
    fun existsByDemoId(demoId: UUID): Boolean
}
