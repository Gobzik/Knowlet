package com.knowlet.presentation.controller

import com.knowlet.application.port.input.AuthorUseCase
import com.knowlet.presentation.dto.AuthorDto
import com.knowlet.presentation.dto.UpdateAuthorRequest
import com.knowlet.presentation.mapper.AuthorPresentationMapper
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/authors")
class AuthorController(
    private val authorUseCase: AuthorUseCase,
) {
    @PostMapping
    fun create(
        @RequestParam userId: UUID,
    ): AuthorDto {
        val author = authorUseCase.createAuthor(userId)
        return AuthorPresentationMapper.toDto(author)
    }

    @GetMapping("/{id}")
    fun getById(
        @PathVariable id: UUID,
    ): AuthorDto {
        val author = authorUseCase.getAuthorById(id)
        return AuthorPresentationMapper.toDto(author)
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: UUID,
        @RequestBody request: UpdateAuthorRequest,
    ): AuthorDto =
        AuthorPresentationMapper.toDto(
            authorUseCase.updateAuthor(id, request.userId),
        )

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(
        @PathVariable id: UUID,
    ) {
        authorUseCase.deleteAuthor(id)
    }
}
