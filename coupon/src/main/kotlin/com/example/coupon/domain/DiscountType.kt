package com.example.coupon.domain

enum class DiscountType {
    PERCENT {
        override fun calculate(originalPrice: Int, value: Int) = originalPrice * value / 100
    },
    FIXED_AMOUNT {
        override fun calculate(originalPrice: Int, value: Int) = value
    };

    abstract fun calculate(originalPrice: Int, value: Int): Int
}
