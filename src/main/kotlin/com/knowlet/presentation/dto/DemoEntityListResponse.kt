package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.domain.model.DemoEntity

data class DemoEntityListResponse(
    @JsonProperty("data")
    val data: List<DemoEntityResponse>,
    @JsonProperty("meta")
    val meta: MetaData,
    @JsonProperty("_links")
    val links: Map<String, DemoEntityResponse.Link> = emptyMap(),
) {
    data class MetaData(
        val total: Int,
        val page: Int,
        val perSize: Int = 20,
        val hasMore: Boolean = false,
    )

    companion object {
        fun fromDomain(
            entities: List<DemoEntity>,
            page: Int = 1,
            pageSize: Int = 20,
        ): DemoEntityListResponse {
            val responses = entities.map { DemoEntityResponse.fromDomain(it) }

            return DemoEntityListResponse(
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
                            DemoEntityResponse.Link(
                                href = "/api/v1/demo-entities?page=$page&pageSize=$pageSize",
                                rel = "self",
                            ),
                        "first" to
                            DemoEntityResponse.Link(
                                href = "/api/v1/demo-entities?page=1&pageSize=$pageSize",
                                rel = "first",
                            ),
                        "create" to
                            DemoEntityResponse.Link(
                                href = "/api/v1/demo-entities",
                                method = "POST",
                                rel = "create",
                            ),
                    ),
            )
        }
    }
}
