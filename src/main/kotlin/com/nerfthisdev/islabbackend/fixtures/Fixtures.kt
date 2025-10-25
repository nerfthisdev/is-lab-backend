package com.nerfthisdev.islabbackend.fixtures

import com.nerfthisdev.islabbackend.model.Address
import com.nerfthisdev.islabbackend.model.Coordinates
import com.nerfthisdev.islabbackend.model.Location
import com.nerfthisdev.islabbackend.model.Organization
import com.nerfthisdev.islabbackend.model.Person
import com.nerfthisdev.islabbackend.model.Worker
import com.nerfthisdev.islabbackend.model.enums.Color
import com.nerfthisdev.islabbackend.model.enums.Country
import com.nerfthisdev.islabbackend.model.enums.OrganizationType
import com.nerfthisdev.islabbackend.model.enums.Position
import com.nerfthisdev.islabbackend.model.enums.Status
import net.datafaker.Faker
import java.util.Locale
import kotlin.random.Random

object Fixtures {
    private val faker = Faker(Locale.ENGLISH)
    private val seed = Random(67)

    fun coordinates() = Coordinates(
        id = null,
        x = faker.number().numberBetween(1, 227).toLong(),
        y = faker.number().randomDouble(2, -100, 227),
    )

    fun location() = Location(
        id = null,
        x = faker.number().randomDouble(2, -100, 300),
        y = faker.number().randomNumber(),
        z = faker.number().randomDouble(2, -100, 300),
        name = faker.address().cityName(),
    )

    fun address(town: Location = location()) = Address(
        id = null,
        street = faker.address().streetName(),
        town = town
    )

    fun organization(
        official: Address = address(),
        postal: Address = address(),
    ) = Organization(
        id = null,
        fullName = faker.company().name(),
        employeeCount = faker.number().numberBetween(1, 100000),
        annualTurnover = faker.number().numberBetween(1, 1000000),
        organizationType = OrganizationType.values().random(seed),
        officialAddress = official,
        postalAddress = postal,
    )

    fun person(location: Location = location()) = Person(
        id = null,
        eyeColor = Color.values().random(seed),
        hairColor = Color.values().random(seed),
        height = faker.number().numberBetween(1, 200),
        nationality = Country.values().random(seed),
        location = location

    )

    fun worker(
        coords: Coordinates = coordinates(),
        org: Organization = organization(),
        p: Person = person(),
    ) = Worker(
        id = null,
        name = faker.name().fullName(),
        coordinates = coords,
        creationDate = null,
        organization = org,
        salary = faker.number().randomDouble(2, 100, 10000),
        rating = faker.number().randomDouble(2, 1, 5),
        position = Position.values().random(seed),
        status = Status.values().random(seed),
        person = p
    )
}