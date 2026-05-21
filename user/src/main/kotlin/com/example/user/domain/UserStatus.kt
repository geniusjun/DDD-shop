package com.example.user.domain

// bad example의 String "ACTIVE" / "BANNED" 를 대체
// 잘못된 상태값은 컴파일 단계에서 차단된다
enum class UserStatus {
    ACTIVE, BANNED, WITHDRAWN;

    fun isUsable() = this == ACTIVE
}
