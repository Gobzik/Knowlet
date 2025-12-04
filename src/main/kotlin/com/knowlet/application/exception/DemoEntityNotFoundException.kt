package com.knowlet.application.exception

import java.util.UUID

class DemoEntityNotFoundException (
    message: String,
    val entityId: UUID? = null,
    val searchCriteria: Map<String, Any>? = null
): RuntimeException(message) {
    companion object {
        fun byId(entityId: UUID): DemoEntityNotFoundException {
            return DemoEntityNotFoundException(
                message = "Demo entity with ID '$entityId' not found",
                entityId = entityId,
                searchCriteria = mapOf("id" to entityId)
            )
        }

        fun byDemoPath(demoPath: String): DemoEntityNotFoundException {
            return DemoEntityNotFoundException(
                message = "Demo entity with path '$demoPath' not found",
                searchCriteria = mapOf("demoPath" to demoPath)
            )
        }
    }
}
