package com.mio.miovideostreammultiplatform

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// Importaciones de recursos de KMP (dependerá de tu configuración exacta)
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import miovideostreammultiplatform.composeapp.generated.resources.Res
import miovideostreammultiplatform.composeapp.generated.resources.*

@Composable
@Preview
fun LoginScreen() {
    // 1. Definimos los "estados" de nuestra pantalla
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    // 2. Columna principal que reemplaza al ConstraintLayout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // --- HEADER ---
        Image(
            painter = painterResource(Res.drawable.logo_mio), // Tu logo
            contentDescription = "Logo",
            modifier = Modifier.padding(16.dp)
        )

        Text(
            text = "Bienvenido", // stringResource(Res.string.login_welcome)
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Text(
            text = "Ingresa tus datos", // stringResource(Res.string.login_subtitle)
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.secondary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- CAMPO DE USUARIO ---
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Usuario") }, // Reemplaza a tu tvUserLabel y tilUser
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(6.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- CAMPO DE CONTRASEÑA ---
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            visualTransformation = PasswordVisualTransformation(), // Pone los asteriscos
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(6.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(32.dp))

        // --- BOTÓN DE LOGIN Y PROGRESS BAR ---
        Button(
            onClick = {
                // Aquí iría tu lógica de login
                isLoading = true
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading // Deshabilita el botón si está cargando
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    strokeWidth = 2.dp
                )
            } else {
                Text(
                    text = "Iniciar Sesión",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}