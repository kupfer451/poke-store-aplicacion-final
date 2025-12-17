package com.example.pokestore.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pokestore.R
import com.example.pokestore.ui.theme.PokeBg
import com.example.pokestore.ui.theme.PokeDark
import com.example.pokestore.ui.theme.PokeSky
import com.example.pokestore.ui.theme.White

@Composable
fun AboutScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PokeBg)
            .verticalScroll(scrollState)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Title Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Sobre Nosotros",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = PokeDark
            )
            Box(
                modifier = Modifier
                    .padding(top = 8.dp)
                    .width(60.dp)
                    .height(4.dp)
                    .background(PokeSky)
            )
        }

        // Content Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Featured Image
                Image(
                    painter = painterResource(id = R.drawable.pokemonlegendsza169es),
                    contentDescription = "Pokémon Legends",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Somos una nueva tienda dedicada al mundo Pokémon, creada para reunir a entrenadores de todas las edades y niveles en un mismo lugar.",
                    fontSize = 16.sp,
                    color = PokeDark,
                    lineHeight = 24.sp,
                    textAlign = TextAlign.Justify
                )

                Text(
                    text = "En nuestra tienda encontrarás cartas Pokémon y productos oficiales, cuidadosamente seleccionados para coleccionistas, jugadores competitivos y fans que recién comienzan su aventura.",
                    fontSize = 16.sp,
                    color = PokeDark,
                    lineHeight = 24.sp,
                    textAlign = TextAlign.Justify
                )

                Text(
                    text = "Creemos que Pokémon es más que una franquicia: es una comunidad basada en la estrategia y diversión.",
                    fontSize = 16.sp,
                    color = PokeDark,
                    lineHeight = 24.sp,
                    textAlign = TextAlign.Justify
                )

                Text(
                    text = "Nuestro objetivo es ser un espacio acogedor donde todos los fans —niños, jóvenes y adultos— puedan aprender, compartir y disfrutar del universo Pokémon.",
                    fontSize = 16.sp,
                    color = PokeDark,
                    lineHeight = 24.sp,
                    textAlign = TextAlign.Justify
                )

                // Hours Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                        .background(PokeBg, shape = RoundedCornerShape(8.dp))
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Horarios de Atención",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PokeSky,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Text(
                        text = "Lunes a sábado",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PokeDark
                    )
                    Text(
                        text = "12:00 a 21:00 hrs",
                        fontSize = 16.sp,
                        color = PokeDark
                    )
                }

                Text(
                    text = "¡Te esperamos para comenzar juntos esta nueva aventura Pokémon!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = PokeDark,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                )
            }
        }
    }
}
