package com.example.api.order

import com.example.order.domain.Order
import com.example.order.domain.OrderStatus
import com.example.order.domain.PaymentMethod
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.NotNull
import java.time.LocalDateTime

data class PlaceOrderRequest(
    @field:NotEmpty val cartItems: List<CartItemRequest>,
    val couponCode: String?,
    val usePoint: Int = 0,
    @field:NotNull val paymentMethod: PaymentMethod,
    @field:NotNull val deliveryAddress: String,
) {
    data class CartItemRequest(@field:NotNull val productId: Long, val quantity: Int)
}

data class OrderResponse(
    val id: Long,
    val totalPrice: Int,
    val discountAmount: Int,
    val usedPoint: Int,
    val finalPrice: Int,
    val paymentMethod: PaymentMethod,
    val status: OrderStatus,
    val orderedAt: LocalDateTime,
) {
    companion object {
        fun from(order: Order) = OrderResponse(
            order.id!!, order.totalPrice, order.discountAmount, order.usedPoint,
            order.finalPrice, order.paymentMethod, order.status, order.orderedAt,
        )
    }
}
