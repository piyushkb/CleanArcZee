package com.piyush.data.repository

import ApiService
import com.piyush.data.local.ProductDao
import com.piyush.data.local.ProductEntity
import com.piyush.domain.model.Product
import com.piyush.domain.repository.ProductRepository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map


class ProductRepositoryImpl(
    private val dao: ProductDao,
    private val api: ApiService
) : ProductRepository {

    override fun getProducts(): Flow<List<Product>> = flow {
        // First read from DB
        val localData = dao.getProductsOnce()
        if (localData.isEmpty()) {
            // If DB is empty, fetch from API
            val apiProducts = api.getProducts()
            dao.insertProducts(apiProducts.map { ProductEntity(it.id, it.title, it.image) })
        }
        // Now emit DB as Flow
        emitAll(
            dao.getProducts().map { entities ->
                entities.map { Product(it.id, it.title, it.image) }
            }
        )
    }

    override suspend fun refreshProducts() {
        val apiProducts = api.getProducts()
        dao.clearProducts()
        dao.insertProducts(apiProducts.map { ProductEntity(it.id, it.title, it.image) })
    }
}
