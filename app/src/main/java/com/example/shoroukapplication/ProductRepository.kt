package com.example.shoroukapplication


import com.example.shoroukapplication.Product
import com.example.shoroukapplication.NetworkModule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductRepository {
    private val api = NetworkModule.apiService

    suspend fun fetchProducts(): Result<List<Product>> {
        return try {
            val products = withContext(Dispatchers.IO) {
                api.getProducts()
            }
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}