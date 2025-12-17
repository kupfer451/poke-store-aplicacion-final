package com.example.pokestore.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.pokestore.R
import com.example.pokestore.model.Product
import com.example.pokestore.ui.theme.PokeBg
import com.example.pokestore.ui.theme.PokeDark
import com.example.pokestore.ui.theme.PokePink
import com.example.pokestore.ui.theme.White
import com.example.pokestore.util.formatoutil
import com.example.pokestore.viewmodel.MainViewModel

@Composable
fun CartScreen(navController: NavController, viewModel: MainViewModel) {
    val cartItems by viewModel.cartItems.collectAsState()
    val totalPrice = cartItems.sumOf { it.price }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PokeBg)
            .padding(16.dp)
    ) {
        Text(
            text = "Mi Carrito",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = PokeDark,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (cartItems.isEmpty()) {
            EmptyCartView(navController)
        } else {
            Column(modifier = Modifier.fillMaxSize()) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cartItems) { product ->
                        CartItemCard(product = product, onRemove = { viewModel.removeFromCart(product) })
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "Total:", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(
                                text = formatoutil.formatPrice(totalPrice),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = PokePink
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { navController.navigate("checkout") },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(containerColor = PokePink)
                        ) {
                            Text("Finalizar Compra", color = White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CartItemCard(product: Product, onRemove: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = White)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = rememberAsyncImagePainter(product.imageUrl),
                contentDescription = product.name,
                modifier = Modifier.size(60.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = formatoutil.formatPrice(product.price), color = Color.Gray, fontSize = 14.sp)
            }
            IconButton(onClick = onRemove) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Red)
            }
        }
    }
}

@Composable
fun EmptyCartView(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.carritodecompras),
            contentDescription = "Empty Cart",
            modifier = Modifier.size(150.dp)
        )
        Text(text = "Tu carrito está vacío", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { navController.navigate("products") },
            colors = ButtonDefaults.buttonColors(containerColor = PokePink)
        ) {
            Text("Ir a la tienda", color = White)
        }
    }
}
