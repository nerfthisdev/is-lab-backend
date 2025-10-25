package com.nerfthisdev.islabbackend.dto

import com.nerfthisdev.islabbackend.model.enums.Color
import com.nerfthisdev.islabbackend.model.enums.Country
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull

data class PersonDto(
    val id: Long? = null,

    val eyeColor: Color,

    @field:NotNull
    val hairColor: Color,

    val location: LocationDto?,

    @field:Min(1)
    val height: Int,

    @field:NotNull
    val nationality: Country,
)
