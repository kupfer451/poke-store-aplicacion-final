package com.example.pokestore.repository

import com.example.pokestore.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object CartRepository {
    private val _items = MutableStateFlow<List<Product>>(emptyList())
    val items: StateFlow<List<Product>> = _items.asStateFlow()

    fun add(product: Product) {
        _items.update { it + product }
    }

    fun remove(product: Product) {
        _items.update { it - product }
    }

    fun clear() {
        _items.value = emptyList()
    }

    fun getTotal(): Double {
        return _items.value.sumOf { it.price }
    }
}
