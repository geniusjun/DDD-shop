package com.example.infra.security

import com.example.user.domain.PasswordEncoder
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Component

// PasswordEncoder(도메인 인터페이스) BCrypt 구현체
// bad example: UserService가 평문 비밀번호를 직접 비교했다
@Component
class BCryptPasswordEncoderAdapter : PasswordEncoder {
    private val delegate = BCryptPasswordEncoder()
    override fun encode(rawPassword: String) = delegate.encode(rawPassword)
    override fun matches(rawPassword: String, encodedPassword: String) = delegate.matches(rawPassword, encodedPassword)
}
