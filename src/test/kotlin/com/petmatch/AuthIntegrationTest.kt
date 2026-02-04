package com.petmatch

import com.fasterxml.jackson.databind.ObjectMapper
import com.petmatch.dto.LoginRequest
import com.petmatch.dto.SignupRequest
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.post

@AutoConfigureMockMvc
class AuthIntegrationTest : IntegrationTestBase() {

    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var objectMapper: ObjectMapper

    @Test
    fun `signup and login flow`() {
        val signup = SignupRequest(
            name = "Ana",
            address = "Rua A",
            cpf = "12345678901",
            profession = "Vet",
            phone = "11999999999",
            email = "ana@test.com",
            password = "123456"
        )
        mockMvc.post("/api/v1/auth/signup") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(signup)
        }.andExpect {
            status { isOk() }
        }

        val login = LoginRequest(login = "ana@test.com", password = "123456")
        mockMvc.post("/api/v1/auth/login") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(login)
        }.andExpect {
            status { isOk() }
        }
    }
}
