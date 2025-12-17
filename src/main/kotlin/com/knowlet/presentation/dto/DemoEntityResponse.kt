package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty
import com.knowlet.domain.model.DemoEntity
import java.time.Instant
import java.util.UUID

data class DemoEntityResponse(
    @param:JsonProperty("id")
    val id: UUID,
    @param:JsonProperty("description")
    val description: String,
    @param:JsonProperty("long_description")
    val longDescription: String,
    @param:JsonProperty("demo_path")
    val demoPath: String,
    @param:JsonProperty("auth_integrated")
    val authIntegrated: Boolean,
    @param:JsonProperty("can_inject_auth")
    val canInjectAuth: Boolean,
    @param:JsonProperty("can_patch_view")
    val canPatchView: Boolean,
    @param:JsonProperty("is_ready_for_integration")
    val isReadyForIntegration: Boolean,
    @param:JsonProperty("created_at")
    val createdAt: String,
    @param:JsonProperty("_links")
    val links: Map<String, Link> = emptyMap(),
) {
    data class Link(
        val href: String,
        val method: String = "GET",
        val rel: String,
    )

    companion object {
        fun fromDomain(demoEntity: DemoEntity): DemoEntityResponse =
            DemoEntityResponse(
                id = demoEntity.id,
                description = demoEntity.description,
                longDescription = demoEntity.longDescription,
                demoPath = demoEntity.demoPath,
                authIntegrated = demoEntity.authIntegrated,
                canInjectAuth = demoEntity.canInjectAuth,
                canPatchView = demoEntity.canPatchView(),
                isReadyForIntegration = demoEntity.authIntegrated && demoEntity.canInjectAuth,
                createdAt = Instant.now().toString(),
                links = generateLinks(demoEntity.id),
            )

        private fun generateLinks(entityId: UUID): Map<String, Link> =
            mapOf(
                "self" to
                    Link(
                        href = "/api/v1/demo-entities/$entityId",
                        method = "GET",
                        rel = "self",
                    ),
                "update" to
                    Link(
                        href = "/api/v1/demo-entities/$entityId",
                        method = "PUT",
                        rel = "update",
                    ),
                "delete" to
                    Link(
                        href = "/api/v1/demo-entities/$entityId",
                        method = "DELETE",
                        rel = "delete",
                    ),
                "view-patch" to
                    Link(
                        href = "/api/v1/demo-entities/$entityId/view-patch",
                        method = "POST",
                        rel = "view-patch",
                    ),
            )
    }
}
