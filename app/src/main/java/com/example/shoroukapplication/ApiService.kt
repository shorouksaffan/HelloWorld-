package com.example.shoroukapplication

import retrofit2.http.GET

interface ApiService {
    @GET("itemsfeed.php")
    suspend fun getProducts(): List<Product>
}
