package com.knowlet.infrastructure.persistence.repository

import com.knowlet.infrastructure.persistence.entity.AuthorJpaEntity
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface AuthorJpaRepository : JpaRepository<AuthorJpaEntity, UUID>
