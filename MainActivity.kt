package com.example.contadorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContadorApp()
        }
    }
}

@Composable
fun ContadorApp() {
    var contador by remember { mutableIntStateOf(0) }

    ContadorScreen(
        contador = contador,
        onIncrementar = { contador++ },
        onReiniciar = { contador = 0 }
    )
}

@Composable
fun ContadorScreen(
    contador: Int,
    onIncrementar: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Tazas de café: $contador",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = onIncrementar) {
                Text("Añadir taza ☕ (+1)")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = onReiniciar,
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
            ) {
                Text("Reiniciar")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (contador >= 10) {
            Text(
                text = "¡Demasiada cafeína!",
                color = Color.Red,
                fontSize = 18.sp
            )
        }
    }
}