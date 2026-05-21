package com.example.infra.persistence.product

import com.example.product.domain.Category
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ProductJpaRepository : JpaRepository<ProductJpaEntity, Long> {
    @Query("SELECT p FROM ProductJpaEntity p WHERE (:keyword IS NULL OR p.name LIKE %:keyword%) AND (:category IS NULL OR p.category = :category)")
    fun findByKeywordAndCategory(keyword: String?, category: Category?): List<ProductJpaEntity>
}
