package com.example.infra.persistence.order

import com.example.order.domain.OrderItem
import jakarta.persistence.*

@Entity
@Table(name = "order_items")
class OrderItemJpaEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    var order: OrderJpaEntity? = null,

    val productId: Long,
    val productName: String,
    val unitPrice: Int,
    val quantity: Int,
) {
    fun toDomain() = OrderItem(productId, productName, unitPrice, quantity)

    companion object {
        fun from(item: OrderItem) = OrderItemJpaEntity(
            productId = item.productId,
            productName = item.productName,
            unitPrice = item.unitPrice,
            quantity = item.quantity,
        )
    }
}
