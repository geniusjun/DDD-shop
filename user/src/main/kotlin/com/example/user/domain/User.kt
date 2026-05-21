package com.example.user.domain

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import java.time.LocalDateTime

// [Step 2 - 도메인 찢기]
// JPA 어노테이션 없음 — 인프라를 모른다
// setter 없음 — 상태 변경은 반드시 도메인 메서드를 통해서만
// 비즈니스 규칙이 엔티티 안에 있어 어디서든 일관되게 동작한다
class User private constructor(
    val id: Long?,
    val email: String,
    val encodedPassword: String,
    val name: String,
    val phone: String?,
    val address: String?,
    val point: Int,
    val roles: Set<UserRole>,
    val status: UserStatus,
    val createdAt: LocalDateTime,
) {
    fun validateUsable() {
        if (status == UserStatus.BANNED) throw BusinessException(ErrorCode.USER_BANNED)
        if (status == UserStatus.WITHDRAWN) throw BusinessException(ErrorCode.USER_WITHDRAWN)
    }

    fun usePoint(amount: Int): User {
        if (amount > point) throw BusinessException(ErrorCode.INSUFFICIENT_POINT)
        if (amount in 1..999) throw BusinessException(ErrorCode.INSUFFICIENT_POINT)
        return copy(point = point - amount)
    }

    fun earnPoint(amount: Int): User = copy(point = point + amount)

    fun withdraw(): User = copy(status = UserStatus.WITHDRAWN)

    fun hasRole(role: UserRole) = roles.contains(role)

    // copy()는 내부에서만 사용 — 외부에서 임의 상태 변경 방지
    private fun copy(
        point: Int = this.point,
        status: UserStatus = this.status,
    ) = User(id, email, encodedPassword, name, phone, address, point, roles, status, createdAt)

    companion object {
        fun create(email: String, encodedPassword: String, name: String, phone: String?) =
            User(
                id = null,
                email = email,
                encodedPassword = encodedPassword,
                name = name,
                phone = phone,
                address = null,
                point = 0,
                roles = setOf(UserRole.CUSTOMER),
                status = UserStatus.ACTIVE,
                createdAt = LocalDateTime.now(),
            )

        // 영속성 계층에서 도메인 객체를 재구성할 때 사용
        fun reconstitute(
            id: Long, email: String, encodedPassword: String,
            name: String, phone: String?, address: String?,
            point: Int, roles: Set<UserRole>,
            status: UserStatus, createdAt: LocalDateTime,
        ) = User(id, email, encodedPassword, name, phone, address, point, roles, status, createdAt)
    }
}
