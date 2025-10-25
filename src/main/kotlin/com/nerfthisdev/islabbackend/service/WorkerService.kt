package com.nerfthisdev.islabbackend.service

import com.nerfthisdev.islabbackend.dto.WorkerPatchDto
import com.nerfthisdev.islabbackend.dto.WorkerResponseDto
import com.nerfthisdev.islabbackend.model.Worker
import com.nerfthisdev.islabbackend.model.enums.Status
import com.nerfthisdev.islabbackend.repo.OrganizationRepository
import com.nerfthisdev.islabbackend.repo.PersonRepository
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
    private val organizationRepository: OrganizationRepository,
    private val personRepository: PersonRepository,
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

    @Transactional
    fun delete(id: Long) {
        repo.deleteById(id)
    }

    @Transactional
    fun patch(id: Long, payload: WorkerPatchDto): WorkerResponseDto {
        val worker = find(id)

        payload.name?.let { worker.name = it.trim() }
        payload.salary?.let { worker.salary = it }
        payload.rating?.let { worker.rating = it }
        payload.position?.let { worker.position = it }
        payload.status?.let { worker.status = it }

        payload.coordinates?.let { coords ->
            coords.x?.let { worker.coordinates.x = it.toLong() }
            coords.y?.let { worker.coordinates.y = it }
        }

        when {
            payload.organizationId != null -> {
                worker.organization = organizationRepository.findById(payload.organizationId).orElse(null)
                    ?: throw EntityNotFoundException("Organization ${payload.organizationId} not found")
            }
            payload.organization != null -> {
                worker.organization = mapper.toOrganizationEntity(payload.organization)
            }
        }

        when {
            payload.personId != null -> {
                worker.person = personRepository.findById(payload.personId).orElse(null)
                    ?: throw EntityNotFoundException("Person ${payload.personId} not found")
            }
            payload.person != null -> {
                worker.person = mapper.toPersonEntity(payload.person)
            }
        }

        val saved = repo.save(worker)
        return mapper.toResponseDto(saved)
    }

    @Transactional
    fun hire(id: Long): WorkerResponseDto {
        val worker = find(id)
        worker.status = Status.HIRED
        return mapper.toResponseDto(worker)
    }

    @Transactional
    fun fire(id: Long): WorkerResponseDto {
        val worker = find(id)
        worker.status = Status.FIRED
        return mapper.toResponseDto(worker)
    }

    private fun find(id: Long): Worker =
        repo.findById(id).orElse(null)
            ?: throw EntityNotFoundException("Worker $id not found")


}
