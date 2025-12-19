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
    fun canPatchView(): Boolean = authIntegrated && canInjectAuth
}
