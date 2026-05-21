package com.example.product.application

import com.example.common.exception.BusinessException
import com.example.common.exception.ErrorCode
import com.example.product.domain.Category
import com.example.product.domain.Product
import com.example.product.domain.ProductRepository
import org.springframework.stereotype.Service

// CQS 패턴을 적용한다면 **Service 형태가 아니라 **Updater / **Fetcher 처럼 나뉘어 질 수 있다.
@Service
class ProductService(private val productRepository: ProductRepository) {

    fun register(sellerId: Long, name: String, price: Int, stock: Int, category: Category, thumbnailUrl: String?): Product {
        require(price > 0) { "가격은 0보다 커야 합니다" }
        require(stock >= 0) { "재고는 0 이상이어야 합니다" }
        return productRepository.save(Product.create(sellerId, name, price, stock, category, thumbnailUrl))
    }

    fun getProduct(productId: Long): Product =
        productRepository.findById(productId) ?: throw BusinessException(ErrorCode.PRODUCT_NOT_FOUND)

    fun save(product: Product): Product = productRepository.save(product)

    fun search(keyword: String?, category: Category?): List<Product> =
        productRepository.findByKeyword(keyword, category)
}
