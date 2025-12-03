package com.knowlet.infrastructure.persistence.adapter

import com.knowlet.application.port.output.UserRepositoryPort
import com.knowlet.domain.model.User
import com.knowlet.infrastructure.persistence.mapper.UserMapper
import com.knowlet.infrastructure.persistence.repository.UserJpaRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Component
import java.util.*

@Component
class UserRepositoryAdapter(
    private val jpaRepository: UserJpaRepository,
    private val mapper: UserMapper
) : UserRepositoryPort {

    override fun save(user: User): User {
        val entity = mapper.toEntity(user)
        val savedEntity = jpaRepository.save(entity)
        return mapper.toDomain(savedEntity)
    }

    override fun findById(id: UUID): User? {
        return jpaRepository.findByIdOrNull(id)?.let { mapper.toDomain(it) }
    }

    override fun findAll(): List<User> {
        return jpaRepository.findAll().map { mapper.toDomain(it) }
    }

    override fun findByUsername(username: String): User? {
        return jpaRepository.findByUsername(username)?.let { mapper.toDomain(it) }
    }

    override fun findByEmail(email: String): User? {
        return jpaRepository.findByEmail(email)?.let { mapper.toDomain(it) }
    }

    // We use a soft delete
//    override fun deleteById(id: UUID) {
//        jpaRepository.deleteById(id)
//    }
}

