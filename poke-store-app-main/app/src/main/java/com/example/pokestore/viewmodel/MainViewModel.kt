package com.example.pokestore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokestore.model.Product
import com.example.pokestore.model.UserData
import com.example.pokestore.model.Role
import com.example.pokestore.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {
    private val repository = ProductRepository()

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    private val _currentUser = MutableStateFlow<UserData?>(null)
    val currentUser: StateFlow<UserData?> = _currentUser

    // Cart management
    private val _cartItems = MutableStateFlow<List<Product>>(emptyList())
    val cartItems: StateFlow<List<Product>> = _cartItems

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            _products.value = repository.getProducts()
        }
    }

    fun addProduct(product: Product) {
        viewModelScope.launch {
            if (repository.addProduct(product)) {
                fetchProducts()
            }
        }
    }

    fun updateProduct(product: Product) {
        viewModelScope.launch {
            if (repository.updateProduct(product)) {
                fetchProducts()
            }
        }
    }

    fun deleteProduct(id: String) {
        viewModelScope.launch {
            if (repository.deleteProduct(id)) {
                fetchProducts()
            }
        }
    }

    fun addToCart(product: Product) {
        val currentCart = _cartItems.value.toMutableList()
        currentCart.add(product)
        _cartItems.value = currentCart
    }

    fun removeFromCart(product: Product) {
        val currentCart = _cartItems.value.toMutableList()
        currentCart.remove(product)
        _cartItems.value = currentCart
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }

    fun login(email: String) {
        // Mock login logic
        val role = when (email) {
            "ca.kupfer@duocuc.cl" -> Role.ADMIN
            "manager@poke.com" -> Role.MANAGER
            "support@poke.com" -> Role.SUPPORT
            else -> Role.USER
        }
        _currentUser.value = UserData(
            id = "1",
            username = email.split("@")[0],
            email = email,
            role = role
        )
    }

    fun logout() {
        _currentUser.value = null
    }
}
