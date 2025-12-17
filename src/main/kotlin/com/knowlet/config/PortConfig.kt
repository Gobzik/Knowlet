package com.knowlet.config

import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.model.DemoEntityRepository
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import java.util.UUID

@Configuration
class PortConfig {
    @Bean
    @Primary
    fun demoEntityRepositoryPort(demoEntityRepository: DemoEntityRepository): DemoEntityRepositoryPort =
        object : DemoEntityRepositoryPort {
            override fun save(demoEntity: DemoEntity) = demoEntityRepository.save(demoEntity)

            override fun findById(id: UUID) = demoEntityRepository.findById(id)

            override fun existsById(id: UUID) = demoEntityRepository.findById(id) != null

            override fun findByDemoPath(demoPath: String) = demoEntityRepository.findByDemoPath(demoPath)

            override fun existsByDemoPath(demoPath: String) = demoEntityRepository.existsByDemoPath(demoPath)

            override fun findAll(): List<DemoEntity> = demoEntityRepository.findAll()

            override fun update(demoEntity: DemoEntity): DemoEntity = demoEntityRepository.save(demoEntity)

            override fun deleteById(id: UUID) {
                TODO()
            }
        }
}
