package com.example.order.application

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import com.example.coupon.application.CouponService
import com.example.order.domain.NotificationPort
import com.example.order.domain.Order
import com.example.order.domain.OrderItem
import com.example.order.domain.OrderRepository
import com.example.order.domain.PaymentMethod
import com.example.product.application.ProductService
import com.example.user.application.UserService
import org.springframework.stereotype.Service

// [Step 2 - 도메인 찢기] OrderService는 오케스트레이션(흐름 조율)만 담당한다
// 각 처리(재고 감소, 포인트 차감, 쿠폰 계산)는 해당 도메인 메서드에 위임한다
//
// bad example에서 700줄이었던 이유:
// 재고/포인트/쿠폰/이메일 로직을 전부 이 클래스가 갖고 있었기 때문
// CQS 패턴을 적용하기에는 placeOrder/cancelOrder가 여러 도메인을 오케스트레이션하므로 분리보다 현 구조가 더 명확
@Service
class OrderService(
    private val orderRepository: OrderRepository,
    private val userService: UserService,
    private val productService: ProductService,
    private val couponService: CouponService,
    private val notificationPort: NotificationPort,  // DIP: 구현체(이메일)를 모른다
) {
    data class CartItem(val productId: Long, val quantity: Int)

    fun placeOrder(
        userId: Long, cartItems: List<CartItem>,
        couponCode: String?, usePoint: Int,
        paymentMethod: PaymentMethod, deliveryAddress: String,
    ): Order {
        // 1. 사용자 검증 — User 도메인 행위에 위임
        val user = userService.getUser(userId).also { it.validateUsable() }

        // 2. 재고 감소 + 주문 아이템 생성 — Product 도메인 행위에 위임
        val items = cartItems.map { cart ->
            val product = productService.getProduct(cart.productId)
            productService.save(product.decreaseStock(cart.quantity))
            OrderItem(product.id!!, product.name, product.price, cart.quantity)
        }

        val subtotal = items.sumOf { it.subtotal }

        // 3. 쿠폰 처리 — Coupon 도메인에 위임, 결과(할인금액)만 받음
        val discountAmount = couponCode?.let { couponService.useCoupon(it, userId, subtotal) } ?: 0

        // 4. 포인트 차감 — User 도메인 행위에 위임 (최소 1000점 정책은 User가 안다)
        userService.usePoint(userId, usePoint)

        // 5. 주문 생성 — Order 도메인이 최종 금액을 계산
        val order = orderRepository.save(Order.create(userId, items, discountAmount, usePoint, paymentMethod, deliveryAddress))

        // 6. 포인트 1% 적립
        userService.earnPoint(userId, (order.finalPrice * 0.01).toInt())

        // 7. 알림 발송 — NotificationPort 뒤의 infra에 위임 (DIP)
        notificationPort.sendOrderConfirmation(user.email, order.id!!, order.finalPrice)

        return order
    }

    fun getOrdersByUser(userId: Long): List<Order> = orderRepository.findByUserId(userId)

    fun hasPendingOrders(userId: Long): Boolean = orderRepository.existsPendingByUserId(userId)

    fun cancelOrder(orderId: Long, requestUserId: Long, isAdmin: Boolean) {
        val order = orderRepository.findById(orderId) ?: throw BusinessException(ErrorCode.ORDER_NOT_FOUND)
        if (!order.isOwnedBy(requestUserId) && !isAdmin) throw BusinessException(ErrorCode.UNAUTHORIZED_ORDER_ACCESS)

        // 재고 복구
        order.items.forEach { item ->
            val product = productService.getProduct(item.productId)
            productService.save(product.increaseStock(item.quantity))
        }

        // 포인트 환불
        userService.earnPoint(order.userId, order.usedPoint)

        val cancelled = orderRepository.save(order.cancel())
        val user = userService.getUser(cancelled.userId)
        notificationPort.sendOrderCancellation(user.email, orderId)
    }
}
