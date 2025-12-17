package com.knowlet.domain.model

import java.util.UUID

data class DemoEntity(
    val id: UUID,
    val description: String,
    val longDescription: String,
    val demoPath: String,
    val authIntegrated: Boolean = false,
    val canInjectAuth: Boolean = false,
) {
    fun updateAuthSettings(
        authIntegrated: Boolean? = null,
        canInjectAuth: Boolean? = null,
    ): DemoEntity {
        val finalCanInjectAuth = canInjectAuth ?: this.canInjectAuth
        val finalAuthIntegrated = authIntegrated ?: this.authIntegrated

        if (finalCanInjectAuth && !finalAuthIntegrated) {
            throw IllegalArgumentException(
                "Cannot set canInjectAuth=true when authIntegrated=false. " +
                    "Authentication must be integrated to inject credentials.",
            )
        }

        return this.copy(
            authIntegrated = finalAuthIntegrated,
            canInjectAuth = finalCanInjectAuth,
        )
    }

    fun canPatchView(): Boolean = authIntegrated && canInjectAuth
}
