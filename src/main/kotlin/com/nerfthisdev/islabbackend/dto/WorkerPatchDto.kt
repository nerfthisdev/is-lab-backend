package com.nerfthisdev.islabbackend.dto

import com.nerfthisdev.islabbackend.model.enums.Position
import com.nerfthisdev.islabbackend.model.enums.Status
import jakarta.validation.constraints.AssertTrue
import jakarta.validation.constraints.Min

data class WorkerPatchDto(
    val name: String? = null,
    @field:Min(1)
    val salary: Double? = null,
    val rating: Double? = null,
    val position: Position? = null,
    val status: Status? = null,

    // простое частичное обновление координат
    val coordinates: CoordinatesPatchDto? = null,

    // --- ВАЖНО: ЛИБО id, ЛИБО payload ---
    val organizationId: Long? = null,
    val organization: OrganizationUpsertDto? = null,

    val personId: Long? = null,
    val person: PersonUpsertDto? = null,
) {
    // валидация "ровно одно из двух" (или ни одного — тогда не меняем)
    @AssertTrue(message = "Provide either organizationId or organization (but not both)")
    fun isOrgChoiceValid(): Boolean =
        !(organizationId != null && organization != null)

    @AssertTrue(message = "Provide either personId or person (but not both)")
    fun isPersonChoiceValid(): Boolean =
        !(personId != null && person != null)
}


data class OrganizationUpsertDto(
    val fullName: String,
    val employeesCount: Int? = null,
    val annualTurnover: Int? = null,
    val type: com.nerfthisdev.islabbackend.model.enums.OrganizationType? = null,
    val officialAddress: AddressUpsertDto? = null,
    val postalAddress: AddressUpsertDto? = null
)

data class PersonUpsertDto(
    val eyeColor: com.nerfthisdev.islabbackend.model.enums.Color? = null,
    val hairColor: com.nerfthisdev.islabbackend.model.enums.Color? = null,
    val height: Double? = null,
    val nationality: com.nerfthisdev.islabbackend.model.enums.Country? = null,
    val location: LocationUpsertDto? = null
)


data class CoordinatesPatchDto(val x: Double? = null, val y: Double? = null)
data class AddressUpsertDto(val street: String, val town: LocationUpsertDto?)
data class LocationUpsertDto(val x: Double, val y: Long, val z: Double, val name: String)