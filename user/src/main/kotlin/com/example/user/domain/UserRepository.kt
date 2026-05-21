package com.example.user.domain

// [Step 3 - DIP] Repository 인터페이스가 도메인 모듈에 있다
// 구현체(JPA)는 infra 모듈에 있다 — 도메인이 인프라를 모른다
// MySQL → MongoDB로 바꿔도 이 인터페이스는 바뀌지 않는다
 interface UserRepository {
    fun save(user: User): User
    fun findById(id: Long): User?
    fun findByEmail(email: String): User?
    fun existsByEmail(email: String): Boolean
    fun findAll(): List<User>
}
