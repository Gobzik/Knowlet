package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.model.PublicationEntity
import com.knowlet.infrastructure.persistence.entity.DemoJpaEntity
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
        )
    }
}
