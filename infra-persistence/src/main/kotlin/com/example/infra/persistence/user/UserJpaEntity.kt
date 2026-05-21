package com.example.infra.persistence.user

import com.example.user.domain.User
import com.example.user.domain.UserRole
import com.example.user.domain.UserStatus
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "users")
class UserJpaEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(unique = true, nullable = false)
    val email: String,

    val encodedPassword: String,
    val name: String,
    val phone: String?,
    val address: String?,
    val point: Int,

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    val roles: Set<UserRole>,

    @Enumerated(EnumType.STRING)
    val status: UserStatus,

    val createdAt: LocalDateTime,
) {
    fun toDomain(): User = User.reconstitute(id!!, email, encodedPassword, name, phone, address, point, roles, status, createdAt)

    companion object {
        fun from(user: User) = UserJpaEntity(
            id = user.id,
            email = user.email,
            encodedPassword = user.encodedPassword,
            name = user.name,
            phone = user.phone,
            address = user.address,
            point = user.point,
            roles = user.roles,
            status = user.status,
            createdAt = user.createdAt,
        )
    }
}
