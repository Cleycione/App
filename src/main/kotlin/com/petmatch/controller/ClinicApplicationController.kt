package com.petmatch.controller

import com.petmatch.dto.ApplicationStatusResponse
import com.petmatch.dto.ClinicApplicationRequest
import com.petmatch.service.ClinicApplicationService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/clinics")
class ClinicApplicationController(private val service: ClinicApplicationService) {
    @PostMapping("/applications")
    fun apply(@Valid @RequestBody request: ClinicApplicationRequest): ApplicationStatusResponse =
        service.create(SecurityUtils.currentUserId(), request)
}

