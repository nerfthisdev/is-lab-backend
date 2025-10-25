package com.nerfthisdev.islabbackend.service

import com.nerfthisdev.islabbackend.dto.WorkerResponseDto
import com.nerfthisdev.islabbackend.model.Worker
import com.nerfthisdev.islabbackend.repo.WorkerRepository
import jakarta.persistence.EntityNotFoundException
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class WorkerService(
    private val repo: WorkerRepository,
    private val mapper: DtoMapper,
) {
    fun list(exactName: String?, pageable: Pageable, containsName: String?): Page<WorkerResponseDto> {
        val page = when {
            exactName != null -> repo.findByName(exactName, pageable)
            containsName != null -> repo.findByNameContainingIgnoreCase(containsName, pageable)
            else -> repo.findAll(pageable)
        }
        return page.map(mapper::toResponseDto)
    }

    fun get(id: Long): WorkerResponseDto {
        return mapper.toResponseDto(find(id))
    }

    fun delete(id: Long) {
        repo.deleteById(id)
    }

    private fun find(id: Long): Worker =
        repo.findById(id).orElse(null)
            ?: throw EntityNotFoundException("Worker $id not found")



}