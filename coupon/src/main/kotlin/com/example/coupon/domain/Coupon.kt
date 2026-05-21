package com.example.coupon.domain

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import java.time.LocalDateTime

class Coupon private constructor(
    val id: Long?,
    val code: String,
    val ownerId: Long,
    val discountType: DiscountType,
    val discountValue: Int,
    val used: Boolean,
    val expiredAt: LocalDateTime,
    val usedAt: LocalDateTime?,
) {
    // 쿠폰 사용: 검증 + 할인 계산 + 상태변경이 한 메서드에서 완결된다
    // bad example: OrderService가 이 모든 로직을 직접 갖고 있었다
    fun use(requestUserId: Long, originalPrice: Int): Pair<Coupon, Int> {
        if (used) throw BusinessException(ErrorCode.COUPON_ALREADY_USED)
        if (expiredAt.isBefore(LocalDateTime.now())) throw BusinessException(ErrorCode.COUPON_EXPIRED)
        if (ownerId != requestUserId) throw BusinessException(ErrorCode.COUPON_NOT_OWNED)

        val discount = discountType.calculate(originalPrice, discountValue)
        val usedCoupon = Coupon(id, code, ownerId, discountType, discountValue, true, expiredAt, LocalDateTime.now())
        return Pair(usedCoupon, discount)
    }

    companion object {
        fun reconstitute(id: Long, code: String, ownerId: Long, discountType: DiscountType, discountValue: Int, used: Boolean, expiredAt: LocalDateTime, usedAt: LocalDateTime?) =
            Coupon(id, code, ownerId, discountType, discountValue, used, expiredAt, usedAt)
    }
}
