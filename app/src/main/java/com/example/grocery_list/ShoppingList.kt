package com.example.grocery_list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class ShoppingList(
    val id: String = java.util.UUID.randomUUID().toString(),
    initialTitle: String = ""
) {
    // El título de la lista (ej. "Lista de Compra", "Comprar Leche")
    var title by mutableStateOf(initialTitle)

    // La colección de productos que pertenecen a esta lista
    val products = mutableStateListOf<Product>()

    // Calcula el gran total sumando el 'totalPrice' de cada producto
    val grandTotal: Double
        get() = products.sumOf { it.totalPrice }
}