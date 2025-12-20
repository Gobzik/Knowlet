package com.knowlet.application.port.input

import com.knowlet.domain.model.Author
import java.util.UUID

interface AuthorUseCase {
    fun createAuthor(userId: UUID): Author

    fun getAuthorById(id: UUID): Author

    fun updateAuthor(
        id: UUID,
        userId: UUID,
    ): Author

    fun deleteAuthor(id: UUID)
}
