package com.knowlet.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Configuration

/**
 * Application configuration properties
 * Externalizes configuration from application.yml
 */
@Configuration
@EnableConfigurationProperties
@ConfigurationProperties(prefix = "app")
data class ApplicationProperties(
    val api: ApiProperties = ApiProperties(),
    val cache: CacheProperties = CacheProperties()
) {
    data class ApiProperties(
        val version: String = "v1",
        val basePath: String = "/api"
    )

    data class CacheProperties(
        val enabled: Boolean = true,
        val ttl: Long = 3600L // seconds
    )
}
