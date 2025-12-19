package com.knowlet.infrastructure.persistence.repository

import com.knowlet.infrastructure.persistence.entity.PublicationEntityJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface PublicationEntityJpaRepository : JpaRepository<PublicationEntityJpaEntity, UUID> {
    fun findByAuthorId(authorId: UUID): List<PublicationEntityJpaEntity>
    fun existsByDemoId(demoId: UUID): Boolean
}
