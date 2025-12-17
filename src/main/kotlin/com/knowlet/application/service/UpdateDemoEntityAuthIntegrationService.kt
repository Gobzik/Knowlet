package com.knowlet.application.service

import com.knowlet.application.exception.DemoEntityNotFoundException
import com.knowlet.application.exception.InvalidAuthConfigurationException
import com.knowlet.application.port.input.UpdateDemoEntityAuthCommand
import com.knowlet.application.port.input.UpdateDemoEntityAuthIntegrationUseCase
import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.model.DemoEntity
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class UpdateDemoEntityAuthIntegrationService(
    private val demoEntityRepositoryPort: DemoEntityRepositoryPort,
) : UpdateDemoEntityAuthIntegrationUseCase {
    override fun execute(command: UpdateDemoEntityAuthCommand): DemoEntity {
        val existingEntity =
            demoEntityRepositoryPort.findById(command.id)
                ?: throw DemoEntityNotFoundException.byId(command.id)

        validateBusinessRules(existingEntity, command)

        val updatedEntity =
            existingEntity.updateAuthSettings(
                authIntegrated = command.authIntegrated,
                canInjectAuth = command.canInjectAuth,
            )

        return demoEntityRepositoryPort.update(updatedEntity)
    }

    private fun validateBusinessRules(
        existingEntity: DemoEntity,
        command: UpdateDemoEntityAuthCommand,
    ) {
        if (existingEntity.canInjectAuth && !command.authIntegrated) {
            throw InvalidAuthConfigurationException(
                message =
                    "Cannot disable authIntegrated when canInjectAuth" +
                        " is already enabled for entity ${command.id}",
            ) as Throwable
        }
    }

    fun enableAuthForAllEntities(): List<DemoEntity> {
        val allEntities = demoEntityRepositoryPort.findAll()

        return allEntities.map { entity ->
            val updatedEntity =
                entity.copy(
                    authIntegrated = true,
                    canInjectAuth = true,
                )
            demoEntityRepositoryPort.save(updatedEntity)
        }
    }
}
