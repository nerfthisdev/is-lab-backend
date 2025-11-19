package com.nerfthisdev.islabbackend.controller

import com.nerfthisdev.islabbackend.dto.WorkerPatchDto
import com.nerfthisdev.islabbackend.dto.WorkerResponseDto
import com.nerfthisdev.islabbackend.service.WorkerService
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.web.PageableDefault
import org.springframework.data.web.SortDefault
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/workers")
class WorkerController(
    private val service: WorkerService,
) {


    @GetMapping
    fun list(
        @PageableDefault(size = 10)
        @SortDefault(sort = ["id"])
        pageable: Pageable,
        @RequestParam(required = false) name: String?,
        @RequestParam(required = false, name = "nameContains") nameContains: String?,
    ): Page<WorkerResponseDto> {
        return service.list(name, pageable, nameContains)
    }

    @PatchMapping("/{id}")
    fun patch(
        @PathVariable id: Long,
        @Valid @RequestBody payload: WorkerPatchDto,
    ): WorkerResponseDto = service.patch(id, payload)

}
