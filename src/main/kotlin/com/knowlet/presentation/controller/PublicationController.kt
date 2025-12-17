package com.knowlet.presentation.controller

import com.knowlet.application.port.input.CreatePublicationUseCase
import com.knowlet.application.port.input.DeletePublicationCommand
import com.knowlet.application.port.input.DeletePublicationUseCase
import com.knowlet.application.port.input.GetPublicationUseCase
import com.knowlet.presentation.dto.CreatePublicationRequest
import com.knowlet.presentation.dto.PublicationListResponse
import com.knowlet.presentation.dto.PublicationResponse
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("api/v1/publication-entities")
class PublicationController(
    private val createPublicationUseCase: CreatePublicationUseCase,
    private val getPublicationUseCase: GetPublicationUseCase,
    private val deletePublicationUseCase: DeletePublicationUseCase,
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createPublication(
        @Valid @RequestBody request: CreatePublicationRequest,
    ): ResponseEntity<PublicationResponse> {
        val command = request.toCommand()
        val publicationEntity = createPublicationUseCase.createPublication(command)
        val response = PublicationResponse.fromDomain(publicationEntity)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .header("Location", "/api/v1/publication-entities/${publicationEntity.id}")
            .body(response)
    }

    @GetMapping("/{id}")
    fun getPublicationById(
        @PathVariable id: UUID,
    ): ResponseEntity<PublicationResponse> {
        val publicationEntity =
            getPublicationUseCase.getById(id)
                ?: return ResponseEntity.notFound().build()
        val response = PublicationResponse.fromDomain(publicationEntity)

        return ResponseEntity.ok(response)
    }

    @GetMapping
    fun getAllPublications(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "10") pageSize: Int,
    ): ResponseEntity<PublicationListResponse> {
        val allEntities = getPublicationUseCase.getAll()

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, allEntities.size)
        val pageEntities = allEntities.subList(start.coerceAtLeast(0), end)

        val response =
            PublicationListResponse.fromDomain(
                entities = pageEntities,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }

    @RequestMapping(
        method = [RequestMethod.HEAD],
        value = ["/{id}"],
    )
    fun checkPublicationExists(
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        val exists = getPublicationUseCase.existsById(id)

        return if (exists) {
            ResponseEntity.notFound().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deletePublication(
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        deletePublicationUseCase.deletePublication(DeletePublicationCommand(id))

        return ResponseEntity
            .status(HttpStatus.NO_CONTENT)
            .build()
    }

    @GetMapping("/search")
    fun searchPublications(
        @RequestParam(required = false) descriptionContains: String,
        @RequestParam(required = false) author: UUID?,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "20") pageSize: Int,
    ): ResponseEntity<PublicationListResponse> {
        val allEntities = getPublicationUseCase.getAll()

        val filtered =
            allEntities.filter { entity ->
                (entity.description.contains(other = descriptionContains, ignoreCase = true)) &&
                    (author == null || entity.authorId == author)
            }

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, filtered.size)
        val pageEntities = filtered.subList(start.coerceAtLeast(minimumValue = 0), end)

        val response =
            PublicationListResponse.fromDomain(
                entities = pageEntities,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }
}
