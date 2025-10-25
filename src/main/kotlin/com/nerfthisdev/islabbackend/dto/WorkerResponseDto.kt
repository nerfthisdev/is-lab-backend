package com.nerfthisdev.islabbackend.dto

import com.nerfthisdev.islabbackend.model.enums.Position
import com.nerfthisdev.islabbackend.model.enums.Status
import java.time.LocalDate

class WorkerResponseDto(
    var id: Long,
    var name: String,
    var creationDate: LocalDate,
    var salary: Double,
    var rating: Double,
    var position: Position,
    var status: Status,
    var coordinates: CoordinatesDto,
    var organization: OrganizationDto?,
    var person: PersonDto,
) {
}