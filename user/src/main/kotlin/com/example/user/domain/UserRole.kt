package com.example.user.domain

// bad example의 boolean isAdmin + boolean isSeller 를 대체
// 역할이 늘어도 필드가 추가되지 않는다
enum class UserRole {
    CUSTOMER, SELLER, ADMIN
}
