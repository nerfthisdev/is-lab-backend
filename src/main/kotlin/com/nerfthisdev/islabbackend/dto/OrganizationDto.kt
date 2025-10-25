package com.nerfthisdev.islabbackend.dto

import com.nerfthisdev.islabbackend.model.enums.OrganizationType
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class OrganizationDto(
    val id: Long? = null,
    val officialAddress: AddressDto?,
    @field:Min(1)
    val annualTurnover: Int,
    @field:Min(1)
    val employeesCount: Int,
    @field:NotBlank
    val fullName: String,
    @field:NotNull
    val type: OrganizationType,
    @field:NotNull
    val postalAddress: AddressDto,
)
