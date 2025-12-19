package com.knowlet.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "publications")
class PublicationEntityJpaEntity(
    @Id
    val id: UUID,

    @Column(nullable = false)
    var name: String,

    @Column(nullable = false, length = 2000)
    var description: String,

    @Column(name = "author_id", nullable = false)
    var authorId: UUID,

    @Column(name = "demo_id", nullable = false, unique = true)
    var demoId: UUID,

    @Column(name = "created_at", nullable = false, updatable = false)
    var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "deleted_at", nullable = true)
    var deletedAt: LocalDateTime? = null
)
