package com.knowlet.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "application.minio")
data class MinioProperties(
    var endpoint: String = "http://localhost:8005",
    var accessKey: String = "admin",
    var secretKey: String = "password",
    var bucketName: String = "knowlet",
)
