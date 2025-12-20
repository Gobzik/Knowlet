package com.knowlet.infrastructure.persistence.entity

import jakarta.persistence.*
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "demo_entities")
class DemoJpaEntity(
    @Id
    val id: UUID,

    @Column(name = "demo_path", nullable = true, unique = true)
    val demoPath: String,

    @Column(name = "description")
    val description: String,

    @Column(name = "long_description")
    val longDescription: String,

    @Column(name = "auth_integrated")
    val authIntegrated: Boolean,

    @Column(name = "created_at")
    val createdAt: LocalDateTime,

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime,

    @Column(name = "deleted_at", nullable = true)
    val deletedAt: LocalDateTime?,
)
