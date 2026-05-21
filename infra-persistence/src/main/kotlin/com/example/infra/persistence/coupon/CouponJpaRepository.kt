package com.example.infra.persistence.coupon

import org.springframework.data.jpa.repository.JpaRepository

interface CouponJpaRepository : JpaRepository<CouponJpaEntity, Long> {
    fun findByCode(code: String): CouponJpaEntity?
}
