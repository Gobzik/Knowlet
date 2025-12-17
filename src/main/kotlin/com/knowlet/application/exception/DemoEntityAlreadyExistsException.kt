package com.knowlet.application.exception

import java.util.UUID

class DemoEntityAlreadyExistsException(
    message: String,
    val demoPath: String? = null,
    val existingEntityId: UUID? = null,
) : RuntimeException(message) {
    companion object {
        fun create(
            demoPath: String,
            existingEntityId: UUID? = null,
        ): DemoEntityAlreadyExistsException {
            val message =
                if (existingEntityId != null) {
                    "Demo entity with path '$demoPath' already exists (ID: $existingEntityId)."
                } else {
                    "Demo entity with path '$demoPath' does not exist."
                }

            return DemoEntityAlreadyExistsException(
                message = message,
                demoPath = demoPath,
                existingEntityId = existingEntityId,
            )
        }
    }
}
