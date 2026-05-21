package com.example.common.exception

import org.springframework.http.HttpStatus

enum class ErrorCode(val httpStatus: HttpStatus, val message: String) {
    // User
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다"),
    EMAIL_ALREADY_EXISTS(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다"),
    INVALID_PASSWORD(HttpStatus.UNAUTHORIZED, "이메일 또는 비밀번호가 올바르지 않습니다"),
    USER_BANNED(HttpStatus.FORBIDDEN, "정지된 계정입니다"),
    USER_WITHDRAWN(HttpStatus.GONE, "탈퇴한 계정입니다"),
    INSUFFICIENT_POINT(HttpStatus.BAD_REQUEST, "보유 포인트가 부족합니다"),
    PENDING_ORDER_EXISTS(HttpStatus.CONFLICT, "진행 중인 주문이 있어 탈퇴할 수 없습니다"),

    // Product
    PRODUCT_NOT_FOUND(HttpStatus.NOT_FOUND, "상품을 찾을 수 없습니다"),
    OUT_OF_STOCK(HttpStatus.CONFLICT, "재고가 부족합니다"),
    PRODUCT_UNAVAILABLE(HttpStatus.GONE, "판매 중단된 상품입니다"),

    // Order
    ORDER_NOT_FOUND(HttpStatus.NOT_FOUND, "주문을 찾을 수 없습니다"),
    ORDER_CANCEL_FORBIDDEN(HttpStatus.FORBIDDEN, "취소할 수 없는 주문 상태입니다"),
    UNAUTHORIZED_ORDER_ACCESS(HttpStatus.FORBIDDEN, "해당 주문에 접근 권한이 없습니다"),

    // Coupon
    COUPON_NOT_FOUND(HttpStatus.NOT_FOUND, "쿠폰을 찾을 수 없습니다"),
    COUPON_ALREADY_USED(HttpStatus.CONFLICT, "이미 사용된 쿠폰입니다"),
    COUPON_EXPIRED(HttpStatus.GONE, "만료된 쿠폰입니다"),
    COUPON_NOT_OWNED(HttpStatus.FORBIDDEN, "본인 소유의 쿠폰이 아닙니다"),
}
