package com.example.pokestore.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pokestore.ui.theme.PokeBg
import com.example.pokestore.ui.theme.PokeDark
import com.example.pokestore.ui.theme.PokePink
import com.example.pokestore.ui.theme.PokeSky
import com.example.pokestore.ui.theme.White
import com.example.pokestore.util.formatoutil
import com.example.pokestore.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(navController: NavController, viewModel: MainViewModel) {
    val cartItems by viewModel.cartItems.collectAsState()
    val totalPrice = cartItems.sumOf { it.price }
    val context = LocalContext.current

    var nombre by remember { mutableStateOf("") }
    var rut by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var recibirOfertas by remember { mutableStateOf(false) }

    // Validation patterns
    val emailPattern = android.util.Patterns.EMAIL_ADDRESS

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalles de Compra") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PokeSky,
                    titleContentColor = White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PokeBg)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Información de Envío",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = PokeDark
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        label = { Text("Nombre Completo") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = rut,
                        onValueChange = { rut = it },
                        label = { Text("RUT (Ej: 12.345.678-9)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Correo Electrónico") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = direccion,
                        onValueChange = { direccion = it },
                        label = { Text("Dirección de Despacho") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = telefono,
                        onValueChange = { telefono = it },
                        label = { Text("Teléfono de Contacto") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }

            // Ofertas Checkbox
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = recibirOfertas,
                    onCheckedChange = { recibirOfertas = it },
                    colors = CheckboxDefaults.colors(checkedColor = PokeSky)
                )
                Text(
                    text = "¿Desea recibir información sobre futuras ofertas?",
                    fontSize = 14.sp,
                    color = PokeDark
                )
            }

            Text(
                text = "Resumen de Pago",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = PokeDark,
                modifier = Modifier.padding(top = 8.dp)
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Subtotal:", color = Color.Gray)
                        Text(text = formatoutil.formatPrice(totalPrice))
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Envío:", color = Color.Gray)
                        Text(text = "Gratis", color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
                    }
                    Divider(modifier = Modifier.padding(vertical = 12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Total a Pagar:", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Text(
                            text = formatoutil.formatPrice(totalPrice),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = PokePink
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    val isValid = when {
                        nombre.isBlank() -> {
                            Toast.makeText(context, "El nombre es obligatorio", Toast.LENGTH_SHORT).show()
                            false
                        }
                        rut.isBlank() -> {
                            Toast.makeText(context, "El RUT es obligatorio", Toast.LENGTH_SHORT).show()
                            false
                        }
                        !emailPattern.matcher(email).matches() -> {
                            Toast.makeText(context, "Correo electrónico no válido", Toast.LENGTH_SHORT).show()
                            false
                        }
                        direccion.isBlank() -> {
                            Toast.makeText(context, "La dirección es obligatoria", Toast.LENGTH_SHORT).show()
                            false
                        }
                        telefono.isBlank() || telefono.length < 8 -> {
                            Toast.makeText(context, "Teléfono no válido", Toast.LENGTH_SHORT).show()
                            false
                        }
                        else -> true
                    }

                    if (isValid) {
                        Toast.makeText(context, "¡Pedido realizado con éxito!", Toast.LENGTH_LONG).show()
                        viewModel.clearCart()
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PokePink)
            ) {
                Text(text = "Confirmar y Pagar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
