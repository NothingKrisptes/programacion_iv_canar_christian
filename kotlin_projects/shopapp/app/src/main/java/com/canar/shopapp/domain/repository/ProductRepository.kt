// domain/repository/ProductRepository.kt
package com.canar.shopapp.domain.repository
import com.canar.shopapp.data.remote.dto.PaginatedDto
import com.canar.shopapp.data.remote.dto.ProductStatsDto
import com.canar.shopapp.data.remote.dto.RestockResponseDto
import com.canar.shopapp.domain.model.*

interface ProductRepository {
    suspend fun getProducts(filters: ProductFilters): Result<Pair<List<Product>, Int>>
    suspend fun getProduct(id: Int): Result<Product>
    suspend fun createProduct(payload: ProductPayload): Result<Product>
    suspend fun updateProduct(id: Int, payload: ProductPayload): Result<Product>
    suspend fun deleteProduct(id: Int): Result<Unit>
    suspend fun restock(id: Int, quantity: Int): Result<Int>
    suspend fun getStats(): Result<Map<String, Any>>
}