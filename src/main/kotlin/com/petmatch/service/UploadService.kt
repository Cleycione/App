package com.petmatch.service

import com.petmatch.config.UploadProperties
import org.springframework.stereotype.Service
import org.springframework.util.StringUtils
import org.springframework.web.multipart.MultipartFile
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.UUID

@Service
class UploadService(private val props: UploadProperties) {
    fun store(file: MultipartFile): String {
        val uploadDir = Paths.get(props.dir)
        Files.createDirectories(uploadDir)
        val ext = StringUtils.getFilenameExtension(file.originalFilename ?: "")
        val filename = "${UUID.randomUUID()}${if (ext.isNullOrBlank()) "" else ".$ext"}"
        val target: Path = uploadDir.resolve(filename)
        file.inputStream.use { input -> Files.copy(input, target) }
        return "/uploads/$filename"
    }
}
