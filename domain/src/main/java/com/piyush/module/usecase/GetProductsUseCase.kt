package com.piyush.domain.usecase
import com.piyush.domain.model.Product
import com.piyush.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class GetProductsUseCase(private val repo: ProductRepository) {
    operator fun invoke(): Flow<List<Product>> = repo.getProducts()
}