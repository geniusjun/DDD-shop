package com.example.product.domain

enum class ProductStatus {
    ON_SALE, SOLD_OUT, DELETED;

    fun isPurchasable() = this == ON_SALE
}
