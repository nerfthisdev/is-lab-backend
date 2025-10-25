package com.nerfthisdev.islabbackend.model

import com.nerfthisdev.islabbackend.model.enums.Position
import com.nerfthisdev.islabbackend.model.enums.Status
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
import jakarta.persistence.OneToOne
import jakarta.persistence.PrePersist
import jakarta.persistence.Table
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import org.hibernate.annotations.Check
import java.time.LocalDate


@Entity
@Table(name = "worker")
@Check(constraints = "salary > 0 AND rating > 0")
class Worker(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @field:NotBlank
    var name: String,

    @OneToOne(optional = false, cascade = [CascadeType.ALL], orphanRemoval = true)
    @JoinColumn(name = "coordinates_id", nullable = false)
    @field:NotNull
    var coordinates: Coordinates,

    @Column(nullable = false)
    var creationDate: LocalDate? = null,

    @ManyToOne(optional = false, cascade = [CascadeType.ALL])
    @JoinColumn(name = "organization_id", nullable = false)
    @NotNull
    var organization: Organization,

    @field:Min(1)
    var salary: Double,

    @field:NotNull
    var rating: Double,

    @Enumerated(EnumType.STRING)
    @field:NotNull
    var position: Position,

    @Enumerated(EnumType.STRING)
    @field:NotNull
    var status: Status,

    @ManyToOne(optional = false, cascade = [CascadeType.ALL])
    @JoinColumn(name = "person_id", nullable = false)
    @field:NotNull
    var person: Person,


    ) {

    @PrePersist
    fun prePersist() {
        if (creationDate == null) {
            creationDate = LocalDate.now()
        }
    }
}
