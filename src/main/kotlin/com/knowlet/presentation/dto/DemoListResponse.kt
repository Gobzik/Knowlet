package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.domain.model.Demo

data class DemoListResponse(
    @param:JsonProperty("data")
    val data: List<DemoResponse>,
    @param:JsonProperty("meta")
    val meta: MetaData,
) {
    data class MetaData(
        val total: Int,
        val page: Int,
        val perSize: Int = 20,
        val hasMore: Boolean = false,
    )

    companion object {
        fun fromDomain(
            entities: List<Demo>,
            page: Int = 1,
            pageSize: Int = 20,
        ): DemoListResponse {
            val responses = entities.map { DemoResponse.fromDomain(it) }

            return DemoListResponse(
                data = responses,
                meta =
                    MetaData(
                        total = entities.size,
                        page = page,
                        perSize = pageSize,
                        hasMore = entities.isNotEmpty(),
                    ),
            )
        }
    }
}
