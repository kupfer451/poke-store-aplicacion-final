package com.example.pokestore.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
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
fun ManagerDashboardScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PokeBg)
            .verticalScroll(scrollState)
            .padding(24.dp)
    ) {
        DashboardHeader(
            title = "Panel Gestor",
            subtitle = "Control de inventario y ventas"
        )

        // Stats Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard(
                title = "Ventas Hoy",
                value = "$450.000",
                modifier = Modifier.weight(1f)
            )
            StatCard(
                title = "Stock Bajo",
                value = "12",
                modifier = Modifier.weight(1f)
            )
        }

        // Actions Grid
        Text(
            text = "Inventario",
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
                    title = "Nuevo Producto",
                    icon = Icons.Filled.Add,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
                DashboardActionCard(
                    title = "Actualizar Stock",
                    icon = Icons.Filled.List,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                DashboardActionCard(
                    title = "Reportes Ventas",
                    icon = Icons.Filled.ShoppingCart,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
                DashboardActionCard(
                    title = "Categorías",
                    icon = Icons.Filled.Star,
                    onClick = { /* TODO */ },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navController.navigate("login") {
                    popUpTo("manager_dashboard") { inclusive = true }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = PokePink),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar Sesión")
        }
    }
}
