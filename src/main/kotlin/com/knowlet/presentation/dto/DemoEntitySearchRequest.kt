package com.knowlet.presentation.dto

import com.fasterxml.jackson.annotation.JsonProperty

class DemoEntitySearchRequest(

    @JsonProperty("description_contains")
    val descriptionContains: String? = null,

    @JsonProperty("auth_integrated")
    val authIntegrated: Boolean? = null,

    @JsonProperty("can_inject_auth")
    val canInjectAuth: Boolean? = null,

    @JsonProperty("can_patch_view")
    val canPatchView: Boolean? = null,

    @JsonProperty("page")
    val page: Int? = 1,

    @JsonProperty("page_size")
    val pageSize: Int? = 20,
) {
}
