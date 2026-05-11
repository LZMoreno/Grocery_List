package com.example.grocery_list

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListDetailScreen(
    shoppingList: ShoppingList,
    onBack: () -> Unit,
    onDeleteList: () -> Unit
) {
    // --- PALETA DE COLORES MAESTRA ---
    val primaryBrown = Color(0xFF4A3A3A) // Color café principal
    val lightCream = Color(0xFFFDF5E6)   // Fondo crema
    val accentBeige = Color(0xFFD7CCC8)  // Beige para iconos sobre fondo oscuro
    val softRed = Color(0xFFD97D7D)      // Rojo terracota para eliminar

    var isListEditingMode by remember { mutableStateOf(false) }
    var productToEdit by remember { mutableStateOf<Product?>(null) }
    val products = shoppingList.products

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightCream)
    ) {
        // BARRA SUPERIOR
        TopAppBar(
            title = {
                Text(
                    text = if (isListEditingMode) "EDITAR LISTA" else shoppingList.title,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            },
            navigationIcon = {
                IconButton(onClick = {
                    if (isListEditingMode) isListEditingMode = false else onBack()
                }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Atrás", tint = Color.White)
                }
            },
            actions = {
                IconButton(onClick = {
                    if (isListEditingMode) onDeleteList() else isListEditingMode = true
                }) {
                    Icon(
                        imageVector = if (isListEditingMode) Icons.Default.Delete else Icons.Default.Edit,
                        contentDescription = if (isListEditingMode) "Borrar" else "Editar",
                        tint = if (isListEditingMode) softRed else Color.White // Rojo si es para borrar
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = primaryBrown)
        )

        // CONTENIDO PRINCIPAL
        Column(
            modifier = Modifier
                .fillMaxSize()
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
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("cant. Nombre", color = Color.White, fontSize = 12.sp)
                        Text("Costo", color = Color.White, fontSize = 12.sp)
                    }

                    Divider(color = Color.White.copy(alpha = 0.5f), thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))

                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(products) { product ->
                            DetailProductRow(
                                product = product,
                                isEditingMode = isListEditingMode,
                                onEditClick = { productToEdit = product }
                            )
                        }
                    }

                    Divider(color = Color.White.copy(alpha = 0.5f), thickness = 1.dp, modifier = Modifier.padding(vertical = 8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total:", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("$${shoppingList.grandTotal.toInt()}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // BOTONES INFERIORES
            if (isListEditingMode) {
                Button(
                    onClick = { isListEditingMode = false },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = primaryBrown),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text("Listo", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
                }
            } else {
                Button(
                    onClick = { onBack() },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = primaryBrown),
                    shape = RoundedCornerShape(25.dp)
                ) {
                    Text("Regresar", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }

    // POPUP DE EDICIÓN
    productToEdit?.let { product ->
        EditProductPopup(
            product = product,
            onDismiss = { productToEdit = null },
            onDelete = {
                products.remove(product)
                productToEdit = null
            }
        )
    }
}

// ====================================================================================
// COMPOSABLES AUXILIARES
// ====================================================================================

@Composable
fun DetailProductRow(
    product: Product,
    isEditingMode: Boolean,
    onEditClick: () -> Unit
) {
    val primaryBrown = Color(0xFF4A3A3A)
    val accentBeige = Color(0xFFD7CCC8)
    val checkedBoxColor = Color(0xFFC0A080) // Dorado/Arena cálido para la palomita

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp), // Un poco más de espacio para respirar
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = product.isChecked,
            onCheckedChange = { if (!isEditingMode) product.isChecked = it },
            colors = CheckboxDefaults.colors(
                uncheckedColor = Color.White.copy(alpha = 0.6f),
                checkedColor = checkedBoxColor, // Color nuevo
                checkmarkColor = primaryBrown   // Palomita en café oscuro
            )
        )

        Text("${product.quantity}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Spacer(modifier = Modifier.width(12.dp))

        Text(product.name, color = Color.White, modifier = Modifier.weight(1f), fontSize = 16.sp)

        Text("$${product.totalPrice.toInt()}", color = Color.White, fontSize = 16.sp)

        if (isEditingMode) {
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color.White.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                    .clickable { onEditClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Editar Item",
                    tint = accentBeige, // Color beige en lugar de azul
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProductPopup(
    product: Product,
    onDismiss: () -> Unit,
    onDelete: () -> Unit
) {
    var tempName by remember { mutableStateOf(product.name) }
    var tempQty by remember { mutableStateOf(product.quantity) }
    var tempPriceText by remember { mutableStateOf(product.unitPrice.toString()) }

    // Paleta del Popup
    val primaryBrown = Color(0xFF4A3A3A)
    val lightCream = Color(0xFFFDF5E6)
    val softRed = Color(0xFFD97D7D)

    // Colores personalizados para los campos de texto
    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = primaryBrown,
        unfocusedBorderColor = primaryBrown.copy(alpha = 0.5f),
        focusedLabelColor = primaryBrown,
        unfocusedLabelColor = primaryBrown.copy(alpha = 0.7f),
        cursorColor = primaryBrown
    )

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier.fillMaxWidth().wrapContentHeight(),
            shape = RoundedCornerShape(20.dp), // Bordes más suaves
            colors = CardDefaults.cardColors(containerColor = lightCream) // Fondo crema
        ) {
            Column {
                // ENCABEZADO CAFÉ CON BOTÓN ROJO
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(primaryBrown)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Editar Producto", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    IconButton(onClick = onDelete) {
                        Icon(Icons.Default.Delete, contentDescription = "Borrar", tint = softRed)
                    }
                }

                // CUERPO CREMA
                Column(modifier = Modifier.padding(20.dp)) {
                    OutlinedTextField(
                        value = tempName,
                        onValueChange = { tempName = it },
                        label = { Text("Nombre del producto") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = textFieldColors,
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        // Columna Cantidad
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Cantidad", fontSize = 12.sp, color = primaryBrown, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp)
                                    .background(primaryBrown, RoundedCornerShape(4.dp)), // Mismo diseño que AddProduct
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Text("-", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { if (tempQty > 1) tempQty-- }.padding(8.dp))
                                Text("$tempQty", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                Text("+", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.clickable { tempQty++ }.padding(8.dp))
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Columna Precio
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Precio Unitario", fontSize = 12.sp, color = primaryBrown, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedTextField(
                                value = tempPriceText,
                                onValueChange = { tempPriceText = it },
                                modifier = Modifier.fillMaxWidth().height(56.dp),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                colors = textFieldColors,
                                singleLine = true
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // BOTONES FINALES
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                        TextButton(onClick = onDismiss) {
                            Text("Cancelar", color = primaryBrown.copy(alpha = 0.7f), fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                product.name = tempName
                                product.quantity = tempQty
                                product.unitPrice = tempPriceText.toDoubleOrNull() ?: 0.0
                                onDismiss()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = primaryBrown)
                        ) {
                            Text("Guardar Cambios", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}