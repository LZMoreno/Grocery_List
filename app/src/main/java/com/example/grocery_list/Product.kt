package com.example.grocery_list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class Product(
    val id: String = java.util.UUID.randomUUID().toString(), // Un ID único para poder editar/borrar
    var name: String,
    var quantity: Int,
    var unitPrice: Double,
    initialChecked: Boolean = false
) {
    var isChecked by mutableStateOf(initialChecked)

    // Esta es tu regla: El precio total se calcula automáticamente
    val totalPrice: Double
        get() = quantity * unitPrice
}