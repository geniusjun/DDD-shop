package com.example.infra.persistence.user

import com.example.user.domain.User
import com.example.user.domain.UserRepository
import org.springframework.stereotype.Repository

@Repository
internal class UserRepositoryAdapter(
    private val jpa: UserJpaRepository,  // internal — 이 모듈 안에서만 접근
) : UserRepository {
    override fun save(user: User) = jpa.save(UserJpaEntity.from(user)).toDomain()
    override fun findById(id: Long) = jpa.findById(id).map { it.toDomain() }.orElse(null)
    override fun findByEmail(email: String) = jpa.findByEmail(email)?.toDomain()
    override fun existsByEmail(email: String) = jpa.existsByEmail(email)
    override fun findAll() = jpa.findAll().map { it.toDomain() }
}