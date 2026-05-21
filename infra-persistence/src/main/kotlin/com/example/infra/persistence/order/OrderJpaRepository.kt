package com.example.infra.persistence.order

import com.example.order.domain.OrderStatus
import org.springframework.data.jpa.repository.JpaRepository

interface OrderJpaRepository : JpaRepository<OrderJpaEntity, Long> {
    fun findByUserId(userId: Long): List<OrderJpaEntity>
    fun existsByUserIdAndStatusIn(userId: Long, statuses: List<OrderStatus>): Boolean
}
