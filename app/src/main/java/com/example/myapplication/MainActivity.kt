package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.runtime.saveable.rememberSaveable
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                EcommerceScreen()
            }
        }
    }
}

@Composable
fun EcommerceScreen(modifier: Modifier = Modifier) {
    // Estado para el carrito
    var cartCount by rememberSaveable { mutableStateOf(0) }
    // Estado para el nombre del usuario
    var userName by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Nombre del usuario
        TextField(
            value = userName,
            onValueChange = { userName = it },
            label = { Text("Tu nombre") }
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Información del producto
        Text(text = "Producto: Zapatillas Deportivas")
        Text(text = "Precio: $120.00")
        Spacer(modifier = Modifier.height(16.dp))

        // Botón para agregar al carrito
        Button(onClick = { cartCount++ }) {
            Text("Agregar al carrito")
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar el estado del carrito
        Text(text = "Hola $userName, tienes $cartCount productos en tu carrito.")
    }
}

@Preview(showBackground = true)
@Composable
fun EcommercePreview() {
    MyApplicationTheme {
        EcommerceScreen()
    }
}

