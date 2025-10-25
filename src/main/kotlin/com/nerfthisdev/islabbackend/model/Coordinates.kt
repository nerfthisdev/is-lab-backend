package com.nerfthisdev.islabbackend.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.NotNull

@Entity
@Table(name = "coordinates")
class Coordinates(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @field:Max(227)
    var x: Long,

    @field:NotNull
    var y: Double,
)
