package com.knowlet.application.service

import com.knowlet.application.port.input.CreateDemoUseCase
import com.knowlet.application.port.input.GenerateDemoUseCase
import com.knowlet.domain.service.DemoFactory
import com.knowlet.infrastructure.service.MinioStorageService
import com.knowlet.infrastructure.service.OpenAIService
import org.slf4j.LoggerFactory
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class DemoGenerationService(
    private val openAIService: OpenAIService,
    private val minioStorageService: MinioStorageService,
    private val createDemoUseCase: CreateDemoUseCase,
) : GenerateDemoUseCase {
    private val logger = LoggerFactory.getLogger(DemoGenerationService::class.java)

    @Async("taskExecutor")
    override fun generateDemo(description: String) {
        logger.info("Starting demo generation for: $description")

        try {
            val htmlContent = openAIService.generateDemo(description)
            logger.info("Generated HTML content, length: ${htmlContent.length}")

            val objectName = minioStorageService.uploadHtmlFile(htmlContent)
            logger.info("Uploaded to MinIO with object name: $objectName")

            val command =
                CreateDemoUseCase.CreateDemoEntityCommand(
                    description = description,
                    longDescription = "Auto-generated demo: $description",
                    demoPath = objectName,
                    authIntegrated = false,
                    createdAt = LocalDateTime.now(),
                    updatedAt = LocalDateTime.now(),
                    deletedAt = null,
                )

            val demo = createDemoUseCase.createDemoEntity(command)
            logger.info("Created demo entity with id: ${demo.id}")
        } catch (e: Exception) {
            logger.error("Failed to generate demo for: $description", e)
            throw e
        }
    }
}
