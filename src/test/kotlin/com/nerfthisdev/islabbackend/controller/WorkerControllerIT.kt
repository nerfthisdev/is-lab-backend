package com.nerfthisdev.islabbackend.controller

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.nerfthisdev.islabbackend.model.enums.Position
import com.nerfthisdev.islabbackend.model.enums.Status
import com.nerfthisdev.islabbackend.repo.WorkerRepository
import com.nerfthisdev.islabbackend.testsupport.KPostgresContainer
import com.nerfthisdev.islabbackend.testsupport.WorkersFixtures
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.post
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper
import kotlin.test.assertEquals


@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class WorkerControllerIT(
    @Autowired val mockMvc: MockMvc
) : KPostgresContainer() {

    private val objectMapper = jacksonObjectMapper()

    @Test
    fun `should return empty list initially`() {
        mockMvc.get("/api/workers")
            .andExpect {
                status { isOk() }
                content { contentType(MediaType.APPLICATION_JSON) }
                jsonPath("$.content.length()") { value(0) }
            }
    }


    @Test
    fun `should create worker and return it`() {
        val body = mapOf(
            "name" to "John Doe",
            "salary" to 5000.0,
            "rating" to 4.7,
            "position" to Position.LEAD_DEVELOPER,
            "status" to Status.HIRED
        )

        val result = mockMvc.post("/api/workers") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(body)
        }
            .andExpect {
                status { isCreated() }
                content { contentType(MediaType.APPLICATION_JSON) }
            }
            .andReturn()

        val responseBody = result.response.contentAsString
        val createdName = objectMapper.readTree(responseBody).get("name").asText()

        assertEquals("John Doe", createdName)
    }
}