package com.example.order.domain

// [Step 3 - DIP] 이메일/SMS/알림톡 등 발송 방식을 도메인이 알 필요 없다
// bad example: OrderService가 JavaMailSender를 직접 갖고 있었다
// infra 모듈이 이 인터페이스를 구현한다
interface NotificationPort {
    fun sendOrderConfirmation(to: String, orderId: Long, finalPrice: Int)
    fun sendOrderCancellation(to: String, orderId: Long)
}
