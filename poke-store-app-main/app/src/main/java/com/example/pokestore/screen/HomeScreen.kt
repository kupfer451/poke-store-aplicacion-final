package com.example.pokestore.screen

import android.widget.Toast
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pokestore.R
import com.example.pokestore.components.ProductCard
import com.example.pokestore.ui.theme.PokeBg
import com.example.pokestore.ui.theme.PokeSky
import com.example.pokestore.ui.theme.White
import com.example.pokestore.viewmodel.MainViewModel

data class Category(val name: String, val desc: String, val imageRes: Int)

@Composable
fun HomeScreen(navController: NavController, viewModel: MainViewModel) {
    val products by viewModel.products.collectAsState()
    val context = LocalContext.current

    val categories = listOf(
        Category("Cartas Nuevas", "Cartas del juego Pokémon TCG", R.drawable.cartas),
        Category("Peluches", "Peluches originales y exclusivos", R.drawable.peluches),
        Category("Accesorios", "Protectores, carpetas y más", R.drawable.accesorios),
        Category("Paquetes", "Sobres, cajas y coleccionables", R.drawable.expansiones)
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(PokeBg)
    ) {
        item {
            // Hero Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFD4EBF5))
                    .padding(vertical = 64.dp, horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Bienvenido a PokeStore",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A3B5D),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Tu tienda de confianza para cartas y accesorios Pokémon",
                    fontSize = 18.sp,
                    color = Color(0xFF4A5568),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

        item {
            // New Products Section (Categories)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PokeBg)
                    .padding(vertical = 32.dp, horizontal = 16.dp)
            ) {
                Text(
                    text = "Nuevos Productos",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A3B5D),
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                
                // Divider line
                Box(
                    modifier = Modifier
                        .padding(top = 4.dp, bottom = 24.dp)
                        .width(40.dp)
                        .height(3.dp)
                        .background(PokeSky)
                        .align(Alignment.CenterHorizontally)
                )

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    items(categories) { category ->
                        CategoryCard(category = category, onClick = {
                            navController.navigate("products")
                        })
                    }
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Productos Destacados",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A3B5D)
                )
                Box(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .width(40.dp)
                        .height(3.dp)
                        .background(PokeSky)
                )
            }
        }

        items(products.chunked(2)) { rowProducts ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (product in rowProducts) {
                    Box(modifier = Modifier.weight(1f)) {
                        ProductCard(
                            product = product, 
                            onClick = { navController.navigate("product_detail/${product.id}") },
                            onAddToCart = {
                                viewModel.addToCart(product)
                                Toast.makeText(context, "${product.name} añadido al carrito", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
                if (rowProducts.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
        
        item {
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun CategoryCard(category: Category, onClick: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    androidx.compose.material3.Card(
        modifier = Modifier
            .width(160.dp)
            .height(200.dp)
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale
            )
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = Color(0xFFE3F2FD) 
        ),
        elevation = androidx.compose.material3.CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = category.imageRes),
                contentDescription = category.name,
                modifier = Modifier
                    .size(100.dp)
                    .padding(bottom = 12.dp),
                contentScale = ContentScale.Fit
            )
            Text(
                text = category.name,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color(0xFF1A3B5D),
                textAlign = TextAlign.Center
            )
            Text(
                text = category.desc,
                fontSize = 12.sp,
                color = Color(0xFF546E7A),
                textAlign = TextAlign.Center,
                lineHeight = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
