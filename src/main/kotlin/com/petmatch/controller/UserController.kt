package com.petmatch.controller

import com.petmatch.dto.OkResponse
import com.petmatch.dto.PreferencesRequest
import com.petmatch.dto.TrustedDeviceRequest
import com.petmatch.dto.UserResponse
import com.petmatch.dto.UserUpdateRequest
import com.petmatch.service.UserService
import com.petmatch.util.SecurityUtils
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.PathVariable

@RestController
@RequestMapping("/api/v1/users")
class UserController(private val userService: UserService) {

    @GetMapping("/me")
    fun me(): UserResponse = userService.getUser(SecurityUtils.currentUserId())

    @PatchMapping("/me")
    fun update(@RequestBody request: UserUpdateRequest): OkResponse {
        userService.updateUser(SecurityUtils.currentUserId(), request)
        return OkResponse()
    }

    @PatchMapping("/me/preferences")
    fun updatePreferences(@RequestBody request: PreferencesRequest): OkResponse {
        userService.updatePreferences(SecurityUtils.currentUserId(), request)
        return OkResponse()
    }

    @PostMapping("/me/trusted-devices")
    fun trustedDevice(@Valid @RequestBody request: TrustedDeviceRequest): OkResponse {
        userService.saveTrustedDevice(SecurityUtils.currentUserId(), request)
        return OkResponse()
    }

    @DeleteMapping("/me/trusted-devices/{deviceId}")
    fun deleteTrustedDevice(@PathVariable deviceId: String): OkResponse {
        userService.deleteTrustedDevice(SecurityUtils.currentUserId(), deviceId)
        return OkResponse()
    }
}
