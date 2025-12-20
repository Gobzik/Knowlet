package com.knowlet.infrastructure.persistence.repository

import com.knowlet.infrastructure.persistence.entity.DemoJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface DemoEntityJpaRepository : JpaRepository<DemoJpaEntity, UUID> {
    fun findByDemoPath(demoPath: String): DemoJpaEntity?

    fun existsByDemoPath(demoPath: String): Boolean
}
