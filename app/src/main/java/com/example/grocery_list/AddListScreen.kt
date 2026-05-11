package com.example.grocery_list

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddListScreen(onBack: () -> Unit, onListCreated: (ShoppingList) -> Unit) {
    // --- PALETA DE COLORES ---
    val primaryBrown = Color(0xFF4A3A3A)
    val lightCream = Color(0xFFFDF5E6)
    val accentBeige = Color(0xFFD7CCC8)

    // ESTADOS
    var listName by remember { mutableStateOf("") }
    val products = remember { mutableStateListOf<Product>() }
    var showAddProductScreen by remember { mutableStateOf(false) }

    // NAVEGACIÓN INTERNA
    if (showAddProductScreen) {
        AddProductScreen(
            onProductAdded = { nuevoProducto ->
                products.add(nuevoProducto)
                showAddProductScreen = false
            }
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(lightCream)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // ESPACIO SUPERIOR (Simula barra de estado)
            Spacer(modifier = Modifier.height(8.dp))

            // TARJETA CAFÉ PRINCIPAL (Diseño Imagen 3 mejorado)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = primaryBrown),
                shape = RoundedCornerShape(24.dp) // Bordes más circulares
            ) {
                Column(modifier = Modifier.padding(20.dp)) {

                    // TÍTULO DE LA LISTA EDITABLE
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextField(
                            value = listName,
                            onValueChange = { listName = it },
                            placeholder = {
                                Text("Nombre de la lista...", color = Color.White.copy(alpha = 0.5f), fontSize = 22.sp)
                            },
                            modifier = Modifier.weight(1f),
                            textStyle = TextStyle(
                                color = Color.White,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,
                                cursorColor = Color.White,
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent
                            ),
                            singleLine = true
                        )
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = null,
                            tint = accentBeige,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Divider(
                        color = Color.White.copy(alpha = 0.3f),
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    // ENCABEZADOS
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "CANT.   NOMBRE",
                            color = accentBeige,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.sp
                        )
                        Text(
                            "COSTO",
                            color = accentBeige,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 1.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // LISTADO DE PRODUCTOS
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(products) { product ->
                            // Reutilizamos el estilo de fila visualmente atractivo
                            SimplifiedProductRow(product)
                        }
                    }

                    Divider(
                        color = Color.White.copy(alpha = 0.3f),
                        thickness = 1.dp,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    // TOTAL INFERIOR
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Total:",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Light
                        )
                        val total = products.sumOf { it.totalPrice }
                        Text(
                            "$${total.toInt()}",
                            color = Color.White,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }

            // BOTONES DE ACCIÓN (Estilo Píldora)
            Button(
                onClick = { showAddProductScreen = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .border(1.dp, primaryBrown, RoundedCornerShape(28.dp)),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = primaryBrown
                ),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text("Agregar producto", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    val nuevaLista = ShoppingList(initialTitle = listName)
                    nuevaLista.products.addAll(products)
                    onListCreated(nuevaLista)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryBrown),
                shape = RoundedCornerShape(28.dp)
            ) {
                Text("Crear lista", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

// Fila simplificada para la fase de creación (sin checkbox todavía)
@Composable
fun SimplifiedProductRow(product: Product) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Círculo pequeño decorativo en lugar de checkbox
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = "${product.quantity}",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = product.name,
            color = Color.White,
            modifier = Modifier.weight(1f),
            fontSize = 16.sp
        )

        Text(
            text = "$${product.totalPrice.toInt()}",
            color = Color.White,
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp
        )
    }
}