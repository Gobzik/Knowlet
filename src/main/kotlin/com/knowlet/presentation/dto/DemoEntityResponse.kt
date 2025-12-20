package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.domain.model.DemoEntity
import java.time.LocalDateTime
import java.util.UUID

data class DemoEntityResponse(

    @param:JsonProperty("id")
    val id: UUID,

    @param:JsonProperty("description")
    val description: String,

    @param:JsonProperty("long_description")
    val longDescription: String,

    @param:JsonProperty("demo_path")
    val demoPath: String?,

    @param:JsonProperty("auth_integrated")
    val authIntegrated: Boolean,

    @param:JsonProperty("created_at")
    val createdAt: LocalDateTime,

    @param:JsonProperty("updated_at")
    val updatedAt: LocalDateTime,

    @param:JsonProperty("deleted_at")
    val deletedAt: LocalDateTime?,
) {
    companion object {
        fun fromDomain(demoEntity: DemoEntity): DemoEntityResponse {
            return DemoEntityResponse(
                id = demoEntity.id,
                description = demoEntity.description,
                longDescription = demoEntity.longDescription,
                demoPath = demoEntity.demoPath ?: "",
                authIntegrated = demoEntity.authIntegrated,
                createdAt = LocalDateTime.now(),
                updatedAt = LocalDateTime.now(),
                deletedAt = null
            )
        }
    }
}
