package com.example.api.user

import com.example.user.domain.User
import com.example.user.domain.UserRole
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

// Request: @Valid + data class — bad example의 Map<String, String> 대신
data class RegisterRequest(
    @field:Email @field:NotBlank val email: String,
    @field:NotBlank @field:Size(min = 8) val password: String,
    @field:NotBlank val name: String,
    val phone: String?,
)

data class LoginRequest(
    @field:Email @field:NotBlank val email: String,
    @field:NotBlank val password: String,
)

// Response: 비밀번호를 절대 포함하지 않는다
// bad example: User 엔티티를 그대로 반환해 password까지 노출됐다
data class UserResponse(val id: Long, val email: String, val name: String, val point: Int, val roles: Set<UserRole>) {
    companion object {
        fun from(user: User) = UserResponse(user.id!!, user.email, user.name, user.point, user.roles)
    }
}

data class LoginResponse(val token: String)
