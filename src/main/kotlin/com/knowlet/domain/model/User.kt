package com.knowlet.domain.model

import com.knowlet.common.util.IdGenerator
import java.time.LocalDate
import java.time.LocalDateTime
import java.util.*

data class User(
    val username: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val birthday: LocalDate,
    var lastSeen: LocalDateTime,

    override val id: UUID = IdGenerator.generateUUID(),
    override val createdAt: LocalDateTime = LocalDateTime.now(),
    override var deletedAt: LocalDateTime? = null

) : BaseEntity(id, createdAt, deletedAt)
