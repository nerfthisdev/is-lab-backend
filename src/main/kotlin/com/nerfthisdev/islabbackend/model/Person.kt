package com.nerfthisdev.islabbackend.model

import com.nerfthisdev.islabbackend.model.enums.Color
import com.nerfthisdev.islabbackend.model.enums.Country
import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull

@Entity
@Table(name = "person")
class Person(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Enumerated(EnumType.STRING)
    var eyeColor: Color,

    @Enumerated(EnumType.STRING)
    @field:NotNull
    var hairColor: Color,

    @ManyToOne(optional = true, cascade = [CascadeType.ALL])
    @JoinColumn(name = "location_id")
    var location: Location? = null,

    @field:Min(1)
    var height: Int,

    @Enumerated(EnumType.STRING)
    @field:NotNull
    var nationality: Country


)
