package com.knowlet.infrastructure.persistence.repository

import com.knowlet.infrastructure.persistence.entity.UserPasswordJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface UserPasswordJpaRepository : JpaRepository<UserPasswordJpaEntity, UUID> {
    fun findByUserId(userId: UUID): UserPasswordJpaEntity?
}
