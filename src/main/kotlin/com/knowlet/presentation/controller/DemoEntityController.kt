package com.knowlet.presentation.controller

import com.knowlet.application.port.input.CreateDemoEntityUseCase
import com.knowlet.application.port.input.DeleteDemoEntityCommand
import com.knowlet.application.port.input.DeleteDemoEntityUseCase
import com.knowlet.application.port.input.GetDemoEntityUseCase
import com.knowlet.application.port.input.UpdateDemoEntityAuthIntegrationUseCase
import com.knowlet.application.service.GetDemoEntityService
import com.knowlet.presentation.dto.CreateDemoEntityRequest
import com.knowlet.presentation.dto.DemoEntityListResponse
import com.knowlet.presentation.dto.DemoEntityResponse
import com.knowlet.presentation.dto.UpdateDemoEntityAuthRequest
import com.knowlet.presentation.mapper.DemoEntityMapper
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestMethod
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/demo-entities")
class DemoEntityController(
    private val createDemoEntityUseCase: CreateDemoEntityUseCase,
    private val getDemoEntityUseCase: GetDemoEntityUseCase,
    private val updateDemoEntityAuthIntegrationUseCase: UpdateDemoEntityAuthIntegrationUseCase,
    private val deleteDemoEntityUseCase: DeleteDemoEntityUseCase,
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createDemoEntity(
        @Valid @RequestBody request: CreateDemoEntityRequest,
    ): ResponseEntity<DemoEntityResponse> {
        val command = request.toCommand()
        val demoEntity = createDemoEntityUseCase.createDemoEntity(command)
        val response = DemoEntityResponse.fromDomain(demoEntity)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .header("Location", "/api/v1/demo-entities/${demoEntity.id}")
            .body(response)
    }

    @GetMapping("/{id}")
    fun getDemoEntityById(
        @PathVariable id: UUID,
    ): ResponseEntity<DemoEntityResponse> {
        val demoEntity = getDemoEntityUseCase.getById(id)
        val response = DemoEntityResponse.fromDomain(demoEntity)

        return ResponseEntity.ok(response)
    }

    @GetMapping("/path/{demoPath}")
    fun getDemoEntityByPath(
        @PathVariable demoPath: String,
    ): ResponseEntity<DemoEntityResponse> {
        val demoEntity = getDemoEntityUseCase.getByDemoPath(demoPath)
        val response = DemoEntityResponse.fromDomain(demoEntity)

        return ResponseEntity.ok(response)
    }

    @GetMapping
    fun getAllDemoEntities(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "10") pageSize: Int,
    ): ResponseEntity<DemoEntityListResponse> {
        val allEntities = getDemoEntityUseCase.getAll()

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, allEntities.size)
        val pageEntities = allEntities.subList(start.coerceAtLeast(0), end)

        val response =
            DemoEntityListResponse.fromDomain(
                entities = pageEntities,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }

    @PatchMapping("/{id}/auth-integration")
    fun updateAuthIntegration(
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateDemoEntityAuthRequest,
    ): ResponseEntity<DemoEntityResponse> {
        val command = request.toCommand(id)
        val updatedEntity = updateDemoEntityAuthIntegrationUseCase.execute(command)
        val response = DemoEntityMapper.toResponse(updatedEntity)

        return ResponseEntity.ok(response)
    }

    @GetMapping("/view-patchable")
    fun getViewPatchableDemoEntities(): ResponseEntity<List<DemoEntityResponse>> {
        val service =
            getDemoEntityUseCase as? GetDemoEntityService
                ?: throw IllegalStateException("GetDemoEntityUseCase implementation not found")

        val patchableEntities = service.getViewPatchable()
        val responses = DemoEntityMapper.toResponseList(patchableEntities)

        return ResponseEntity.ok(responses)
    }

    @RequestMapping(
        method = [RequestMethod.HEAD],
        value = ["/{id}"],
    )
    fun checkDemoEntityExists(
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        val exists = getDemoEntityUseCase.existsById(id)

        return if (exists) {
            ResponseEntity.notFound().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteDemoEntity(
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        deleteDemoEntityUseCase.deleteDemoEntity(DeleteDemoEntityCommand(id))

        return ResponseEntity
            .status(HttpStatus.NO_CONTENT)
            .build()
    }

    @GetMapping("/search")
    fun searchDemoEntities(
        @RequestParam(required = false) descriptionContains: String?,
        @RequestParam(required = false) authIntegrated: Boolean?,
        @RequestParam(required = false) canInjectAuth: Boolean?,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "20") pageSize: Int,
    ): ResponseEntity<DemoEntityListResponse> {
        val allEntities = getDemoEntityUseCase.getAll()

        val filtered =
            allEntities.filter { entity ->
                (descriptionContains == null || entity.description.contains(descriptionContains, ignoreCase = true)) &&
                    (authIntegrated == null || entity.authIntegrated == authIntegrated) &&
                    (canInjectAuth == null || entity.canInjectAuth == canInjectAuth)
            }

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, filtered.size)
        val pageEntities = filtered.subList(start.coerceAtLeast(0), end)

        val response =
            DemoEntityListResponse.fromDomain(
                entities = pageEntities,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }
}
