package com.knowlet.infrastructure.persistence.entity

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(name = "users")
data class UserJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID,

    @Column(name = "username", nullable = false, unique = true)
    val username: String,

    @Column(name = "first_name", nullable = false)
    val firstName: String,

    @Column(name = "last_name", nullable = false)
    val lastName: String,

    @Column(name = "email", nullable = false, unique = true)
    val email: String,

    @Column(name = "phone", nullable = false)
    val phone: String,

    @Column(name = "birthday", nullable = false)
    val birthday: LocalDate,

    @Column(name = "last_seen", nullable = false)
    var lastSeen: LocalDateTime,

    @Column(name = "created_at", nullable = false)
    override var createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "deleted_at")
    override var deletedAt: LocalDateTime? = null

) : BaseAuditJpaEntity(createdAt, deletedAt)


