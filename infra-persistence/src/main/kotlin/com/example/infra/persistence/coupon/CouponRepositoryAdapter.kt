package com.example.infra.persistence.coupon

import com.example.coupon.domain.Coupon
import com.example.coupon.domain.CouponRepository
import org.springframework.stereotype.Repository

@Repository
internal class CouponRepositoryAdapter(private val jpa: CouponJpaRepository) : CouponRepository {
    override fun save(coupon: Coupon) = jpa.save(CouponJpaEntity.from(coupon)).toDomain()
    override fun findByCode(code: String) = jpa.findByCode(code)?.toDomain()
}
