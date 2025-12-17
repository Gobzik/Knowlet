package com.knowlet.application.service

import com.knowlet.application.exception.DemoEntityAlreadyExistsException
import com.knowlet.application.port.input.CreateDemoEntityCommand
import com.knowlet.application.port.input.CreateDemoEntityUseCase
import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.service.DemoEntityFactory
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class CreateDemoEntityService(
    private val demoEntityRepositoryPort: DemoEntityRepositoryPort,
) : CreateDemoEntityUseCase {
    override fun createDemoEntity(command: CreateDemoEntityCommand): DemoEntity {
        validateBusinessRules(command)

        val demoEntity =
            DemoEntityFactory.create(
                description = command.description,
                longDescription = command.longDescription,
                demoPath = command.demoPath,
                authIntegrated = command.authIntegrated,
                canInjectAuth = command.canInjectAuth,
            )

        return demoEntityRepositoryPort.save(demoEntity)
    }

    private fun validateBusinessRules(command: CreateDemoEntityCommand) {
        val exists = demoEntityRepositoryPort.existsByDemoPath(command.demoPath)

        if (exists) {
            throw DemoEntityAlreadyExistsException(
                "Demo entity with path '${command.demoPath}' already exists",
            )
        }
    }
}
