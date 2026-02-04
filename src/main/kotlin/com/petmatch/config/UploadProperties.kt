package com.petmatch.config

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.context.annotation.Configuration

@Configuration
@ConfigurationProperties(prefix = "app.upload")
class UploadProperties {
    lateinit var dir: String
}
