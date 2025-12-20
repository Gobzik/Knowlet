package com.knowlet.presentation.dto

import com.knowlet.domain.model.PublicationEntity
import java.time.LocalDateTime
import java.util.UUID

data class PublicationResponse(
    val id: UUID,
    val name: String,
    val description: String,
    val authorId: UUID,
    val demoId: UUID,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
) {
    companion object {
        fun fromDomain(publication: PublicationEntity): PublicationResponse {
            return PublicationResponse(
                id = publication.id,
                name = publication.name,
                description = publication.description,
                authorId = publication.authorId,
                demoId = publication.demoId,
                createdAt = publication.createdAt,
                updatedAt = publication.updatedAt,
            )
        }
    }
}

data class PublicationListResponse(
    val publications: List<PublicationResponse>,
    val page: Int,
    val pageSize: Int,
    val totalCount: Int
) {
    companion object {
        fun fromDomain(
            publications: List<PublicationEntity>,
            page: Int,
            pageSize: Int
        ): PublicationListResponse {
            return PublicationListResponse(
                publications = publications.map { PublicationResponse.fromDomain(it) },
                page = page,
                pageSize = pageSize,
                totalCount = publications.size
            )
        }
    }
}
