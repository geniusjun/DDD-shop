package com.example.infra.notification

import com.example.order.domain.NotificationPort
import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.stereotype.Component

// NotificationPort(도메인 인터페이스) 구현체
// JavaMailSender는 infra 모듈에서만 안다
// bad example: OrderService가 JavaMailSender를 직접 갖고 있었다
@Component
class EmailNotificationAdapter(private val mailSender: JavaMailSender) : NotificationPort {

    override fun sendOrderConfirmation(to: String, orderId: Long, finalPrice: Int) {
        mailSender.send(SimpleMailMessage().apply {
            setTo(to)
            subject = "[주문 완료] 주문번호 $orderId"
            text = "주문이 완료되었습니다. 결제 금액: ${finalPrice}원"
        })
    }

    override fun sendOrderCancellation(to: String, orderId: Long) {
        mailSender.send(SimpleMailMessage().apply {
            setTo(to)
            subject = "[주문 취소] 주문번호 $orderId"
            text = "주문이 취소되었습니다."
        })
    }
}
