package com.example.api.auth

// SecurityContext에 저장되는 인증 주체
// Controller에서 @AuthenticationPrincipal AuthUser authUser 로 주입받는다
data class AuthUser(val userId: Long)
