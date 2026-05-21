package com.example.application.user

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import com.example.order.application.OrderService
import com.example.user.application.UserService
import com.example.user.domain.User
import org.springframework.stereotype.Service

// [순환 참조 해결]
// bad example: UserService ↔ OrderService 가 서로를 참조해 @Lazy 땜빵
//
// 해결책: 두 도메인을 모두 아는 application 레이어가 오케스트레이션을 담당한다
//   UserService (user 모듈) — user 도메인만 처리
//   OrderService (order 모듈) — order 도메인만 처리
//   UserApplicationService (application 모듈) — 둘을 조율
//
// 이 구조에서 순환은 물리적으로 불가능하다:
//   user 모듈 build.gradle에 order가 없다 → import 자체가 컴파일 에러
@Service
class UserApplicationService(
    private val userService: UserService,
    private val orderService: OrderService,
) {
    fun register(email: String, password: String, name: String, phone: String?): User =
        userService.register(email, password, name, phone)

    fun login(email: String, password: String): User =
        userService.login(email, password)

    fun getUser(userId: Long): User = userService.getUser(userId)

    fun listUsers(): List<User> = userService.listUsers()

    fun withdraw(userId: Long) {
        if (orderService.hasPendingOrders(userId)) {
            throw BusinessException(ErrorCode.PENDING_ORDER_EXISTS)
        }
        userService.withdraw(userId)
    }
}
