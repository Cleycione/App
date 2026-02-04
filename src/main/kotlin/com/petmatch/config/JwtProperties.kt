package com.petmatch.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "app.jwt")
class JwtProperties {
    lateinit var issuer: String
    var accessTtlMin: Long = 30
    var refreshTtlDays: Long = 30
    lateinit var secret: String
}
