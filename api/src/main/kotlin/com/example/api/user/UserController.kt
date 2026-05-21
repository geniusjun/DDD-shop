package com.example.api.user

import com.example.api.auth.AuthUser
import com.example.api.auth.JwtTokenProvider
import com.example.application.user.UserApplicationService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userApplicationService: UserApplicationService,
    private val jwtTokenProvider: JwtTokenProvider,
) {
    @PostMapping("/register")
    fun register(@Valid @RequestBody request: RegisterRequest): ResponseEntity<UserResponse> {
        val user = userApplicationService.register(request.email, request.password, request.name, request.phone)
        return ResponseEntity.ok(UserResponse.from(user))
    }

    @PostMapping("/login")
    fun login(@Valid @RequestBody request: LoginRequest): ResponseEntity<LoginResponse> {
        val user = userApplicationService.login(request.email, request.password)
        // 인증 성공 시 JWT 발급 — 이후 모든 요청은 이 토큰을 Authorization 헤더에 포함
        val token = jwtTokenProvider.generateToken(user.id!!)
        return ResponseEntity.ok(LoginResponse("Bearer $token"))
    }

    @GetMapping
    fun listUsers(): ResponseEntity<List<UserResponse>> {
        val users = userApplicationService.listUsers()
        return ResponseEntity.ok(users.map { UserResponse.from(it) })
    }

    // JwtAuthenticationFilter가 토큰을 파싱해 SecurityContext에 AuthUser를 설정
    // @AuthenticationPrincipal이 SecurityContext에서 꺼내 파라미터로 주입
    @GetMapping("/me")
    fun getMe(@AuthenticationPrincipal authUser: AuthUser): ResponseEntity<UserResponse> {
        val user = userApplicationService.getUser(authUser.userId)
        return ResponseEntity.ok(UserResponse.from(user))
    }

    @DeleteMapping("/me")
    fun withdraw(@AuthenticationPrincipal authUser: AuthUser): ResponseEntity<Void> {
        userApplicationService.withdraw(authUser.userId)
        return ResponseEntity.noContent().build()
    }
}
