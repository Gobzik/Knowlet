package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.PublicationEntity
import com.knowlet.infrastructure.persistence.entity.PublicationEntityJpaEntity
import org.springframework.stereotype.Component

@Component
class PublicationEntityMapper {
    fun toDomain(jpaEntity: PublicationEntityJpaEntity): PublicationEntity {
        return PublicationEntity(
            id = jpaEntity.id,
            name = jpaEntity.name,
            description = jpaEntity.description,
            authorId = jpaEntity.authorId,
            demoId = jpaEntity.demoId,
            createdAt = jpaEntity.createdAt,
            updatedAt = jpaEntity.createdAt,
            deletedAt = jpaEntity.deletedAt
        )
    }

    fun toJpa(domainEntity: PublicationEntity): PublicationEntityJpaEntity {
        return PublicationEntityJpaEntity(
            id = domainEntity.id,
            name = domainEntity.name,
            description = domainEntity.description,
            authorId = domainEntity.authorId,
            demoId = domainEntity.demoId,
            createdAt = domainEntity.createdAt,
            deletedAt = domainEntity.deletedAt
        )
    }
}
