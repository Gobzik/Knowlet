package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.application.port.output.AuthorRepositoryPort
import com.knowlet.domain.model.Author
import com.knowlet.infrastructure.persistence.mapper.AuthorMapper
import com.knowlet.infrastructure.persistence.repository.AuthorJpaRepository
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class AuthorRepositoryAdapter(
    private val jpaRepository: AuthorJpaRepository,
) : AuthorRepositoryPort {
    override fun save(author: Author): Author {
        val entity = AuthorMapper.toJpa(author)
        return AuthorMapper.toDomain(jpaRepository.save(entity))
    }

    override fun findById(id: UUID): Author? =
        jpaRepository
            .findById(id)
            .map { AuthorMapper.toDomain(it) }
            .orElse(null)

    override fun deleteById(id: UUID) {
        jpaRepository.deleteById(id)
    }
}
