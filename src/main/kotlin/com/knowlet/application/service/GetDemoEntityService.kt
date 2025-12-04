package com.knowlet.application.service

import com.knowlet.application.exception.DemoEntityNotFoundException
import com.knowlet.application.port.input.GetDemoEntityUseCase
import com.knowlet.application.port.output.DemoEntityRepositoryPort
import com.knowlet.domain.model.DemoEntity
import org.springframework.transaction.annotation.Transactional
import org.springframework.stereotype.Service
import java.util.UUID

@Service
@Transactional(readOnly = true)
class GetDemoEntityService(
    private val demoEntityRepositoryPort: DemoEntityRepositoryPort
): GetDemoEntityUseCase {

    override fun getById(id: UUID): DemoEntity {
        return demoEntityRepositoryPort.findById(id)
            ?: throw DemoEntityNotFoundException.byId(id)
    }

    override fun getByDemoPath(demoPath: String): DemoEntity {
        return demoEntityRepositoryPort.findByDemoPath(demoPath)
            ?: throw DemoEntityNotFoundException.byDemoPath(demoPath)
    }

    override fun getAll(): List<DemoEntity> {
        return demoEntityRepositoryPort.findAll()
    }

    override fun existsById(id: UUID): Boolean {
        return demoEntityRepositoryPort.existsById(id)
    }

    fun getViewPatchable(): List<DemoEntity> {
        return getAll().filter { it.canPatchView() }
    }

    fun getStatistics(): DemoEntityStatistics {
        val all = getAll()
        return DemoEntityStatistics(
            totalCount = all.size,
            withAuthIntegrated = all.count { it.authIntegrated },
            withCanInjectAuth = all.count { it.canInjectAuth },
            viewPatchable = all.count { it.canPatchView() }
        )
    }
}

data class DemoEntityStatistics(
    val totalCount: Int,
    val withAuthIntegrated: Int,
    val withCanInjectAuth: Int,
    val viewPatchable: Int
)
