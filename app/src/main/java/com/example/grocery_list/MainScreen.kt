package com.example.grocery_list

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    // Definimos el color café para la barra superior
    val primaryBrown = Color(0xFF4A3A3A)

    // Controladores para el menú lateral
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    // 1. Estructura del Menú Lateral
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(16.dp))
                Text("Menú de Opciones", modifier = Modifier.padding(16.dp), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                // Más adelante agregaremos las opciones del menú aquí
            }
        }
    ) {
        // 2. Estructura Principal (Barra, Botón y Contenido)
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { Text("Mis Listas", color = Color.White) },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() } // Abre el menú lateral
                        }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = "Menú",
                                tint = Color.White
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = primaryBrown
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { /* Próximamente: navegar a crear lista */ },
                    containerColor = primaryBrown,
                    contentColor = Color.White,
                    shape = CircleShape // Hace el botón completamente circular
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar Lista")
                }
            }
        ) { paddingValues ->
            // 3. Contenido Central (Estado Vacío)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues) // Respeta el espacio de la barra superior
                    .background(Color.White),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Reemplaza 'empty_list_image' por el nombre real de tu imagen
                Image(
                    painter = painterResource(id = R.drawable.empty_list_hamster),
                    contentDescription = "Sin listas",
                    modifier = Modifier.size(250.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Aún no tienes listas de compras",
                    fontSize = 18.sp,
                    color = primaryBrown,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}