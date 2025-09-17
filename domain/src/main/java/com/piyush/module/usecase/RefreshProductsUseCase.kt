package com.piyush.domain.usecase

import com.piyush.domain.repository.ProductRepository


class RefreshProductsUseCase(private val repo: ProductRepository) {
    suspend operator fun invoke() = repo.refreshProducts()
}
