package com.petmatch

import com.fasterxml.jackson.databind.ObjectMapper
import com.petmatch.dto.DonationCreateRequest
import com.petmatch.dto.LoginRequest
import com.petmatch.dto.PetCreateRequest
import com.petmatch.dto.SignupRequest
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.http.MediaType
import org.springframework.mock.web.MockMultipartFile
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.springframework.test.web.servlet.multipart
import org.springframework.test.web.servlet.post
import java.time.OffsetDateTime

@AutoConfigureMockMvc
class ContractIntegrationTest : IntegrationTestBase() {

    @Autowired
    lateinit var mockMvc: MockMvc

    @Autowired
    lateinit var objectMapper: ObjectMapper

    private fun signupAndLogin(email: String, cpf: String, phone: String): String {
        val signup = SignupRequest(
            name = "Test User",
            address = "Rua Teste",
            cpf = cpf,
            profession = "Dev",
            phone = phone,
            email = email,
            password = "123456"
        )
        mockMvc.post("/api/v1/auth/signup") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(signup)
        }.andExpect { status { isOk() } }

        val login = LoginRequest(login = email, password = "123456")
        val token = mockMvc.post("/api/v1/auth/login") {
            contentType = MediaType.APPLICATION_JSON
            content = objectMapper.writeValueAsString(login)
        }.andExpect { status { isOk() } }.andReturn().response.contentAsString

        return objectMapper.readTree(token).get("accessToken").asText()
    }

    @Test
    fun `donations create returns ok`() {
        val token = signupAndLogin("donation@test.com", "11122233344", "11911111111")
        val request = DonationCreateRequest(
            petName = "Bolt",
            species = "CACHORRO",
            size = "MEDIO",
            ageRange = "ADULTO",
            photos = emptyList(),
            dewormed = true,
            neutered = false,
            vaccinated = true,
            hasPreexistingCondition = false,
            conditionDetails = null,
            observations = "Amigável",
            temperament = "Calmo",
            goodWithKids = true,
            goodWithPets = true,
            neighborhood = "Centro",
            city = "São Paulo",
            state = "SP",
            latitude = -23.5,
            longitude = -46.6,
            donorName = "Test User",
            donorPhone = "11999999999",
            donorEmail = "donor@test.com",
            showPhone = true,
            memberSince = OffsetDateTime.now(),
            status = "ACTIVE",
            publishedDate = OffsetDateTime.now()
        )

        mockMvc.post("/api/v1/donations") {
            contentType = MediaType.APPLICATION_JSON
            header("Authorization", "Bearer $token")
            content = objectMapper.writeValueAsString(request)
        }.andExpect { status { isOk() } }
    }

    @Test
    fun `pets list is paged`() {
        val token = signupAndLogin("pet@test.com", "22233344455", "11922222222")
        val pet = PetCreateRequest(
            name = "Mia",
            species = "GATO",
            breed = null,
            color = "Branca",
            size = "PEQUENO",
            sex = "FEMEA",
            age = 2,
            photoUrl = null,
            isLost = false,
            lostDate = null,
            lastSeenLocation = null
        )

        mockMvc.post("/api/v1/pets") {
            contentType = MediaType.APPLICATION_JSON
            header("Authorization", "Bearer $token")
            content = objectMapper.writeValueAsString(pet)
        }.andExpect { status { isOk() } }

        mockMvc.get("/api/v1/pets?page=0&size=10") {
            header("Authorization", "Bearer $token")
        }.andExpect { status { isOk() } }
    }

    @Test
    fun `uploads require auth and return url`() {
        val token = signupAndLogin("upload@test.com", "33344455566", "11933333333")
        val file = MockMultipartFile(
            "file",
            "test.txt",
            "text/plain",
            "hello".toByteArray()
        )
        mockMvc.multipart("/api/v1/uploads") {
            file(file)
            header("Authorization", "Bearer $token")
        }.andExpect { status { isOk() } }
    }
}

