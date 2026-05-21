package com.example.order.domain

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import java.time.LocalDateTime

class Order private constructor(
    val id: Long?,
    val userId: Long,
    val items: List<OrderItem>,
    val totalPrice: Int,
    val discountAmount: Int,
    val usedPoint: Int,
    val finalPrice: Int,
    val paymentMethod: PaymentMethod,
    val deliveryAddress: String,
    val status: OrderStatus,
    val orderedAt: LocalDateTime,
) {
    fun cancel(): Order {
        if (!status.isCancellable()) throw BusinessException(ErrorCode.ORDER_CANCEL_FORBIDDEN)
        return copy(status = OrderStatus.CANCELLED)
    }

    fun isOwnedBy(userId: Long) = this.userId == userId

    private fun copy(status: OrderStatus = this.status) =
        Order(id, userId, items, totalPrice, discountAmount, usedPoint, finalPrice, paymentMethod, deliveryAddress, status, orderedAt)

    companion object {
        fun create(
            userId: Long, items: List<OrderItem>,
            discountAmount: Int, usedPoint: Int,
            paymentMethod: PaymentMethod, deliveryAddress: String,
        ): Order {
            val total = items.sumOf { it.subtotal }
            val finalPrice = maxOf(0, total - discountAmount - usedPoint)
            return Order(null, userId, items, total, discountAmount, usedPoint, finalPrice, paymentMethod, deliveryAddress, OrderStatus.PENDING, LocalDateTime.now())
        }

        fun reconstitute(
            id: Long, userId: Long, items: List<OrderItem>,
            totalPrice: Int, discountAmount: Int, usedPoint: Int, finalPrice: Int,
            paymentMethod: PaymentMethod, deliveryAddress: String,
            status: OrderStatus, orderedAt: LocalDateTime,
        ) = Order(id, userId, items, totalPrice, discountAmount, usedPoint, finalPrice, paymentMethod, deliveryAddress, status, orderedAt)
    }
}
