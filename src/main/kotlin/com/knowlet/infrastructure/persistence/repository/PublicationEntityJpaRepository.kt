package com.knowlet.infrastructure.persistence.repository

import com.knowlet.infrastructure.persistence.entity.PublicationJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface PublicationEntityJpaRepository: JpaRepository<PublicationJpaEntity, UUID> {
    fun findByAuthorId(authorId: String): List<PublicationJpaEntity>
    fun existsById(publicationId: String): Boolean
}
