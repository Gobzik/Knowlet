package com.knowlet.infrastructure.persistence.entity

import jakarta.persistence.*
import java.util.*


@Entity
@Table(name = "user_passwords")
data class UserPasswordJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    val id: UUID,

    @Column(name = "user_id", nullable = false, unique = true)
    val userId: UUID,

    @Column(name = "password_hash", nullable = false)
    var passwordHash: String
)
