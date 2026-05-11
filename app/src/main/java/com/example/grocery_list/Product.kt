package com.example.grocery_list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

// Esta clase representa cada producto de la lista
class Product(
    val name: String,
    val quantity: Int,
    val price: Double,
    initialChecked: Boolean = false
) {
    // Usamos mutableStateOf para que Compose sepa cuando cambias el checkbox
    var isChecked by mutableStateOf(initialChecked)
}