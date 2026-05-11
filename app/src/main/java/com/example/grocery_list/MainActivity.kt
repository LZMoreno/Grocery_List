package com.example.grocery_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var currentScreen by remember { mutableStateOf("splash") }
            val allShoppingLists = remember { mutableStateListOf<ShoppingList>() }

            // Estado para saber qué lista estamos viendo en detalle
            var selectedList by remember { mutableStateOf<ShoppingList?>(null) }

            when (currentScreen) {
                "splash" -> SplashScreen(onTimeout = { currentScreen = "home" })

                "home" -> MainScreen(
                    shoppingLists = allShoppingLists,
                    onAddList = { currentScreen = "add_list" },
                    onListClick = { listaTocada ->
                        selectedList = listaTocada // Guardamos cuál tocó
                        currentScreen = "detail"   // Vamos a la pantalla de detalle
                    }
                )

                "add_list" -> AddListScreen(
                    onBack = { currentScreen = "home" },
                    onListCreated = { nuevaLista ->
                        allShoppingLists.add(nuevaLista)
                        currentScreen = "home"
                    }
                )

                "detail" -> {
                    selectedList?.let { lista ->
                        ListDetailScreen(
                            shoppingList = lista,
                            onBack = { currentScreen = "home" },
                            onDeleteList = {
                                allShoppingLists.remove(lista) // La borramos de la caja fuerte
                                currentScreen = "home"
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true, device = "id:pixel_7")
@Composable
fun SplashScreenPreview() {
    SplashScreen(onTimeout = {})
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    val backgroundColor = Color(0xFF4A3A3A)

    LaunchedEffect(key1 = true) {
        delay(3000L)
        onTimeout()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "G R O C E R Y  L I S T",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        Image(
            painter = painterResource(id = R.drawable.hamster_logo),
            contentDescription = "Logo de la app",
            modifier = Modifier.size(250.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "¡Prepárate para una\ncompra inteligente!",
            color = Color.White,
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
    }
}