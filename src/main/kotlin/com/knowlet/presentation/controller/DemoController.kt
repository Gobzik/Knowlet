package com.knowlet.presentation.controller

import com.knowlet.application.port.input.CreateDemoUseCase
import com.knowlet.application.port.input.DeleteDemoUseCase
import com.knowlet.application.port.input.GenerateDemoUseCase
import com.knowlet.application.port.input.GetDemoUseCase
import com.knowlet.application.service.DemoUrlService
import com.knowlet.presentation.dto.CreateDemoRequest
import com.knowlet.presentation.dto.DemoListResponse
import com.knowlet.presentation.dto.DemoResponse
import com.knowlet.presentation.dto.GenerateDemoRequest
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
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
class DemoController(
    private val createDemoUseCase: CreateDemoUseCase,
    private val getDemoUseCase: GetDemoUseCase,
    private val deleteDemoUseCase: DeleteDemoUseCase,
    private val generateDemoUseCase: GenerateDemoUseCase,
    private val demoUrlService: DemoUrlService,
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createDemoEntity(
        @Valid @RequestBody request: CreateDemoRequest,
    ): ResponseEntity<DemoResponse> {
        val command = request.toCommand()
        val demoEntity = createDemoUseCase.createDemoEntity(command)
        val response = DemoResponse.fromDomain(demoEntity)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .header("Location", "/api/v1/demo-entities/${demoEntity.id}")
            .body(response)
    }

    @GetMapping("/{id}")
    fun getDemoEntityById(
        @PathVariable id: UUID,
    ): ResponseEntity<DemoResponse> {
        val demoEntity = getDemoUseCase.getById(id)
        val demoWithUrl = demoUrlService.getDemoWithUrl(demoEntity)
        val response = DemoResponse.fromDomain(demoWithUrl)

        return ResponseEntity.ok(response)
    }

    @GetMapping("/path/{demoPath}")
    fun getDemoEntityByPath(
        @PathVariable demoPath: String,
    ): ResponseEntity<DemoResponse> {
        val demoEntity = getDemoUseCase.getByDemoPath(demoPath)
        val demoWithUrl = demoUrlService.getDemoWithUrl(demoEntity)
        val response = DemoResponse.fromDomain(demoWithUrl)

        return ResponseEntity.ok(response)
    }

    @GetMapping
    fun getAllDemoEntities(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "10") pageSize: Int,
    ): ResponseEntity<DemoListResponse> {
        val allEntities = getDemoUseCase.getAll()

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, allEntities.size)
        val pageEntities = allEntities.subList(start.coerceAtLeast(0), end)
        val entitiesWithUrls = demoUrlService.getDemosWithUrls(pageEntities)

        val response =
            DemoListResponse.fromDomain(
                entities = entitiesWithUrls,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }

    @RequestMapping(
        method = [RequestMethod.HEAD],
        value = ["/{id}"],
    )
    fun checkDemoEntityExists(
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        val exists = getDemoUseCase.existsById(id)

        return if (exists) {
            ResponseEntity.ok().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteDemoEntity(
        @PathVariable id: UUID,
    ): ResponseEntity<Void> {
        deleteDemoUseCase.deleteById(id)

        return ResponseEntity
            .status(HttpStatus.NO_CONTENT)
            .build()
    }

    @GetMapping("/search")
    fun searchDemoEntities(
        @RequestParam(required = false) descriptionContains: String?,
        @RequestParam(required = false) authIntegrated: Boolean?,
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = "20") pageSize: Int,
    ): ResponseEntity<DemoListResponse> {
        val allEntities = getDemoUseCase.getAll()

        val filtered =
            allEntities.filter { entity ->
                (descriptionContains == null || entity.description.contains(descriptionContains, ignoreCase = true)) &&
                    (authIntegrated == null || entity.authIntegrated == authIntegrated)
            }

        val start = (page - 1) * pageSize
        val end = minOf(start + pageSize, filtered.size)
        val pageEntities = filtered.subList(start.coerceAtLeast(0), end)
        val entitiesWithUrls = demoUrlService.getDemosWithUrls(pageEntities)

        val response =
            DemoListResponse.fromDomain(
                entities = entitiesWithUrls,
                page = page,
                pageSize = pageSize,
            )

        return ResponseEntity.ok(response)
    }

    @PostMapping("/generate")
    fun generateDemo(
        @RequestBody request: GenerateDemoRequest,
    ): ResponseEntity<Void> {
        generateDemoUseCase.generateDemo(request.description)
        return ResponseEntity.status(HttpStatus.ACCEPTED).build()
    }
}
