package com.knowlet.application.service

import com.knowlet.application.port.input.CreateDemoUseCase
import com.knowlet.application.port.input.CreateDemoUseCase.CreateDemoEntityCommand
import com.knowlet.application.port.input.DeleteDemoUseCase
import com.knowlet.application.port.input.GetDemoUseCase
import com.knowlet.application.port.input.UpdateDemoUseCase
import com.knowlet.application.port.input.UpdateDemoUseCase.UpdateDemoEntityCommand
import com.knowlet.application.port.output.DemoRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.Demo
import com.knowlet.domain.service.DemoFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
@Transactional
class DemoService(
    private val demoEntityRepositoryPort: DemoRepositoryPort,
) : CreateDemoUseCase,
    GetDemoUseCase,
    UpdateDemoUseCase,
    DeleteDemoUseCase {
    override fun createDemoEntity(command: CreateDemoEntityCommand): Demo {
        val demoEntity =
            DemoFactory.create(
                description = command.description,
                longDescription = command.longDescription,
                demoPath = command.demoPath,
                authIntegrated = command.authIntegrated,
                createdAt = command.createdAt,
                updatedAt = command.updatedAt,
                deletedAt = command.deletedAt,
            )

        return demoEntityRepositoryPort.save(demoEntity)
    }

    @Transactional(readOnly = true)
    override fun getById(id: UUID): Demo =
        demoEntityRepositoryPort.findById(id)
            ?: throw EntityNotFoundException(
                "Entity with id $id not found",
            )

    @Transactional(readOnly = true)
    override fun getByDemoPath(demoPath: String): Demo =
        demoEntityRepositoryPort.findByDemoPath(demoPath)
            ?: throw EntityNotFoundException(
                "Entity with demoPath $demoPath not found",
            )

    @Transactional(readOnly = true)
    override fun getAll(): List<Demo> = demoEntityRepositoryPort.findAll()

    @Transactional(readOnly = true)
    override fun existsById(id: UUID): Boolean = demoEntityRepositoryPort.existsById(id)

    @Transactional(readOnly = true)
    override fun existsByDemoPath(demoPath: String): Boolean = demoEntityRepositoryPort.existsByDemoPath(demoPath)

    override fun updateDemoEntity(command: UpdateDemoEntityCommand): Demo {
        val existingEntity = getById(command.id)

        val updatedEntity =
            existingEntity.copy(
                description = command.description ?: existingEntity.description,
                longDescription = command.longDescription ?: existingEntity.longDescription,
                demoPath = command.demoPath ?: existingEntity.demoPath,
                authIntegrated = command.authIntegrated ?: existingEntity.authIntegrated,
                createdAt = command.createdAt ?: existingEntity.createdAt,
                updatedAt = command.updatedAt ?: existingEntity.updatedAt,
                deletedAt = command.deletedAt ?: existingEntity.deletedAt,
            )

        return demoEntityRepositoryPort.save(updatedEntity)
    }

    override fun deleteById(id: UUID): Boolean =
        if (existsById(id)) {
            demoEntityRepositoryPort.deleteById(id)
            true
        } else {
            false
        }

    override fun deleteByDemoPath(demoPath: String): Boolean =
        demoEntityRepositoryPort.findByDemoPath(demoPath)?.let { entity ->
            demoEntityRepositoryPort.deleteById(entity.id)
            true
        } ?: false
}
