package com.example.infra.persistence.product

import com.example.product.domain.Category
import com.example.product.domain.Product
import com.example.product.domain.ProductRepository
import org.springframework.stereotype.Repository

@Repository
internal class ProductRepositoryAdapter(private val jpa: ProductJpaRepository) : ProductRepository {
    override fun save(product: Product) = jpa.save(ProductJpaEntity.from(product)).toDomain()
    override fun findById(id: Long) = jpa.findById(id).map { it.toDomain() }.orElse(null)
    override fun findByKeyword(keyword: String?, category: Category?) =
        jpa.findByKeywordAndCategory(keyword, category).map { it.toDomain() }
}