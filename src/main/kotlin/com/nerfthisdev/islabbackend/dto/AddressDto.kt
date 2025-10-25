package com.nerfthisdev.islabbackend.dto

data class AddressDto(
    val id: Long? = null,
    val street: String,
    val town: LocationDto?,
)
