package com.example.infra.persistence.order

import com.example.order.domain.Order
import com.example.order.domain.OrderRepository
import com.example.order.domain.OrderStatus
import org.springframework.stereotype.Repository

@Repository
internal class OrderRepositoryAdapter(private val jpa: OrderJpaRepository) : OrderRepository {
    override fun save(order: Order) = jpa.save(OrderJpaEntity.from(order)).toDomain()
    override fun findById(id: Long) = jpa.findById(id).map { it.toDomain() }.orElse(null)
    override fun findByUserId(userId: Long) = jpa.findByUserId(userId).map { it.toDomain() }
    override fun existsPendingByUserId(userId: Long) =
        jpa.existsByUserIdAndStatusIn(userId, listOf(OrderStatus.PENDING, OrderStatus.PAID))
}