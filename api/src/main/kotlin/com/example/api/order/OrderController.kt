package com.example.api.order

import com.example.api.auth.AuthUser
import com.example.order.application.OrderService
import com.example.order.domain.OrderRepository
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/orders")
class OrderController(
    private val orderService: OrderService,
) {


    @PostMapping
    fun placeOrder(
        @AuthenticationPrincipal authUser: AuthUser,  // JWT 필터가 SecurityContext에 주입한 주체
        @Valid @RequestBody request: PlaceOrderRequest,
    ): ResponseEntity<OrderResponse> {
        val cartItems = request.cartItems.map { OrderService.CartItem(it.productId, it.quantity) }
        val order = orderService.placeOrder(
            authUser.userId, cartItems, request.couponCode, request.usePoint,
            request.paymentMethod, request.deliveryAddress,
        )
        return ResponseEntity.ok(OrderResponse.from(order))
    }

    @GetMapping("/me")
    fun getMyOrders(@AuthenticationPrincipal authUser: AuthUser): ResponseEntity<List<OrderResponse>> {
        val orders = orderService.getOrdersByUser(authUser.userId)
        return ResponseEntity.ok(orders.map { OrderResponse.from(it) })
    }

    @DeleteMapping("/{orderId}")
    fun cancelOrder(
        @AuthenticationPrincipal authUser: AuthUser,
        @PathVariable orderId: Long,
    ): ResponseEntity<Void> {
        // 관리자 여부는 서비스에서 DB 조회로 판단 (토큰에 role을 담는 방식도 가능)
        orderService.cancelOrder(orderId, authUser.userId, isAdmin = false)
        return ResponseEntity.noContent().build()
    }
}
