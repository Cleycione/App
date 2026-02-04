package com.petmatch

import com.fasterxml.jackson.databind.ObjectMapper
import com.petmatch.dto.LoginRequest
import com.petmatch.dto.PostCreateRequest
import com.petmatch.dto.SignupRequest
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post
import java.time.OffsetDateTime

@AutoConfigureMockMvc
class PostIntegrationTest : IntegrationTestBase() {
    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var objectMapper: ObjectMapper

    @Test
    fun `create post`() {
        val signup = SignupRequest(
            name = "Joao",
            address = "Rua B",
            cpf = "98765432100",
            profession = "Dev",
            phone = "11888888888",
            email = "joao@test.com",
            password = "123456"
        )
        mockMvc.post("/api/v1/auth/signup") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(signup)
        }.andExpect { status { isOk() } }

        val login = LoginRequest(login = "joao@test.com", password = "123456")
        val token = mockMvc.post("/api/v1/auth/login") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(login)
        }.andExpect { status { isOk() } }.andReturn().response.contentAsString

        val access = objectMapper.readTree(token).get("accessToken").asText()

        val create = PostCreateRequest(
            status = "LOST",
            photos = listOf(),
            neighborhood = "Centro",
            city = "São Paulo",
            state = "SP",
            latitude = -23.5,
            longitude = -46.6,
            occurredAt = OffsetDateTime.now(),
            species = "CACHORRO",
            size = "MEDIO",
            color = "Marrom",
            characteristics = "Orelhas grandes",
            observations = "Muito dócil",
            hasCollar = true,
            injured = false,
            injuryDetails = null,
            contactAddress = "Rua B, 123",
            contactPhone = "11999999999",
            occurrenceType = "PERDI"
        )

        mockMvc.post("/api/v1/posts") {
            contentType = MediaType.APPLICATION_JSON
            header("Authorization", "Bearer $access")
            content = objectMapper.writeValueAsString(create)
        }.andExpect { status { isOk() } }
    }
}
