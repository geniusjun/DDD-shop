package com.example.infra.persistence.order

import com.example.order.domain.Order
import com.example.order.domain.OrderStatus
import com.example.order.domain.PaymentMethod
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
class OrderJpaEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val userId: Long,
    val totalPrice: Int,
    val discountAmount: Int,
    val usedPoint: Int,
    val finalPrice: Int,

    @Enumerated(EnumType.STRING)
    val paymentMethod: PaymentMethod,

    val deliveryAddress: String,

    @Enumerated(EnumType.STRING)
    val status: OrderStatus,

    val orderedAt: LocalDateTime,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.ALL], orphanRemoval = true)
    val items: MutableList<OrderItemJpaEntity> = mutableListOf(),
) {
    fun toDomain() = Order.reconstitute(
        id!!, userId, items.map { it.toDomain() },
        totalPrice, discountAmount, usedPoint, finalPrice,
        paymentMethod, deliveryAddress, status, orderedAt,
    )

    companion object {
        fun from(order: Order): OrderJpaEntity {
            val entity = OrderJpaEntity(
                id = order.id,
                userId = order.userId,
                totalPrice = order.totalPrice,
                discountAmount = order.discountAmount,
                usedPoint = order.usedPoint,
                finalPrice = order.finalPrice,
                paymentMethod = order.paymentMethod,
                deliveryAddress = order.deliveryAddress,
                status = order.status,
                orderedAt = order.orderedAt,
            )
            order.items.map { OrderItemJpaEntity.from(it).also { item -> item.order = entity } }
                .also { entity.items.addAll(it) }
            return entity
        }
    }
}
