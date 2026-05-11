package com.example.grocery_list

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    shoppingLists: List<ShoppingList>,
    onAddList: () -> Unit,
    onListClick: (ShoppingList) -> Unit
) {
    val primaryBrown = Color(0xFF4A3A3A)
    val lightCream = Color(0xFFFDF5E6)

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = lightCream,
                modifier = Modifier.width(280.dp) // Ancho del menú
            ) {
                // --- ENCABEZADO DEL MENÚ ---
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(primaryBrown)
                        .padding(vertical = 40.dp, horizontal = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = R.drawable.hamster_logo),
                            contentDescription = "Logo de la app",
                            modifier = Modifier.size(100.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "G R O C E R Y  L I S T",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 2.sp
                        )
                    }
                }

                // --- CUERPO DEL MENÚ (INFORMACIÓN) ---
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Acerca de la App",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = primaryBrown
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    AppInfoRow(title = "Versión", value = "1.0.0")
                    AppInfoRow(title = "Estado", value = "Beta")

                    Divider(
                        color = primaryBrown.copy(alpha = 0.2f),
                        modifier = Modifier.padding(vertical = 16.dp)
                    )

                    Text(
                        text = "Una herramienta diseñada para planificar tus idas al supermercado, calcular presupuestos y asegurar una compra inteligente y sin estrés.",
                        color = primaryBrown.copy(alpha = 0.8f),
                        fontSize = 14.sp,
                        lineHeight = 20.sp,
                        textAlign = TextAlign.Justify
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    // --- PIE DEL MENÚ ---
                    Text(
                        text = "© 2026 Grocery List",
                        color = primaryBrown.copy(alpha = 0.5f),
                        fontSize = 12.sp,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Mis Listas", color = Color.White, fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = primaryBrown)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { onAddList() },
                    containerColor = primaryBrown,
                    contentColor = Color.White,
                    shape = CircleShape
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar Lista")
                }
            }
        ) { paddingValues ->

            if (shoppingLists.isEmpty()) {
                // VISTA VACÍA
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .background(lightCream),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.empty_list_hamster),
                        contentDescription = "Sin listas",
                        modifier = Modifier.size(250.dp)
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Text("Aún no tienes listas", fontSize = 18.sp, color = primaryBrown, fontWeight = FontWeight.SemiBold)
                }
            } else {
                // VISTA CON LISTAS
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .background(lightCream)
                        .padding(16.dp)
                ) {
                    items(shoppingLists) { lista ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable { onListClick(lista) },
                            colors = CardDefaults.cardColors(containerColor = primaryBrown),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Text(
                                    text = if (lista.title.isBlank()) "Lista sin nombre" else lista.title,
                                    color = Color.White,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "${lista.products.size} productos registrados",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 14.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Función auxiliar para dibujar las filas de información en el menú
@Composable
fun AppInfoRow(title: String, value: String) {
    val primaryBrown = Color(0xFF4A3A3A)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = primaryBrown, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(value, color = primaryBrown.copy(alpha = 0.7f), fontSize = 14.sp)
    }
}