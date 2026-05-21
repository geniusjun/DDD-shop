package com.example.infra.persistence.coupon

import com.example.coupon.domain.Coupon
import com.example.coupon.domain.DiscountType
import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "coupons")
class CouponJpaEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val code: String,
    val ownerId: Long,
    @Enumerated(EnumType.STRING) val discountType: DiscountType,
    val discountValue: Int,
    val used: Boolean,
    val expiredAt: LocalDateTime,
    val usedAt: LocalDateTime?,
) {
    fun toDomain() = Coupon.reconstitute(id!!, code, ownerId, discountType, discountValue, used, expiredAt, usedAt)

    companion object {
        fun from(c: Coupon) = CouponJpaEntity(c.id, c.code, c.ownerId, c.discountType, c.discountValue, c.used, c.expiredAt, c.usedAt)
    }
}
