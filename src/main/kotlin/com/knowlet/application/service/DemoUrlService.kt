package com.knowlet.application.service

import com.knowlet.domain.model.Demo
import com.knowlet.infrastructure.service.MinioStorageService
import org.springframework.stereotype.Service

@Service
class DemoUrlService(
    private val minioStorageService: MinioStorageService,
) {
    fun getDemoWithUrl(demo: Demo): Demo =
        if (!demo.demoPath.isNullOrBlank()) {
            demo.copy(demoPath = minioStorageService.getFileUrl(demo.demoPath))
        } else {
            demo
        }

    fun getDemosWithUrls(demos: List<Demo>): List<Demo> = demos.map { getDemoWithUrl(it) }
}
