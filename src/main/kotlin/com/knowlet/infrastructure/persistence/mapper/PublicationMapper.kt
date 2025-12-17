package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.PublicationEntity
import com.knowlet.infrastructure.persistence.entity.PublicationJpaEntity

object PublicationMapper {
    fun toDomain(jpaEntity: PublicationJpaEntity): PublicationEntity {
        return PublicationEntity(
            id = jpaEntity.id,
            createdAt = jpaEntity.createdAt,
            deletedAt = jpaEntity.deletedAt,
            description = jpaEntity.description,
            demoId = jpaEntity.demoId,
            authorId = jpaEntity.authorId,
            name = jpaEntity.name,
        )
    }

    fun toJpa(domainEntity: PublicationEntity): PublicationJpaEntity {
        return PublicationJpaEntity(
            id = domainEntity.id,
            createdAt = domainEntity.createdAt,
            deletedAt = domainEntity.deletedAt,
            description = domainEntity.description,
            demoId = domainEntity.demoId,
            authorId = domainEntity.authorId,
            name = domainEntity.name,
        )
    }
}
