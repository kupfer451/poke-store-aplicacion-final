package com.example.pokestore.model

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Product(
    val id: String,

    @SerializedName("product_name")
    val name: String,

    val price: Double,

    @SerializedName("image_url")
    val imageUrl: String?,

    val description: String,

    val category: String?
) : Serializable
