package com.example.coupon.domain

interface CouponRepository {
    fun save(coupon: Coupon): Coupon
    fun findByCode(code: String): Coupon?
}
