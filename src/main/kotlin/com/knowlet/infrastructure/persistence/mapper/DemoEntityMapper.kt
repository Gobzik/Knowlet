package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.DemoEntity
import com.knowlet.infrastructure.persistence.entity.DemoJpaEntity
import org.springframework.stereotype.Component

@Component
class DemoEntityMapper {
    fun toDomain(jpaEntity: DemoJpaEntity): DemoEntity {
        return DemoEntity(
            id = jpaEntity.id,
            description = jpaEntity.description,
            longDescription = jpaEntity.longDescription,
            demoPath = jpaEntity.demoPath,
            authIntegrated = jpaEntity.authIntegrated,
            createdAt = jpaEntity.createdAt,
            updatedAt = jpaEntity.updatedAt,
            deletedAt = jpaEntity.deletedAt,
        )
    }

    fun toJpa(domainEntity: DemoEntity): DemoJpaEntity {
        return DemoJpaEntity(
            id = domainEntity.id,
            description = domainEntity.description,
            longDescription = domainEntity.longDescription,
            demoPath = domainEntity.demoPath ?: "",
            authIntegrated = domainEntity.authIntegrated,
            createdAt = domainEntity.createdAt,
            updatedAt = domainEntity.updatedAt,
            deletedAt = domainEntity.deletedAt,
        )
    }
}
