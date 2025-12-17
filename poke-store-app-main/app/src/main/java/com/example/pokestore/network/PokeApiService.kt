package com.example.pokestore.network

import com.example.pokestore.model.AuthResponse
import com.example.pokestore.model.LoginRequest
import com.example.pokestore.model.Product
import com.example.pokestore.model.RegisterRequest
import retrofit2.Response
import retrofit2.http.*

interface PokeApiService {
    @GET("api/products")
    suspend fun getProducts(): Response<List<Product>>

    @POST("api/products")
    suspend fun addProduct(@Body product: Product): Response<Product>

    @PUT("api/products/{id}")
    suspend fun updateProduct(@Path("id") id: String, @Body product: Product): Response<Product>

    @DELETE("api/products/{id}")
    suspend fun deleteProduct(@Path("id") id: String): Response<Unit>

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<AuthResponse>
}