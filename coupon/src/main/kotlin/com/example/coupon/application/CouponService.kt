package com.example.coupon.application

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import com.example.coupon.domain.CouponRepository
import org.springframework.stereotype.Service

// CQS 패턴을 적용하기에는 Command만 1개라 분리하면 오히려 과설계
@Service
class CouponService(private val couponRepository: CouponRepository) {

    fun useCoupon(couponCode: String, userId: Long, originalPrice: Int): Int {
        val coupon = couponRepository.findByCode(couponCode)
            ?: throw BusinessException(ErrorCode.COUPON_NOT_FOUND)

        val (usedCoupon, discount) = coupon.use(userId, originalPrice)
        couponRepository.save(usedCoupon)
        return discount
    }
}
