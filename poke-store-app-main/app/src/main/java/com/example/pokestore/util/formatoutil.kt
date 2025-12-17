package com.example.pokestore.util

import java.text.NumberFormat
import java.util.Locale

object formatoutil {
    fun formatPrice(price: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
        return format.format(price)
    }
}
