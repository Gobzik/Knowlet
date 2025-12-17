package com.knowlet.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "demo_entities")
class DemoJpaEntity(
    @Id
    val id: UUID,
    @Column(name = "demo_path", nullable = false, unique = true)
    val demoPath: String,
    @Column(name = "description")
    val description: String,
    @Column(name = "long_description")
    val longDescription: String,
    @Column(name = "auth_integrated")
    val authIntegrated: Boolean,
    @Column(name = "can_inject_auth")
    val canInjectAuth: Boolean,
)
