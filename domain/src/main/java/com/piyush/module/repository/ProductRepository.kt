package com.piyush.domain.repository

import com.piyush.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getProducts(): Flow<List<Product>>
    suspend fun refreshProducts()
}