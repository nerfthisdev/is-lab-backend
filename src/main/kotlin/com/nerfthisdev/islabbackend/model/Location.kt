package com.nerfthisdev.islabbackend.model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.validation.constraints.NotNull

@Entity
@Table(name = "location")
class Location(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    var x: Double,
    var y: Long,

    @field:NotNull
    var z: Double,

    @field:NotNull
    var name: String,

    )
