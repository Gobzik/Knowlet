package com.knowlet.presentation.mapper

import com.knowlet.domain.model.PublicationEntity
import com.knowlet.presentation.dto.PublicationResponse
import java.util.UUID

object PublicationMapper {
    fun toResponse(publication: PublicationEntity): PublicationResponse =
        PublicationResponse(
            id = publication.id,
            name = publication.name,
            description = publication.description,
            authorId = publication.authorId,
            demoId = publication.demoId,
            createdAt = publication.createdAt.toString(),
            links = generateLinks(publication.id),
        )

    fun toResponseList(publications: List<PublicationEntity>): List<PublicationResponse> =
        publications.map {
            toResponse(it)
        }

    private fun generateLinks(entityId: UUID): Map<String, PublicationResponse.Link> =
        mapOf(
            "self" to
                PublicationResponse.Link(
                    href = "/api/v1/publication-entities/$entityId",
                    method = "GET",
                    rel = "self",
                ),
            "update" to
                PublicationResponse.Link(
                    href = "/api/v1/publication-entities/$entityId",
                    method = "PUT",
                    rel = "update",
                ),
            "delete" to
                PublicationResponse.Link(
                    href = "/api/v1/publication-entities/$entityId",
                    method = "DELETE",
                    rel = "delete",
                ),
        )
}
