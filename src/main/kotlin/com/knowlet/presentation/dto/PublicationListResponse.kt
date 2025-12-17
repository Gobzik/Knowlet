package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.domain.model.PublicationEntity

data class PublicationListResponse(
    @param:JsonProperty("data")
    val data: List<PublicationResponse>,
    @param:JsonProperty("meta")
    val meta: MetaData,
    @param:JsonProperty("_links")
    val links: Map<String, PublicationResponse.Link> = emptyMap(),
) {
    data class MetaData(
        val total: Int,
        val page: Int,
        val perSize: Int = 20,
        val hasMore: Boolean = false,
    )

    companion object {
        fun fromDomain(
            entities: List<PublicationEntity>,
            page: Int = 1,
            pageSize: Int = 20,
        ): PublicationListResponse {
            val responses = entities.map { PublicationResponse.fromDomain(it) }

            return PublicationListResponse(
                data = responses,
                meta =
                    MetaData(
                        total = entities.size,
                        page = page,
                        perSize = pageSize,
                        hasMore = entities.isNotEmpty(),
                    ),
                links =
                    mapOf(
                        "self" to
                            PublicationResponse.Link(
                                href = "/api/v1/publication-entities?page=$page&pageSize=$pageSize",
                                rel = "self",
                            ),
                        "first" to
                            PublicationResponse.Link(
                                href = "/api/v1/publication-entities?page=1&pageSize=$pageSize",
                                rel = "first",
                            ),
                        "create" to
                            PublicationResponse.Link(
                                href = "/api/v1/publication-entities",
                                method = "POST",
                                rel = "create",
                            ),
                    ),
            )
        }
    }
}
