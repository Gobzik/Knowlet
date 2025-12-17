package com.knowlet.infrastructure.persistence.mapper

import com.knowlet.domain.model.DemoEntity
import com.knowlet.infrastructure.persistence.entity.DemoJpaEntity

object DemoEntityMapper {
    fun toDomain(jpaEntity: DemoJpaEntity): DemoEntity =
        DemoEntity(
            id = jpaEntity.id,
            description = jpaEntity.description,
            longDescription = jpaEntity.longDescription,
            demoPath = jpaEntity.demoPath,
            authIntegrated = jpaEntity.authIntegrated,
            canInjectAuth = jpaEntity.canInjectAuth,
        )

    fun toJpa(domainEntity: DemoEntity): DemoJpaEntity =
        DemoJpaEntity(
            id = domainEntity.id,
            description = domainEntity.description,
            longDescription = domainEntity.longDescription,
            demoPath = domainEntity.demoPath,
            authIntegrated = domainEntity.authIntegrated,
            canInjectAuth = domainEntity.canInjectAuth,
        )
}
