package com.nerfthisdev.islabbackend.model

import com.nerfthisdev.islabbackend.model.enums.OrganizationType
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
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
import jakarta.validation.constraints.Size
import org.hibernate.annotations.Check

@Entity
@Table(name = "organization")
@Check(constraints = "annual_turnover > 0 AND employees_count > 0")
class Organization(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(optional = true, cascade = [CascadeType.ALL])
    @JoinColumn(name = "official_address_id")
    var officialAddress: Address? = null,

    @Column(name = "annual_turnover")
    @field:Min(1)
    var annualTurnover: Int,

    @Column(name = "employee_count")
    @field:Min(1)
    var employeeCount: Int,

    @field:Size(max = 1638)
    var fullName: String,

    @Enumerated(EnumType.STRING)
    @field:NotNull
    var organizationType: OrganizationType,

    @ManyToOne(optional = false, cascade = [CascadeType.ALL])
    @JoinColumn(name = "postal_address_id", nullable = false)
    @field:NotNull
    var postalAddress: Address,

    )
