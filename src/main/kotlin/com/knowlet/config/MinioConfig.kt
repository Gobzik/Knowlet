package com.knowlet.config

import io.minio.BucketExistsArgs
import io.minio.MakeBucketArgs
import io.minio.MinioClient
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class MinioConfig(
    private val minioProperties: MinioProperties,
) {
    @Bean
    fun minioClient(): MinioClient {
        val client =
            MinioClient
                .builder()
                .endpoint(minioProperties.endpoint)
                .credentials(minioProperties.accessKey, minioProperties.secretKey)
                .build()

        val bucketExists =
            client.bucketExists(
                BucketExistsArgs
                    .builder()
                    .bucket(minioProperties.bucketName)
                    .build(),
            )

        if (!bucketExists) {
            client.makeBucket(
                MakeBucketArgs
                    .builder()
                    .bucket(minioProperties.bucketName)
                    .build(),
            )
        }

        return client
    }
}
