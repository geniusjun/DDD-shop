package com.example.product.domain

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode

class Product private constructor(
    val id: Long?,
    val sellerId: Long,
    val name: String,
    val price: Int,
    val stock: Int,
    val category: Category,
    val thumbnailUrl: String?,
    val status: ProductStatus,
) {
    // 재고 감소 정책이 Product 안에 있다
    // bad example: OrderService가 stock-- 를 직접 했었다
    fun decreaseStock(quantity: Int): Product {
        if (!status.isPurchasable()) throw BusinessException(ErrorCode.PRODUCT_UNAVAILABLE)
        if (stock < quantity) throw BusinessException(ErrorCode.OUT_OF_STOCK)
        val newStock = stock - quantity
        return copy(
            stock = newStock,
            status = if (newStock == 0) ProductStatus.SOLD_OUT else status,
        )
    }

    fun increaseStock(quantity: Int): Product {
        val newStock = stock + quantity
        return copy(
            stock = newStock,
            status = if (status == ProductStatus.SOLD_OUT && newStock > 0) ProductStatus.ON_SALE else status,
        )
    }

    private fun copy(stock: Int = this.stock, status: ProductStatus = this.status) =
        Product(id, sellerId, name, price, stock, category, thumbnailUrl, status)

    companion object {
        fun create(sellerId: Long, name: String, price: Int, stock: Int, category: Category, thumbnailUrl: String?) =
            Product(null, sellerId, name, price, stock, category, thumbnailUrl, ProductStatus.ON_SALE)

        fun reconstitute(id: Long, sellerId: Long, name: String, price: Int, stock: Int, category: Category, thumbnailUrl: String?, status: ProductStatus) =
            Product(id, sellerId, name, price, stock, category, thumbnailUrl, status)
    }
}
