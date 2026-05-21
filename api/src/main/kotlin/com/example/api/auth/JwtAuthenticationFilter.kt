package com.example.api.auth

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter

// =====================================================================
// MSA 아키텍처에서는 이 필터가 필요 없다:
//   API Gateway가 JWT를 검증하고 X-User-Id 헤더를 내려줌
//   → 각 마이크로서비스는 헤더에서 userId를 직접 읽으면 된다
//   → 단, Gateway를 신뢰할 수 있는 내부 네트워크 환경인지 검증 필요
//
// 모놀리식 / BFF 패턴에서는 이 필터처럼 직접 JWT를 검증한다
// =====================================================================
class JwtAuthenticationFilter(
    private val jwtTokenProvider: JwtTokenProvider,
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        chain: FilterChain,
    ) {
        val token = resolveToken(request)

        if (token != null && jwtTokenProvider.isValid(token)) {
            val userId = jwtTokenProvider.getUserId(token)
            val authUser = AuthUser(userId)

            // AuthUser를 principal로 설정 → Controller에서 @AuthenticationPrincipal로 수신
            val authentication = UsernamePasswordAuthenticationToken(
                authUser,
                null,
                listOf(SimpleGrantedAuthority("ROLE_USER")),
            )
            SecurityContextHolder.getContext().authentication = authentication
        }

        chain.doFilter(request, response)
    }

    // Authorization: Bearer <token> 헤더에서 토큰 추출
    private fun resolveToken(request: HttpServletRequest): String? {
        val bearer = request.getHeader("Authorization") ?: return null
        return if (bearer.startsWith("Bearer ")) bearer.removePrefix("Bearer ") else null
    }
}
