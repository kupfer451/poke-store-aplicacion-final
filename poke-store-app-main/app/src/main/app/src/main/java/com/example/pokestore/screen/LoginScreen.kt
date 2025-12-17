package com.example.pokestore.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pokestore.model.Role
import com.example.pokestore.ui.theme.PokeBg
import com.example.pokestore.ui.theme.PokeDark
import com.example.pokestore.ui.theme.PokePink
import com.example.pokestore.ui.theme.PokeSky
import com.example.pokestore.ui.theme.White
import com.example.pokestore.viewmodel.MainViewModel

@Composable
fun LoginScreen(navController: NavController, viewModel: MainViewModel) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val currentUser by viewModel.currentUser.collectAsState()

    LaunchedEffect(currentUser) {
        currentUser?.let { user ->
            when (user.role) {
                Role.ADMIN -> navController.navigate("manage_products") {
                    popUpTo("login") { inclusive = true }
                }
                Role.MANAGER -> navController.navigate("manager_dashboard") {
                    popUpTo("login") { inclusive = true }
                }
                Role.SUPPORT -> navController.navigate("support_dashboard") {
                    popUpTo("login") { inclusive = true }
                }
                else -> navController.navigate("home") {
                    popUpTo("login") { inclusive = true }
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PokeBg)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Bienvenido de nuevo",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PokeDark,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Correo Electrónico") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PokeSky,
                        focusedLabelColor = PokeSky
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp),
                    visualTransformation = PasswordVisualTransformation(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PokeSky,
                        focusedLabelColor = PokeSky
                    ),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        viewModel.login(email)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PokeSky,
                        contentColor = White
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text(
                        text = "Iniciar Sesión",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Development Login Shortcuts
                Text(
                    text = "Acceso Rápido (Demo)",
                    fontSize = 12.sp,
                    color = PokeDark,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TextButton(onClick = { viewModel.login("ca.kupfer@duocuc.cl") }) {
                        Text("Admin", fontSize = 12.sp)
                    }
                    TextButton(onClick = { viewModel.login("manager@poke.com") }) {
                        Text("Gestor", fontSize = 12.sp)
                    }
                    TextButton(onClick = { viewModel.login("support@poke.com") }) {
                        Text("Soporte", fontSize = 12.sp)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        TextButton(onClick = { navController.navigate("register") }) {
            Text(
                text = "¿No tienes cuenta? Regístrate aquí",
                color = PokePink
            )
        }
    }
}
