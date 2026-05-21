package com.example.api.product

import com.example.product.domain.Category
import com.example.product.domain.Product
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class RegisterProductRequest(
    @field:NotBlank val name: String,
    @field:Min(1) val price: Int,
    @field:Min(0) val stock: Int,
    @field:NotNull val category: Category,
    val thumbnailUrl: String?,
)

data class ProductResponse(
    val id: Long,
    val sellerId: Long,
    val name: String,
    val price: Int,
    val stock: Int,
    val category: Category,
    val thumbnailUrl: String?,
) {
    companion object {
        fun from(product: Product) = ProductResponse(
            product.id!!, product.sellerId, product.name, product.price,
            product.stock, product.category, product.thumbnailUrl,
        )
    }
}
