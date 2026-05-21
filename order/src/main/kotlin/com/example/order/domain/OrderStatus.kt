package com.example.order.domain

enum class OrderStatus {
    PENDING, PAID, SHIPPED, DELIVERED, CANCELLED;

    fun isCancellable() = this == PENDING || this == PAID
}
