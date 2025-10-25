package com.nerfthisdev.islabbackend.dto

import com.nerfthisdev.islabbackend.model.enums.Position
import com.nerfthisdev.islabbackend.model.enums.Status
import jakarta.validation.Valid
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive

data class WorkerCreateDto(
    @field:NotBlank
    val name: String,

    @field:Valid
    @field:NotNull
    val coordinates: CoordinatesDto,

    @field:Valid
    @field:NotNull
    val organization: OrganizationDto,

    @field:DecimalMin(value = "1.0")
    val salary: Double,

    @field:Positive
    val rating: Double,

    @field:NotNull
    val position: Position,

    @field:NotNull
    val status: Status,

    @field:Valid
    @field:NotNull
    val person: PersonDto,
)
