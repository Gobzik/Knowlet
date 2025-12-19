package com.knowlet.application.service

import com.knowlet.application.port.input.CreateDemoEntityCommand
import com.knowlet.application.port.input.CreateDemoEntityUseCase
import com.knowlet.application.port.input.DeleteDemoEntityUseCase
import com.knowlet.application.port.input.GetDemoEntityUseCase
import com.knowlet.application.port.input.UpdateDemoEntityCommand
import com.knowlet.application.port.input.UpdateDemoEntityUseCase
import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.exception.EntityNotFoundException
import com.knowlet.domain.model.DemoEntity
import com.knowlet.domain.service.DemoEntityFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
@Transactional
class DemoEntityService(
    private val demoEntityRepositoryPort: DemoEntityRepositoryPort
): CreateDemoEntityUseCase,
    GetDemoEntityUseCase,
    UpdateDemoEntityUseCase,
    DeleteDemoEntityUseCase {
    override fun createDemoEntity(command: CreateDemoEntityCommand): DemoEntity {

        val demoEntity = DemoEntityFactory.create(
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
    override fun getById(id: UUID): DemoEntity {
        return demoEntityRepositoryPort.findById(id)
            ?: throw EntityNotFoundException(
                "Entity with id $id not found"
            )
    }

    @Transactional(readOnly = true)
    override fun getByDemoPath(demoPath: String): DemoEntity {
        return demoEntityRepositoryPort.findByDemoPath(demoPath)
            ?: throw EntityNotFoundException(
                "Entity with demoPath $demoPath not found"
            )
    }

    @Transactional(readOnly = true)
    override fun getAll(): List<DemoEntity> {
        return demoEntityRepositoryPort.findAll()
    }

    @Transactional(readOnly = true)
    override fun existsById(id: UUID): Boolean {
        return demoEntityRepositoryPort.existsById(id)
    }

    @Transactional(readOnly = true)
    override fun existsByDemoPath(demoPath: String): Boolean {
        return demoEntityRepositoryPort.existsByDemoPath(demoPath)
    }

    override fun updateDemoEntity(command: UpdateDemoEntityCommand): DemoEntity {
        val existingEntity = getById(command.id)

        val updatedEntity = existingEntity.copy(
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

    override fun deleteById(id: UUID): Boolean {
        return if (existsById(id)) {
            demoEntityRepositoryPort.deleteById(id)
            true
        } else false
    }

    override fun deleteByDemoPath(demoPath: String): Boolean {
        return demoEntityRepositoryPort.findByDemoPath(demoPath)?.let { entity ->
            demoEntityRepositoryPort.deleteById(entity.id)
            true
        } ?: false
    }
}
