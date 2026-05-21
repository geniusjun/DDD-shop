package com.example.infra.persistence.product

import com.example.product.domain.Category
import com.example.product.domain.Product
import com.example.product.domain.ProductStatus
import jakarta.persistence.*

@Entity
@Table(name = "products")
class ProductJpaEntity(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val sellerId: Long,
    val name: String,
    val price: Int,
    val stock: Int,
    @Enumerated(EnumType.STRING) val category: Category,
    val thumbnailUrl: String?,
    @Enumerated(EnumType.STRING) val status: ProductStatus,
) {
    fun toDomain() = Product.reconstitute(id!!, sellerId, name, price, stock, category, thumbnailUrl, status)

    companion object {
        fun from(p: Product) = ProductJpaEntity(p.id, p.sellerId, p.name, p.price, p.stock, p.category, p.thumbnailUrl, p.status)
    }
}
