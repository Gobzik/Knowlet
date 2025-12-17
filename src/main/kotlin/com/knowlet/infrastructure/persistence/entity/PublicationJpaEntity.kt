package com.knowlet.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "publication_entities")
class PublicationJpaEntity(
    @Id
    @Column(columnDefinition = "BINARY(16)")
    val id: UUID,

    @Column(name = "name")
    val name: String,

    @Column(name = "description", columnDefinition = "TEXT", )
    val description: String,

    @Column(name = "demo_id", nullable = false, unique = true)
    var demoId: UUID,

    @Column(name = "author_id", nullable = false)
    val authorId: UUID,

    @Column(name = "created_at", nullable = false)
    val createdAt: LocalDateTime,

    @Column(name = "deleted_at")
    var deletedAt: LocalDateTime? = null,
)
