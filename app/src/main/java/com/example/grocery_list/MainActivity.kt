package com.example.grocery_list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.grocery_list.ui.theme.Grocery_ListTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Variable de estado que decide qué pantalla mostrar
            var showSplash by remember { mutableStateOf(true) }

            if (showSplash) {
                // Mostramos el Splash y le pasamos una función que cambia el estado a false cuando termina
                SplashScreen(onTimeout = { showSplash = false })
            } else {
                // Aquí irá tu pantalla principal de la lista de compras en el futuro
                MainScreen()
            }
        }
    }
}

// Pantalla temporal para demostrar que el cambio funciona
@Composable
fun MainScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "¡Bienvenido a tu Lista de Compras!")
    }
}

@Preview(
    showBackground = true, // Muestra el fondo blanco del lienzo por defecto
    showSystemUi = true,   // Muestra las barras de estado y navegación superiores/inferiores para ver cómo queda en un teléfono real
    device = "id:pixel_7" // Puedes simular un dispositivo específico
)
@Composable
fun SplashScreenPreview() {
    // Aquí llamamos a tu pantalla.
    // Como SplashScreen necesita una función 'onTimeout', le pasamos una función vacía '{}'
    // ya que en el preview no necesitamos que navegue a ningún lado.
    SplashScreen(onTimeout = {})
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    // Definimos el color de fondo
    val backgroundColor = Color(0xFF4A3A3A)

    // LaunchedEffect crea una corrutina
    LaunchedEffect(key1 = true) {
        delay(3000L) // Pausa la ejecución por 3000 milisegundos (3 segundos)
        onTimeout()  // Llama a la función que nos llevará a la siguiente pantalla
    }

    // Column organiza los elementos verticalmente (uno debajo de otro)
    Column(
        modifier = Modifier
            .fillMaxSize() // Hace que la columna ocupe toda la pantalla
            .background(backgroundColor), // Aplica el color de fondo
        horizontalAlignment = Alignment.CenterHorizontally, // Centra los elementos horizontalmente
        verticalArrangement = Arrangement.Center // Centra los elementos verticalmente
    ) {
        // 1. Título Superior
        Text(
            text = "G R O C E R Y  L I S T",
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 4.sp // Espaciado entre letras
        )

        Spacer(modifier = Modifier.height(40.dp)) // Espacio en blanco entre elementos

        // 2. Imagen del hámster
        Image(
            painter = painterResource(id = R.drawable.hamster_logo), // Llama a la imagen
            contentDescription = "Logo de la app",
            modifier = Modifier.size(250.dp) // tamaño de la imagen
        )

        Spacer(modifier = Modifier.height(40.dp))

        // 3. Texto Inferior
        Text(
            text = "¡Prepárate para una\ncompra inteligente!",
            color = Color.White,
            fontSize = 20.sp,
            textAlign = TextAlign.Center // Centra el texto
        )
    }
}