package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.Demo
import com.knowlet.infrastructure.persistence.entity.DemoJpaEntity
import org.springframework.stereotype.Component

@Component
class DemoMapper {
    fun toDomain(jpaEntity: DemoJpaEntity): Demo =
        Demo(
            id = jpaEntity.id,
            description = jpaEntity.description,
            longDescription = jpaEntity.longDescription,
            demoPath = jpaEntity.demoPath,
            authIntegrated = jpaEntity.authIntegrated,
            createdAt = jpaEntity.createdAt,
            updatedAt = jpaEntity.updatedAt,
            deletedAt = jpaEntity.deletedAt,
        )

    fun toJpa(domainEntity: Demo): DemoJpaEntity =
        DemoJpaEntity(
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
