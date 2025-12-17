package com.example.pokestore.repository

import com.example.pokestore.model.Product
import com.example.pokestore.network.RetrofitClient

class ProductRepository {
    private val api = RetrofitClient.instance

    suspend fun getProducts(): List<Product> {
        try {
            val response = api.getProducts()
            if (response.isSuccessful) {
                return response.body() ?: emptyList()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return emptyList()
    }

    suspend fun addProduct(product: Product): Boolean {
        return try {
            val response = api.addProduct(product)
            response.isSuccessful
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun updateProduct(product: Product): Boolean {
        return try {
            val response = api.updateProduct(product.id, product)
            response.isSuccessful
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun deleteProduct(id: String): Boolean {
        return try {
            val response = api.deleteProduct(id)
            response.isSuccessful
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
