package com.knowlet.application.port.output

import com.knowlet.domain.model.Author
import java.util.UUID
interface AuthorRepositoryPort {
    fun save(author: Author): Author

    fun findById(id: UUID): Author?

    fun deleteById(id: UUID)
}

