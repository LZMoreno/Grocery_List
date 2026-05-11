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
fun AddListScreen(onBack: () -> Unit) {
    val primaryBrown = Color(0xFF4A3A3A) // El café de tu diseño
    val lightCream = Color(0xFFFDF5E6)   // El fondo crema

    // ESTADOS PRINCIPALES: Para guardar lo que el usuario escribe
    var listName by remember { mutableStateOf("") }
    val products = remember {
        mutableStateListOf(
            // ¡AQUÍ ESTÁ LA CORRECCIÓN! Ahora especificamos name, quantity y unitPrice
            Product(name = "Galón de Leche", quantity = 1, unitPrice = 45.0),
            Product(name = "Chococrispies", quantity = 2, unitPrice = 85.0),
            Product(name = "Sopa de coditos Morena", quantity = 1, unitPrice = 7.0)
        )
    }

    // NUEVOS ESTADOS: Para la ventana emergente de agregar producto (Temporal)
    var showDialog by remember { mutableStateOf(false) }
    var newProductName by remember { mutableStateOf("") }
    var newProductQty by remember { mutableStateOf("1") }
    var newProductPrice by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightCream)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // TARJETA CAFÉ PRINCIPAL
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f) // Ocupa el espacio disponible
                .padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = primaryBrown),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // TÍTULO EDITABLE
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

                // LISTA DE PRODUCTOS (Encabezados)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("cant. Nombre", color = Color.White, fontSize = 12.sp)
                    Text("Costo", color = Color.White, fontSize = 12.sp)
                }

                // CUERPO DE LA LISTA
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(products) { product ->
                        ProductRow(product)
                    }
                }

                Divider(color = Color.White, thickness = 2.dp, modifier = Modifier.padding(vertical = 8.dp))

                // TOTAL
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Total:", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    // ¡CORRECCIÓN! Sumamos el totalPrice
                    val total = products.sumOf { it.totalPrice }
                    Text("$${total.toInt()}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // BOTONES INFERIORES
        Button(
            onClick = { showDialog = true },
            modifier = Modifier.fillMaxWidth().height(50.dp).padding(bottom = 8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = primaryBrown),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text("Agregar producto", fontWeight = FontWeight.Bold)
        }

        Button(
            onClick = { onBack() }, // Regresa a la Home
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = primaryBrown),
            shape = RoundedCornerShape(25.dp)
        ) {
            Text("Crear lista", fontWeight = FontWeight.Bold)
        }
    }

    // VENTANA EMERGENTE PARA AGREGAR PRODUCTO (Temporal mientras conectamos la nueva)
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Nuevo Producto") },
            text = {
                Column {
                    OutlinedTextField(
                        value = newProductName,
                        onValueChange = { newProductName = it },
                        label = { Text("Nombre del producto") },
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        OutlinedTextField(
                            value = newProductQty,
                            onValueChange = { newProductQty = it },
                            label = { Text("Cant.") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        OutlinedTextField(
                            value = newProductPrice,
                            onValueChange = { newProductPrice = it },
                            label = { Text("Precio ($)") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (newProductName.isNotBlank()) {
                            val price = newProductPrice.toDoubleOrNull() ?: 0.0
                            val qty = newProductQty.toIntOrNull() ?: 1

                            // ¡CORRECCIÓN! Usamos name=, quantity=, unitPrice=
                            products.add(Product(name = newProductName, quantity = qty, unitPrice = price))

                            newProductName = ""
                            newProductPrice = ""
                            newProductQty = "1"
                            showDialog = false
                        }
                    }
                ) {
                    Text("Agregar", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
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
        // ¡CORRECCIÓN! Mostramos el totalPrice en lugar del unitPrice
        Text("$${product.totalPrice.toInt()}", color = Color.White)
    }
}