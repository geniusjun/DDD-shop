package com.example.order.domain

// 주문 시점 스냅샷 — 이후 상품 정보가 바뀌어도 주문 내역은 변하지 않는다
data class OrderItem(
    val productId: Long,
    val productName: String,
    val unitPrice: Int,
    val quantity: Int,
) {
    val subtotal: Int get() = unitPrice * quantity
}
