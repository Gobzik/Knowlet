package com.knowlet.application.service


import com.knowlet.application.exception.DemoEntityNotFoundException
import com.knowlet.application.port.input.DeleteDemoEntityCommand
import com.knowlet.application.port.input.DeleteDemoEntityUseCase
import com.knowlet.application.port.output.DemoEntityRepositoryPort
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
@Transactional
class DeleteDemoEntityService(
        private val demoEntityRepositoryPort: DemoEntityRepositoryPort
): DeleteDemoEntityUseCase {
    override fun deleteDemoEntity(command: DeleteDemoEntityCommand) {
        val demoEntityId = command.id
        val exists = demoEntityRepositoryPort.existsById(demoEntityId)

        if (!exists) {
            throw DemoEntityNotFoundException("Demo entity with id:$demoEntityId not found.")
        }

        demoEntityRepositoryPort.deleteById(demoEntityId)
    }
}
