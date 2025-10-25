package com.nerfthisdev.islabbackend.service

import com.nerfthisdev.islabbackend.dto.AddressDto
import com.nerfthisdev.islabbackend.dto.AddressUpsertDto
import com.nerfthisdev.islabbackend.dto.CoordinatesDto
import com.nerfthisdev.islabbackend.dto.LocationDto
import com.nerfthisdev.islabbackend.dto.LocationUpsertDto
import com.nerfthisdev.islabbackend.dto.OrganizationDto
import com.nerfthisdev.islabbackend.dto.OrganizationUpsertDto
import com.nerfthisdev.islabbackend.dto.PersonDto
import com.nerfthisdev.islabbackend.dto.PersonUpsertDto
import com.nerfthisdev.islabbackend.dto.WorkerCreateDto
import com.nerfthisdev.islabbackend.dto.WorkerResponseDto
import com.nerfthisdev.islabbackend.model.Address
import com.nerfthisdev.islabbackend.model.Coordinates
import com.nerfthisdev.islabbackend.model.Location
import com.nerfthisdev.islabbackend.model.Organization
import com.nerfthisdev.islabbackend.model.Person
import com.nerfthisdev.islabbackend.model.Worker
import org.springframework.stereotype.Component

@Component
class DtoMapper {

    fun toWorkerEntity(source: WorkerCreateDto, workerId: Long? = null): Worker =
        Worker(
            id = workerId,
            name = source.name.trim(),
            coordinates = source.coordinates.toEntity(),
            organization = source.organization.toEntity(),
            salary = source.salary,
            rating = source.rating,
            position = source.position,
            status = source.status,
            person = source.person.toEntity(),
        )


    fun toOrganizationEntity(source: OrganizationUpsertDto): Organization {
        val fullName = source.fullName.trim()
        require(fullName.isNotBlank()) { "Organization fullName must not be blank" }

        val turnover = source.annualTurnover
            ?: throw IllegalArgumentException("Organization annualTurnover is required")
        require(turnover > 0) { "Organization annualTurnover must be greater than 0" }

        val employeeCount = source.employeesCount
            ?: throw IllegalArgumentException("Organization employeesCount is required")
        require(employeeCount > 0) { "Organization employeesCount must be greater than 0" }

        val type = source.type
            ?: throw IllegalArgumentException("Organization type is required")

        val postalAddress = source.postalAddress?.toEntity()
            ?: throw IllegalArgumentException("Organization postalAddress is required")

        return Organization(
            officialAddress = source.officialAddress?.toEntity(),
            annualTurnover = turnover,
            employeeCount = employeeCount,
            fullName = fullName,
            organizationType = type,
            postalAddress = postalAddress,
        )
    }

    fun toPersonEntity(source: PersonUpsertDto): Person {
        val height = source.height
            ?: throw IllegalArgumentException("Person height is required")

        require(height > 0) { "Person height must be greater than 0" }
        require(height == height.toInt().toDouble()) { "Person height must be a whole number" }

        return Person(
            eyeColor = source.eyeColor
                ?: throw IllegalArgumentException("Person eyeColor is required"),
            hairColor = source.hairColor
                ?: throw IllegalArgumentException("Person hairColor is required"),
            location = source.location?.toEntity(),
            height = height.toInt(),
            nationality = source.nationality
                ?: throw IllegalArgumentException("Person nationality is required"),
        )
    }

    private fun CoordinatesDto.toEntity(): Coordinates =
        Coordinates(
            id = id,
            x = x,
            y = y,
        )

    private fun OrganizationDto.toEntity(): Organization =
        Organization(
            id = id,
            officialAddress = officialAddress?.toEntity(),
            annualTurnover = annualTurnover,
            employeeCount = employeesCount,
            fullName = fullName.trim(),
            organizationType = type,
            postalAddress = postalAddress.toEntity(),
        )

    private fun AddressDto.toEntity(): Address =
        Address(
            id = id,
            street = street.trim(),
            town = town?.toEntity(),
        )

    private fun AddressUpsertDto.toEntity(): Address =
        Address(
            street = street.trim().also {
                require(it.isNotBlank()) { "Address street must not be blank" }
            },
            town = town?.toEntity(),
        )

    private fun LocationDto.toEntity(): Location =
        Location(
            id = id,
            x = x,
            y = y,
            z = z,
            name = name.trim(),
        )

    private fun LocationUpsertDto.toEntity(): Location =
        Location(
            x = x,
            y = y,
            z = z,
            name = name.trim().also {
                require(it.isNotBlank()) { "Location name must not be blank" }
            },
        )

    private fun PersonDto.toEntity(): Person =
        Person(
            id = id,
            eyeColor = eyeColor,
            hairColor = hairColor,
            location = location?.toEntity(),
            height = height,
            nationality = nationality,
        )


    fun toResponseDto(worker: Worker): WorkerResponseDto =
        WorkerResponseDto(
            id = worker.id ?: error("Worker.id is null before saving"),
            name = worker.name,
            creationDate = worker.creationDate
                ?: error("creationDate must be set before mapping to response"),
            salary = worker.salary,
            rating = worker.rating,
            position = worker.position,
            status = worker.status,
            coordinates = worker.coordinates.toDto(),
            organization = worker.organization?.toDto(),
            person = worker.person.toDto()
        )

    private fun Coordinates.toDto(): CoordinatesDto =
        CoordinatesDto(
            id = this.id,
            x = this.x,
            y = this.y
        )

    private fun Location.toDto(): LocationDto =
        LocationDto(
            id = this.id,
            x = this.x,
            y = this.y,
            z = this.z,
            name = this.name
        )

    private fun Address.toDto(): AddressDto =
        AddressDto(
            id = this.id,
            street = this.street,
            town = this.town?.toDto()
        )

    private fun Organization.toDto(): OrganizationDto =
        OrganizationDto(
            id = this.id,
            officialAddress = this.officialAddress?.toDto(),
            annualTurnover = this.annualTurnover,
            employeesCount = this.employeeCount,     // DTO имя employeesCount
            fullName = this.fullName,
            type = this.organizationType,
            postalAddress = this.postalAddress.toDto()
        )

    private fun Person.toDto(): PersonDto =
        PersonDto(
            id = this.id,
            eyeColor = this.eyeColor,
            hairColor = this.hairColor,
            location = this.location?.toDto(),
            height = this.height,
            nationality = this.nationality
        )

}
