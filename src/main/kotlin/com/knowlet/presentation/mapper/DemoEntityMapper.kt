package com.knowlet.presentation.mapper

import com.knowlet.domain.model.DemoEntity
import com.knowlet.presentation.dto.DemoEntityResponse
import java.time.Instant
import java.util.UUID

object DemoEntityMapper {
    fun toResponse(demoEntity: DemoEntity): DemoEntityResponse =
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

    fun toResponseList(demoEntities: List<DemoEntity>): List<DemoEntityResponse> = demoEntities.map { toResponse(it) }

    private fun generateLinks(entityId: UUID): Map<String, DemoEntityResponse.Link> =
        mapOf(
            "self" to
                DemoEntityResponse.Link(
                    href = "/api/v1/demo-entities/$entityId",
                    method = "GET",
                    rel = "self",
                ),
            "update" to
                DemoEntityResponse.Link(
                    href = "/api/v1/demo-entities/$entityId",
                    method = "PUT",
                    rel = "update",
                ),
            "patch_auth" to
                DemoEntityResponse.Link(
                    href = "/api/v1/demo-entities/$entityId/auth-integration",
                    method = "PATCH",
                    rel = "patch_auth",
                ),
            "delete" to
                DemoEntityResponse.Link(
                    href = "/api/v1/demo-entities/$entityId",
                    method = "DELETE",
                    rel = "delete",
                ),
        )
}
