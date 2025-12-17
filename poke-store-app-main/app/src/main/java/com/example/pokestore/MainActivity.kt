package com.example.pokestore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokestore.components.*
import com.example.pokestore.model.Role
import com.example.pokestore.screen.*
import com.example.pokestore.screen.RegisterScreen
import com.example.pokestore.ui.theme.PokeSky
import com.example.pokestore.ui.theme.PokeStoreTheme
import com.example.pokestore.ui.theme.White
import com.example.pokestore.viewmodel.MainViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PokeStoreTheme {
                val navController = rememberNavController()
                val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                val viewModel: MainViewModel = viewModel()
                val currentUser by viewModel.currentUser.collectAsState()
                val products by viewModel.products.collectAsState()

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(PokeSky)
                                    .padding(vertical = 24.dp, horizontal = 16.dp)
                            ) {
                                Surface(
                                    modifier = Modifier.size(64.dp),
                                    shape = CircleShape,
                                    color = White.copy(alpha = 0.2f)
                                ) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.favicon),
                                        contentDescription = "User",
                                        tint = White,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = if (currentUser != null) "Hola, ${currentUser?.username}" else "Bienvenido(a)",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = White
                                )
                                Text(
                                    text = currentUser?.email ?: "Explora nuestra tienda Pokémon",
                                    fontSize = 14.sp,
                                    color = White.copy(alpha = 0.8f)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))

                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.Home, contentDescription = null) },
                                label = { Text("Inicio") },
                                selected = false,
                                onClick = {
                                    navController.navigate("home")
                                    scope.launch { drawerState.close() }
                                },
                                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                            )
                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.List, contentDescription = null) },
                                label = { Text("Productos") },
                                selected = false,
                                onClick = {
                                    navController.navigate("products")
                                    scope.launch { drawerState.close() }
                                },
                                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                            )
                            
                            // Admin Only Menu Item
                            if (currentUser?.email == "ca.kupfer@duocuc.cl") {
                                NavigationDrawerItem(
                                    icon = { Icon(Icons.Default.Settings, contentDescription = null) },
                                    label = { Text("Panel de Administrador") },
                                    selected = false,
                                    onClick = {
                                        navController.navigate("manage_products")
                                        scope.launch { drawerState.close() }
                                    },
                                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                                )
                            }

                            NavigationDrawerItem(
                                icon = { Icon(Icons.Default.Info, contentDescription = null) },
                                label = { Text("Nosotros") },
                                selected = false,
                                onClick = {
                                    navController.navigate("about")
                                    scope.launch { drawerState.close() }
                                },
                                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                            )
                            
                            if (currentUser != null) {
                                NavigationDrawerItem(
                                    icon = { Icon(Icons.Default.Info, contentDescription = null) },
                                    label = { Text("Cerrar Sesión") },
                                    selected = false,
                                    onClick = {
                                        viewModel.logout()
                                        navController.navigate("home") {
                                            popUpTo(0)
                                        }
                                        scope.launch { drawerState.close() }
                                    },
                                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                                )
                            }
                        }
                    }
                ) {
                    Scaffold(
                            topBar = {
                                TopBar(
                                    onMenuClick = { scope.launch { drawerState.open() } },
                                    onLoginClick = { navController.navigate("login") },
                                    onCartClick = { navController.navigate("cart") }
                                )
                            }
                        ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = "home",
                            modifier = Modifier.padding(innerPadding)
                        ) {
                            composable("home") { HomeScreen(navController, viewModel) }
                            composable("products") { ProductsScreen(navController, viewModel) }
                            composable("about") { AboutScreen(navController) }
                            composable("cart") { CartScreen(navController, viewModel) }
                            composable("login") { LoginScreen(navController, viewModel) }
                            composable("register") { RegisterScreen(navController) }
                            composable("checkout") { CheckoutScreen(navController, viewModel) }
                            composable(
                                route = "product_detail/{productId}",
                                arguments = listOf(navArgument("productId") { type = NavType.StringType })
                            ) { backStackEntry ->
                                val productId = backStackEntry.arguments?.getString("productId")
                                val product = products.find { it.id == productId }
                                if (product != null) {
                                    ProductDetailScreen(navController, viewModel, product)
                                }
                            }
                            composable("admin_dashboard") { 
                                if (currentUser?.email == "ca.kupfer@duocuc.cl") {
                                    AdminDashboardScreen(navController, viewModel)
                                } else {
                                    HomeScreen(navController, viewModel)
                                }
                            }
                            composable("manage_products") {
                                if (currentUser?.email == "ca.kupfer@duocuc.cl") {
                                    ManageProductsScreen(navController, viewModel)
                                } else {
                                    HomeScreen(navController, viewModel)
                                }
                            }
                            composable("manager_dashboard") { ManagerDashboardScreen(navController) }
                            composable("support_dashboard") { SupportDashboardScreen(navController) }
                        }
                    }
                }
            }
        }
    }
}
