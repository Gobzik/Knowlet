package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.domain.model.PublicationEntity
import java.time.Instant
import java.util.UUID

data class PublicationResponse(
    @param:JsonProperty("id")
    val id: UUID,
    @param:JsonProperty("name")
    val name: String,
    @param:JsonProperty("description")
    val description: String,
    @param:JsonProperty("author_id")
    val authorId: UUID,
    @param:JsonProperty("created_at")
    val createdAt: String,
    @param:JsonProperty("demo_id")
    val demoId: UUID,
    @param:JsonProperty("_links")
    val links: Map<String, Link> = emptyMap(),
) {
    data class Link(
        val href: String,
        val method: String = "GET",
        val rel: String,
    )

    companion object {
        fun fromDomain(publicationEntity: PublicationEntity): PublicationResponse =
            PublicationResponse(
                id = publicationEntity.id,
                name = publicationEntity.name,
                description = publicationEntity.description,
                authorId = publicationEntity.authorId,
                demoId = publicationEntity.demoId,
                links = generateLinks(publicationEntity.id),
                createdAt = Instant.now().toString(),
            )

        private fun generateLinks(entityId: UUID): Map<String, Link> =
            mapOf(
                "self" to
                    Link(
                        href = "/api/v1/publication-entities/$entityId",
                        method = "GET",
                        rel = "self",
                    ),
                "update" to
                    Link(
                        href = "/api/v1/publication-entities/$entityId",
                        method = "PUT",
                        rel = "update",
                    ),
                "delete" to
                    Link(
                        href = "/api/v1/publication-entities/$entityId",
                        method = "DELETE",
                        rel = "delete",
                    ),
                "view-patch" to
                    Link(
                        href = "/api/v1/publication-entities/$entityId/view-patch",
                        method = "POST",
                        rel = "view-patch",
                    ),
            )
    }
}
