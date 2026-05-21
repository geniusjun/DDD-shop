package com.example.user.domain

// [Step 3 - DIP] 암호화 인터페이스가 도메인에 있다
// 도메인은 BCrypt가 무엇인지 모른다 — infra 모듈이 구현체를 제공한다
// DB처럼 PG사를 교체해도 이 인터페이스는 바뀌지 않는다
interface PasswordEncoder {
    fun encode(rawPassword: String): String
    fun matches(rawPassword: String, encodedPassword: String): Boolean
}
