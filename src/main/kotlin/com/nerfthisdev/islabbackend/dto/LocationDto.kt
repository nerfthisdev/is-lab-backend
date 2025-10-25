package com.nerfthisdev.islabbackend.dto

data class LocationDto(
    val id: Long? = null,
    val x: Double,
    val y: Long,
    val z: Double,
    val name: String,
)
