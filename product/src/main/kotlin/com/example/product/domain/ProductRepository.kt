package com.example.product.domain

interface ProductRepository {
    fun save(product: Product): Product
    fun findById(id: Long): Product?
    fun findByKeyword(keyword: String?, category: Category?): List<Product>
}
