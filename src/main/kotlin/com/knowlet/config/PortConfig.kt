package com.knowlet.config

import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.model.DemoEntityRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import java.util.UUID

@Configuration
class PortConfig {

    @Bean
    fun demoEntityRepositoryPort(
        demoEntityRepository: DemoEntityRepository
    ): DemoEntityRepositoryPort {
        return object : DemoEntityRepositoryPort {
            override fun save(demoEntity: DemoEntity) = demoEntityRepository.save(demoEntity)
            override fun findById(id: UUID) = demoEntityRepository.findById(id)
            override fun findByDemoPath(demoPath: String) = demoEntityRepository.findByDemoPath(demoPath)
            override fun existsByDemoPath(demoPath: String) = demoEntityRepository.existsByDemoPath(demoPath)
        }
    }
}
