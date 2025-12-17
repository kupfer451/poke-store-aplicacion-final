package com.example.pokestore.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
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

@Composable
fun SupportDashboardScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PokeBg)
            .verticalScroll(scrollState)
            .padding(24.dp)
    ) {
        DashboardHeader(
            title = "Panel Soporte",
            subtitle = "Atención al cliente y tickets"
        )

        // Stats Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard(
                title = "Tickets Abiertos",
                value = "15",
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Tiempo Espera",
                value = "2h",
                modifier = Modifier.weight(1f)
            )
        }

        // Actions Grid
        Text(
            text = "Herramientas",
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
                    title = "Ver Tickets",
                    icon = Icons.Filled.Email,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
                DashboardActionCard(
                    title = "Chat en Vivo",
                    icon = Icons.Filled.Phone,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardActionCard(
                    title = "Historial",
                    icon = Icons.Filled.DateRange,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
                DashboardActionCard(
                    title = "Base Conocimiento",
                    icon = Icons.Filled.Info,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navController.navigate("login") {
                    popUpTo("support_dashboard") { inclusive = true }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = PokePink),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar Sesión")
        }
    }
}
