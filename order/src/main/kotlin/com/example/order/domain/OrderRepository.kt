package com.example.order.domain

interface OrderRepository {
    fun save(order: Order): Order
    fun findById(id: Long): Order?
    fun findByUserId(userId: Long): List<Order>
    fun existsPendingByUserId(userId: Long): Boolean
}
