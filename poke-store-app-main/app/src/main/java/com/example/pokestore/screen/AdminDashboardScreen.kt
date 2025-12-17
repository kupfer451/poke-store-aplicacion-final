package com.example.pokestore.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pokestore.components.DashboardActionCard
import com.example.pokestore.components.DashboardHeader
import com.example.pokestore.components.StatCard
import com.example.pokestore.ui.theme.PokeBg
import com.example.pokestore.ui.theme.PokePink
import com.example.pokestore.viewmodel.MainViewModel

@Composable
fun AdminDashboardScreen(navController: NavController, viewModel: MainViewModel) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PokeBg)
            .verticalScroll(scrollState)
            .padding(24.dp)
    ) {
        DashboardHeader(
            title = "Panel Admin",
            subtitle = "Gestión global del sistema"
        )

        // Stats Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard(
                title = "Usuarios",
                value = "1,250",
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Sesiones",
                value = "85",
                modifier = Modifier.weight(1f)
            )
        }

        // Actions Grid
        Text(
            text = "Acciones Rápidas",
            modifier = Modifier.padding(bottom = 16.dp),
            color = com.example.pokestore.ui.theme.PokeDark,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(bottom = 32.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardActionCard(
                    title = "Gestionar Usuarios",
                    icon = Icons.Filled.Person,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
                DashboardActionCard(
                    title = "Configuración",
                    icon = Icons.Filled.Settings,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardActionCard(
                    title = "Métricas Globales",
                    icon = Icons.Filled.Info,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
                DashboardActionCard(
                    title = "Auditoría",
                    icon = Icons.Filled.Lock,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                viewModel.logout()
                navController.navigate("home") {
                    popUpTo(0) { inclusive = true }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = PokePink),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar Sesión")
        }
    }
}
