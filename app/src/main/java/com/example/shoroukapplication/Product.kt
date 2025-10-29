package com.example.shoroukapplication

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class Product(
    @SerialName("itemName") val title: String,
    val category: String,
    val description: String,
    val sort: String,
    val price: String,
    val image: String
)