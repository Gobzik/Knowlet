package com.knowlet.infrastructure.service

import com.knowlet.config.MinioProperties
import io.minio.GetPresignedObjectUrlArgs
import io.minio.MinioClient
import io.minio.PutObjectArgs
import io.minio.http.Method
import org.springframework.stereotype.Service
import java.io.ByteArrayInputStream
import java.util.UUID
import java.util.concurrent.TimeUnit

@Service
class MinioStorageService(
    private val minioClient: MinioClient,
    private val minioProperties: MinioProperties,
) {
    fun uploadHtmlFile(
        content: String,
        filename: String? = null,
    ): String {
        val objectName = filename ?: "demo-${UUID.randomUUID()}.html"
        val contentBytes = content.toByteArray()

        minioClient.putObject(
            PutObjectArgs
                .builder()
                .bucket(minioProperties.bucketName)
                .`object`(objectName)
                .stream(ByteArrayInputStream(contentBytes), contentBytes.size.toLong(), -1)
                .contentType("text/html")
                .build(),
        )

        return objectName
    }

    fun getFileUrl(objectName: String): String =
        minioClient.getPresignedObjectUrl(
            GetPresignedObjectUrlArgs
                .builder()
                .method(Method.GET)
                .bucket(minioProperties.bucketName)
                .`object`(objectName)
                .expiry(7, TimeUnit.DAYS)
                .build(),
        )
}
