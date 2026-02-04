package com.petmatch

import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.testcontainers.containers.PostgreSQLContainer
import org.testcontainers.junit.jupiter.Testcontainers

@SpringBootTest
@Testcontainers
abstract class IntegrationTestBase {
    companion object {
        private val postgres = PostgreSQLContainer("postgis/postgis:16-3.4")
            .withDatabaseName("petmatch")
            .withUsername("petmatch")
            .withPassword("petmatch")
            .apply { start() }

        @DynamicPropertySource
        @JvmStatic
        fun register(registry: DynamicPropertyRegistry) {
            registry.add("spring.datasource.url") { postgres.jdbcUrl }
            registry.add("spring.datasource.username") { postgres.username }
            registry.add("spring.datasource.password") { postgres.password }
        }
    }
}
