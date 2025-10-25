package com.nerfthisdev.islabbackend.service

import com.nerfthisdev.islabbackend.dto.AddressDto
import com.nerfthisdev.islabbackend.dto.CoordinatesDto
import com.nerfthisdev.islabbackend.dto.LocationDto
import com.nerfthisdev.islabbackend.dto.OrganizationDto
import com.nerfthisdev.islabbackend.dto.PersonDto
import com.nerfthisdev.islabbackend.dto.WorkerCreateDto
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

    private fun LocationDto.toEntity(): Location =
        Location(
            id = id,
            x = x,
            y = y,
            z = z,
            name = name.trim(),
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
}
