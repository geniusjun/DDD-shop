package com.example.api.product

import com.example.api.auth.AuthUser
import com.example.product.application.ProductService
import com.example.product.domain.Category
import com.example.user.application.UserService
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/products")
class ProductController(private val productService: ProductService, private val userService: UserService) {

    @PostMapping
    fun register(
        @AuthenticationPrincipal authUser: AuthUser,
        @Valid @RequestBody request: RegisterProductRequest,
    ): ResponseEntity<ProductResponse> {
        val product = productService.register(
            sellerId = authUser.userId,
            name = request.name,
            price = request.price,
            stock = request.stock,
            category = request.category,
            thumbnailUrl = request.thumbnailUrl,
        )
        return ResponseEntity.ok(ProductResponse.from(product))
    }

    @GetMapping("/{id}")
    fun getProduct(@PathVariable id: Long): ResponseEntity<ProductResponse> {
        val product = productService.getProduct(id)
        return ResponseEntity.ok(ProductResponse.from(product))
    }

    @GetMapping
    fun getByCategory(@RequestParam(required = false) category: Category?): ResponseEntity<List<ProductResponse>> {
        val products = productService.search(keyword = null, category = category)
        return ResponseEntity.ok(products.map { ProductResponse.from(it) })
    }
}
