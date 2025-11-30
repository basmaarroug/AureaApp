package com.example.aureafashionapp.screens.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.aureafashionapp.R
import com.example.aureafashionapp.data.repositories.ProductRepository
import com.example.aureafashionapp.screens.cart.CartViewModel

@Composable
fun ProductDetailScreen(
    navController: NavController,
    productId: Int?,
    cartViewModel: CartViewModel
) {
    val productRepository = remember { ProductRepository() }
    val safeProductId = productId ?: -1
    val product = productRepository.getProductById(safeProductId)

    var selectedColor by remember { mutableStateOf("Beige") }
    var showAddedToCartDialog by remember { mutableStateOf(false) }

    if (product == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Product not found")
            Button(
                onClick = { navController.navigateUp() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(50)
            ) {
                Text("Go Back")
            }
        }
        return
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFAFAFA))
        ) {
            // Top Bar
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.Transparent
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = { navController.navigateUp() },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White, CircleShape)
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFF1A1A1A)
                        )
                    }

                    IconButton(
                        onClick = { },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White, CircleShape)
                    ) {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = Color(0xFF1A1A1A)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 100.dp)
            ) {
                // ✅ CORRIGÉ : Utilise l'image réelle du produit
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(350.dp)
                        .background(Color(0xFFF5F5F5)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = product.imageUrl),
                        contentDescription = product.name,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(0.dp)),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Product Info
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    // Product Name and Price
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = product.name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1A1A),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "$${"%.2f".format(product.price)}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFB8A080)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Rating Section
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "4.8",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1A1A)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        repeat(5) { index ->
                            Text(
                                text = "⭐",
                                fontSize = 16.sp,
                                color = if (index < 4) Color(0xFFFFB800) else Color(0xFFE0E0E0)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "125 reviews",
                            fontSize = 13.sp,
                            color = Color(0xFF8E8E8E)
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Product Details
                    Text(
                        text = "Product Details",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A1A)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = product.description ?: "Beautiful fashion item crafted with premium materials. Its timeless and elegant design make it the perfect everyday companion.",
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = Color(0xFF6B6B6B)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Color Selection
                    Text(
                        text = "Color",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A1A)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        listOf("Beige", "Black", "Brown").forEach { color ->
                            ColorOption(
                                color = color,
                                selected = selectedColor == color,
                                onSelect = { selectedColor = color }
                            )
                        }
                    }
                }
            }
        }

        // Bottom Add to Cart Button
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            var isPressed by remember { mutableStateOf(false) }

            Button(
                onClick = {
                    cartViewModel.addToCart(product)
                    showAddedToCartDialog = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isPressed) Color(0xFFA69070) else Color(0xFFB8A080)
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 0.dp,
                    pressedElevation = 4.dp
                ),
                interactionSource = remember { MutableInteractionSource() }
                    .also { interactionSource ->
                        LaunchedEffect(interactionSource) {
                            interactionSource.interactions.collect { interaction ->
                                when (interaction) {
                                    is androidx.compose.foundation.interaction.PressInteraction.Press -> {
                                        isPressed = true
                                    }
                                    is androidx.compose.foundation.interaction.PressInteraction.Release,
                                    is androidx.compose.foundation.interaction.PressInteraction.Cancel -> {
                                        isPressed = false
                                    }
                                }
                            }
                        }
                    }
            ) {
                Text(
                    text = "Add to Cart",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // Added to Cart Dialog
        if (showAddedToCartDialog) {
            AddedToCartDialog(
                productName = product.name,
                onDismiss = { showAddedToCartDialog = false },
                onViewCart = {
                    showAddedToCartDialog = false
                    navController.navigate(com.example.aureafashionapp.navigation.Screen.Cart.route)
                },
                onContinueShopping = {
                    showAddedToCartDialog = false
                }
            )
        }
    }
}

// Les autres composables (ColorOption, AddedToCartDialog) restent identiques
@Composable
fun ColorOption(
    color: String,
    selected: Boolean,
    onSelect: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    Box(
        modifier = Modifier
            .width(90.dp)
            .height(45.dp)
            .clip(RoundedCornerShape(50))
            .background(
                when {
                    isPressed && selected -> Color(0xFFA69070)
                    isPressed -> Color(0xFFF5F5F5)
                    selected -> Color(0xFFB8A080)
                    else -> Color.White
                }
            )
            .border(
                width = 1.dp,
                color = if (selected) Color.Transparent else Color(0xFFE0E0E0),
                shape = RoundedCornerShape(50)
            )
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onSelect
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = color,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (selected) Color.White else Color(0xFF1A1A1A)
        )
    }
}

@Composable
fun AddedToCartDialog(
    productName: String,
    onDismiss: () -> Unit,
    onViewCart: () -> Unit,
    onContinueShopping: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp),
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(Color(0xFFE8F5E9), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✓",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4CAF50)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Added to Cart!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1A1A1A)
                )
            }
        },
        text = {
            Text(
                text = "$productName has been added to your cart.",
                fontSize = 14.sp,
                color = Color(0xFF6B6B6B),
                modifier = Modifier.fillMaxWidth(),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        },
        confirmButton = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onViewCart,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB8A080)
                    )
                ) {
                    Text(
                        text = "View Cart",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                OutlinedButton(
                    onClick = onContinueShopping,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(50),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        width = 1.5.dp,
                        brush = androidx.compose.ui.graphics.SolidColor(Color(0xFFB8A080))
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Text(
                        text = "Continue Shopping",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFFB8A080)
                    )
                }
            }
        }
    )
}

@Preview
@Composable
fun ProductDetailScreenPreview() {
    val mockCartRepository = com.example.aureafashionapp.data.repositories.CartRepository()
    val mockCartViewModel = CartViewModel(mockCartRepository)

    ProductDetailScreen(
        navController = rememberNavController(),
        productId = 1,
        cartViewModel = mockCartViewModel
    )
}