package com.example.grocery_list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddProductScreen(
    onProductAdded: (Product) -> Unit
) {
    val primaryBrown = Color(0xFF4A3A3A) // El café oscuro de tus cajas
    val lightCream = Color(0xFFFDF5E6)   // El fondo crema

    // Estados para guardar lo que el usuario ingresa
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf(0) }
    var unitPriceText by remember { mutableStateOf("") } // Guardamos como texto para evitar errores al teclear

    // Cálculos automáticos en tiempo real
    val unitPrice = unitPriceText.toDoubleOrNull() ?: 0.0 // Convierte a número, si está vacío vale 0.0
    val totalPrice = quantity * unitPrice

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightCream)
    ) {
        // Barra superior decorativa (Café oscuro)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .background(primaryBrown)
        )

        // Contenedor principal con márgenes
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // 1. NOMBRE DEL PRODUCTO
            Text("NOMBRE DEL PRODUCTO", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = primaryBrown)
            Spacer(modifier = Modifier.height(4.dp))
            TextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = primaryBrown,
                    unfocusedContainerColor = primaryBrown,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.White,
                    focusedIndicatorColor = Color.Transparent, // Quita la línea inferior
                    unfocusedIndicatorColor = Color.Transparent
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 2. FILA: CANTIDAD Y PRECIO UNITARIO
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp) // Deja espacio entre ambas columnas
            ) {
                // Columna Izquierda: CANTIDAD
                Column(modifier = Modifier.weight(1f)) {
                    Text("CANTIDAD", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = primaryBrown)
                    Spacer(modifier = Modifier.height(4.dp))

                    // Selector personalizado de cantidad (- 0 +)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp)
                            .background(primaryBrown, RoundedCornerShape(8.dp)),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Text(
                            text = "-",
                            color = Color.White,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            // Si es mayor a 0, permite restar
                            modifier = Modifier.clickable { if (quantity > 0) quantity-- }.padding(horizontal = 16.dp)
                        )
                        Text(
                            text = quantity.toString(),
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "+",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { quantity++ }.padding(horizontal = 16.dp)
                        )
                    }
                }

                // Columna Derecha: PRECIO UNITARIO
                Column(modifier = Modifier.weight(1f)) {
                    Text("PRECIO UNITARIO", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = primaryBrown)
                    Spacer(modifier = Modifier.height(4.dp))
                    TextField(
                        value = unitPriceText,
                        onValueChange = { unitPriceText = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        shape = RoundedCornerShape(8.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // Abre teclado numérico
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = primaryBrown,
                            unfocusedContainerColor = primaryBrown,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White,
                            cursorColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        singleLine = true
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 3. PRECIO TOTAL (Autocalculado y no editable)
            Text("PRECIO TOTAL", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = primaryBrown)
            Spacer(modifier = Modifier.height(4.dp))
            TextField(
                value = "$ $totalPrice", // Muestra el cálculo
                onValueChange = { }, // No hace nada si intentas escribir
                readOnly = true, // Bloquea la edición
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = primaryBrown,
                    unfocusedContainerColor = primaryBrown,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                textStyle = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.Bold)
            )

            // Empuja el botón de agregar hasta abajo
            Spacer(modifier = Modifier.weight(1f))

            // 4. BOTÓN AGREGAR
            Button(
                onClick = {
                    // Solo permite agregar si tiene nombre y la cantidad es al menos 1
                    if (name.isNotBlank() && quantity > 0) {
                        val newProduct = Product(name = name, quantity = quantity, unitPrice = unitPrice)
                        onProductAdded(newProduct) // Envía el producto creado a la pantalla anterior
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = primaryBrown),
                shape = RoundedCornerShape(30.dp)
            ) {
                Text("Agregar", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// Previsualización para que la veas sin compilar
@Preview(showSystemUi = true)
@Composable
fun AddProductPreview() {
    AddProductScreen(onProductAdded = {})
}