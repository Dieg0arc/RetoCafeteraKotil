package com.example.retocaferakotil

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Constante inmutable a nivel de archivo (val)
const val CICLOS_REQUERIDOS = 5


// Composable raiz: aca es donde decide que pantalla mostrar
@Composable
fun CafeteraApp(paddingValues: PaddingValues) {

    // Estado gestionado exclusivamente con remember + mutableStateOf
    // El contador NEVER se muestra al usuario directamente, por que ps maluco
    var contador by remember { mutableStateOf(0) }

    if (contador >= CICLOS_REQUERIDOS) {
        // Pantalla de resultado: reemplaza completamente la pantalla principal
        PantallaResultado(
            paddingValues = paddingValues,
            ciclosRealizados = contador,
            onReiniciar = { contador = 0 }
        )
    } else {
        // Pantalla principal con retroalimentación progresiva
        PantallaPrincipal(
            paddingValues = paddingValues,
            mensajeEstado = calcularMensajeEstado(contador),
            onIniciarCiclo = { contador++ }
        )
    }
}


// logica pura: aca se calcula el mensaje segun el rango
fun calcularMensajeEstado(contador: Int): String = when (contador) {
    0       -> "Estado: sin iniciar."
    1, 2    -> "Estado: temperatura inicial detectada."
    else    -> "Estado: temperatura en ascenso."
}



// Pantalla principal
@Composable
fun PantallaPrincipal(
    paddingValues: PaddingValues,
    mensajeEstado: String,
    onIniciarCiclo: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // icono de la cafetera es de Material Design
        Icon(
            imageVector = Icons.Filled.Coffee,
            contentDescription = "Cafetera",
            modifier = Modifier.size(96.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Texto estatioc obligatorio
        Text(
            text = "Calentando la super cafetera de Arley...",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(16.dp))

        // mensaje  estado
        Text(
            text = mensajeEstado,
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(40.dp))

        // boton que aumenta el contador interno
        Button(
            onClick = onIniciarCiclo,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(
                text = "Iniciar ciclo de calentamiento",
                fontSize = 16.sp
            )
        }
    }
}


@Composable
fun PantallaResultado(
    paddingValues: PaddingValues,
    ciclosRealizados: Int,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Filled.Coffee,
            contentDescription = "Cafetera lista",
            modifier = Modifier.size(96.dp),
            tint = MaterialTheme.colorScheme.tertiary
        )

        Spacer(modifier = Modifier.height(24.dp))

        // este es el mensaje que indica el número de ciclos realizados
        Text(
            text = "Proceso completado. Ciclos realizados: $ciclosRealizados.",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(40.dp))

        // este boton es para reiniciar o sea resetea el contador y vuelve al estado inicial
        Button(
            onClick = onReiniciar,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(
                text = "Reiniciar",
                fontSize = 16.sp
            )
        }
    }
}