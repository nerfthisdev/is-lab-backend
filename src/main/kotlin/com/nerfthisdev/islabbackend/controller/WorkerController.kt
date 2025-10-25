package com.nerfthisdev.islabbackend.controller

import com.nerfthisdev.islabbackend.dto.WorkerPatchDto
import com.nerfthisdev.islabbackend.dto.WorkerResponseDto
import com.nerfthisdev.islabbackend.service.WorkerService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/workers")
class WorkerController(
    private val service: WorkerService,
) {

    @PatchMapping("/{id}")
    fun patch(
        @PathVariable id: Long,
        @Valid @RequestBody payload: WorkerPatchDto,
    ): WorkerResponseDto = service.patch(id, payload)
}
