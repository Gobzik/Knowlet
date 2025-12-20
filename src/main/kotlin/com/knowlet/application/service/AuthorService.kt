package com.knowlet.application.service

import com.knowlet.application.port.input.AuthorUseCase
import com.knowlet.application.port.output.AuthorRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.Author
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class AuthorService(
    private val authorRepository: AuthorRepositoryPort,
) : AuthorUseCase {
    override fun createAuthor(userId: UUID): Author {
        val author =
            Author(
                id = UUID.randomUUID(),
                userId = userId,
            )
        return authorRepository.save(author)
    }

    override fun getAuthorById(id: UUID): Author =
        authorRepository.findById(id)
            ?: throw EntityNotFoundException("Author not found: $id")

    override fun updateAuthor(
        id: UUID,
        userId: UUID,
    ): Author {
        val author =
            authorRepository.findById(id)
                ?: throw EntityNotFoundException("Author not found: $id")
        val updatedAuthor = author.updateUser(userId)
        return authorRepository.save(updatedAuthor)
    }

    override fun deleteAuthor(id: UUID) {
        authorRepository.deleteById(id)
    }
}
