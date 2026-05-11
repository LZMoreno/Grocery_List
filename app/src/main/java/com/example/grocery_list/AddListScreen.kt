package com.example.grocery_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddListScreen(onBack: () -> Unit, onListCreated: (ShoppingList) -> Unit) {
    val primaryBrown = Color(0xFF4A3A3A)
    val lightCream = Color(0xFFFDF5E6)

    // ESTADOS: Tu lista ahora empieza vacía
    var listName by remember { mutableStateOf("") }
    val products = remember { mutableStateListOf<Product>() }

    // NUEVO CONTROLADOR: Decide qué pantalla mostrar dentro de esta vista
    var showAddProductScreen by remember { mutableStateOf(false) }

    // LÓGICA DE NAVEGACIÓN INTERNA
    if (showAddProductScreen) {
        // Mostramos la pantalla que creaste en el paso anterior
        AddProductScreen(
            onProductAdded = { nuevoProducto ->
                products.add(nuevoProducto) // Guardamos el producto con su matemática ya calculada
                showAddProductScreen = false // Cerramos la pantalla y volvemos a la lista
            }
        )
    } else {
        // Mostramos la interfaz normal de tu lista de compras
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(lightCream)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = primaryBrown),
                shape = RoundedCornerShape(20.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextField(
                            value = listName,
                            onValueChange = { listName = it },
                            placeholder = { Text("Nombre de la lista", color = Color.Gray) },
                            modifier = Modifier.weight(1f),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                cursorColor = Color.White,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            )
                        )
                        Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White)
                    }

                    Divider(color = Color.White, thickness = 2.dp, modifier = Modifier.padding(vertical = 8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("cant. Nombre", color = Color.White, fontSize = 12.sp)
                        Text("Costo", color = Color.White, fontSize = 12.sp)
                    }

                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(products) { product ->
                            ProductRow(product)
                        }
                    }

                    Divider(color = Color.White, thickness = 2.dp, modifier = Modifier.padding(vertical = 8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total:", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        val total = products.sumOf { it.totalPrice }
                        Text("$${total.toInt()}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Button(
                onClick = { showAddProductScreen = true }, // <-- AHORA ABRE LA NUEVA PANTALLA
                modifier = Modifier.fillMaxWidth().height(50.dp).padding(bottom = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = primaryBrown),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text("Agregar producto", fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = {
                    // Creamos un objeto ShoppingList con el nombre que escribiste
                    val nuevaLista = ShoppingList(initialTitle = listName)
                    // Le metemos todos los productos que agregaste
                    nuevaLista.products.addAll(products)
                    // La enviamos a la memoria principal
                    onListCreated(nuevaLista)
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryBrown),
                shape = RoundedCornerShape(25.dp)
            ) {
                Text("Crear lista", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun ProductRow(product: Product) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = product.isChecked,
            onCheckedChange = { product.isChecked = it },
            colors = CheckboxDefaults.colors(uncheckedColor = Color.White, checkedColor = Color.Green)
        )
        Text("${product.quantity}", color = Color.White, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Text(product.name, color = Color.White, modifier = Modifier.weight(1f))
        Text("$${product.totalPrice.toInt()}", color = Color.White)
    }
}