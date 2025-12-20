package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.User
import com.knowlet.infrastructure.persistence.entity.UserJpaEntity
import org.springframework.stereotype.Component

@Component
class UserMapper {
    fun toDomain(entity: UserJpaEntity): User =
        User(
            id = entity.id,
            createdAt = entity.createdAt,
            deletedAt = entity.deletedAt,
            username = entity.username,
            firstName = entity.firstName,
            lastName = entity.lastName,
            email = entity.email,
            phone = entity.phone,
            birthday = entity.birthday,
            lastSeen = entity.lastSeen,
        )

    fun toDomain(entity: UserJpaEntity): User = User(
        id = entity.id,
        createdAt = entity.createdAt,
        deletedAt = entity.deletedAt,
        username = entity.username,
        firstName = entity.firstName,
        lastName = entity.lastName,
        email = entity.email,
        phone = entity.phone,
        birthday = entity.birthday,
        lastSeen = entity.lastSeen
    )

    fun toJpa(domain: User): UserJpaEntity = UserJpaEntity(
        id = domain.id,
        createdAt = domain.createdAt,
        deletedAt = domain.deletedAt,
        username = domain.username,
        firstName = domain.firstName,
        lastName = domain.lastName,
        email = domain.email,
        phone = domain.phone,
        birthday = domain.birthday,
        lastSeen = domain.lastSeen
    )
}
