package com.petmatch.controller

import com.petmatch.dto.UploadResponse
import com.petmatch.service.UploadService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.multipart.MultipartFile

@RestController
@RequestMapping("/api/v1/uploads")
class UploadController(private val uploadService: UploadService) {
    @PostMapping
    fun upload(@RequestParam file: MultipartFile): UploadResponse =
        UploadResponse(uploadService.store(file))
}
