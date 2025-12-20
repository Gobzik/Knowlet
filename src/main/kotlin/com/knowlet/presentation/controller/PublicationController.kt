package com.knowlet.presentation.controller

import com.knowlet.application.port.input.CreatePublicationUseCase
import com.knowlet.application.port.input.DeletePublicationUseCase
import com.knowlet.application.port.input.DeletePublicationUseCase.DeletePublicationCommand
import com.knowlet.application.port.input.GetPublicationUseCase
import com.knowlet.application.port.input.UpdatePublicationUseCase
import com.knowlet.presentation.dto.CreatePublicationRequest
import com.knowlet.presentation.dto.PublicationListResponse
import com.knowlet.presentation.dto.PublicationResponse
import com.knowlet.presentation.dto.UpdatePublicationRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping(value = ["/api/v1/publications"])
class PublicationController(
    private val createPublicationUseCase: CreatePublicationUseCase,
    private val updatePublicationUseCase: UpdatePublicationUseCase,
    private val deletePublicationUseCase: DeletePublicationUseCase,
    private val getPublicationUseCase: GetPublicationUseCase,
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createPublication(
        @Valid @RequestBody request: CreatePublicationRequest,
    ): ResponseEntity<PublicationResponse> {
        val command = request.toCommand()
        val publication = createPublicationUseCase.createPublication(command)
        val response = PublicationResponse.fromDomain(publication)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .header("Location", "/api/vq/publications/${publication.id}")
            .body(response)
    }

    @GetMapping("/{id}")
    fun getPublicationById(
        @PathVariable id: UUID,
    ): ResponseEntity<PublicationResponse> {
        val publication = getPublicationUseCase.getById(id)
        val response = PublicationResponse.fromDomain(publication)
        return ResponseEntity.ok(response)
    }

    @GetMapping
    fun getAllPublications(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "10") pageSize: Int,
    ): ResponseEntity<PublicationListResponse> {
        val allPublications = getPublicationUseCase.getAll()

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, allPublications.size)
        val pagePublications = allPublications.subList(start.coerceAtLeast(0), end)

        val response =
            PublicationListResponse.fromDomain(
                publications = pagePublications,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }

    @GetMapping("/author/{authorId}")
    fun getPublicationsByAuthor(
        @PathVariable authorId: UUID,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "10") pageSize: Int,
    ): ResponseEntity<PublicationListResponse> {
        val authorPublications = getPublicationUseCase.getByAuthorId(authorId)

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, authorPublications.size)
        val pagePublications = authorPublications.subList(start.coerceAtLeast(0), end)

        val response =
            PublicationListResponse.fromDomain(
                publications = pagePublications,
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
            ResponseEntity.ok().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @PutMapping("/{id}")
    fun updatePublication(
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdatePublicationRequest,
    ): ResponseEntity<PublicationResponse> {
        val command = request.toCommand(id)
        val publication = updatePublicationUseCase.updatePublication(command)
        val response = PublicationResponse.fromDomain(publication)
        return ResponseEntity.ok(response)
    }

    @PatchMapping("/{id}")
    fun updatePublicationPartial(
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdatePublicationRequest,
    ): ResponseEntity<PublicationResponse> {
        val command = request.toCommand(id)
        val publication = updatePublicationUseCase.updatePublication(command)
        val response = PublicationResponse.fromDomain(publication)
        return ResponseEntity.ok(response)
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deletePublication(
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        deletePublicationUseCase.deletePublication(
            DeletePublicationCommand(id = id),
        )
        return ResponseEntity
            .status(HttpStatus.NO_CONTENT)
            .build()
    }

    @GetMapping("/search")
    fun searchPublications(
        @RequestParam(required = false) nameContains: String?,
        @RequestParam(required = false) descriptionContains: String?,
        @RequestParam(required = false) demoId: UUID?,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "20") pageSize: Int,
    ): ResponseEntity<PublicationListResponse> {
        val allPublications = getPublicationUseCase.getAll()

        val filtered =
            allPublications.filter { publication ->
                (nameContains == null || publication.name.contains(nameContains, ignoreCase = true)) &&
                    (
                        descriptionContains == null ||
                            publication.description.contains(
                                descriptionContains,
                                ignoreCase = true,
                            )
                    ) &&
                    (demoId == null || publication.demoId == demoId)
            }

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, filtered.size)
        val pagePublications = filtered.subList(start.coerceAtLeast(0), end)

        val response =
            PublicationListResponse.fromDomain(
                publications = pagePublications,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }
}
