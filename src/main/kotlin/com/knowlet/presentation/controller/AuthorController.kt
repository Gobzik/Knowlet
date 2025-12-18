package com.knowlet.presentation.controller

import com.knowlet.application.port.input.AuthorUseCase
import org.springframework.web.bind.annotation.*
import com.knowlet.presentation.mapper.AuthorPresentationMapper
import com.knowlet.presentation.dto.AuthorDto
import java.util.UUID

@RestController
@RequestMapping("/authors")
class AuthorController(
    private val authorUseCase: AuthorUseCase
) {
    @PostMapping
    fun create(@RequestParam userId: UUID): AuthorDto {
        val author = authorUseCase.createAuthor(userId)
        return AuthorPresentationMapper.toDto(author)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: UUID): AuthorDto {
        val author = authorUseCase.getAuthorById(id)
        return AuthorPresentationMapper.toDto(author)
    }
}
