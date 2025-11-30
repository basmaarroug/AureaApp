package com.example.aureafashionapp.screens.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.aureafashionapp.R
import com.example.aureafashionapp.data.models.CartItem
import com.example.aureafashionapp.data.models.Product
import com.example.aureafashionapp.navigation.Screen
import com.example.aureafashionapp.navigation.rememberMockNavController
import androidx.compose.foundation.Image // Add this import

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    cartViewModel: CartViewModel
) {
    val cartItems: State<List<CartItem>> = cartViewModel.cartItems
    val promoCode = remember { mutableStateOf("") }
    var selectedDelivery by remember { mutableStateOf("Standard") }
    var selectedPayment by remember { mutableStateOf<String?>(null) }

    // Calculate values
    val subtotal = cartItems.value.sumOf { it.product.price * it.quantity }
    val shippingFee = 10.00
    val discount = 20.00
    val total = subtotal + shippingFee - discount

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "My Cart",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A1A)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack, // Fixed: Use AutoMirrored version
                            contentDescription = "Back",
                            tint = Color(0xFF1A1A1A)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        if (cartItems.value.isEmpty()) {
            // Empty cart state
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.ShoppingCart,
                    contentDescription = "Empty Cart",
                    modifier = Modifier.size(80.dp),
                    tint = Color(0xFFB8A080)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Your cart is empty",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF1A1A1A)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = { navController.navigate(Screen.Home.route) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB8A080)
                    ),
                    shape = RoundedCornerShape(50)
                ) {
                    Text("Continue Shopping", color = Color.White)
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(Color(0xFFFAFAFA))
                    .verticalScroll(rememberScrollState())
            ) {
                // Cart Items
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    cartItems.value.forEach { cartItem ->
                        CartItemCard(
                            cartItem = cartItem,
                            onQuantityChange = { newQuantity ->
                                cartViewModel.updateQuantity(cartItem.product.id, newQuantity)
                            },
                            onRemove = {
                                cartViewModel.removeFromCart(cartItem.product.id)
                            }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Promo Code Section
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "Promo Code",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color(0xFF6B6B6B),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedTextField(
                            value = promoCode.value,
                            onValueChange = { promoCode.value = it },
                            modifier = Modifier.weight(1f),
                            placeholder = {
                                Text(
                                    "Enter code",
                                    fontSize = 14.sp,
                                    color = Color(0xFFB8B8B8)
                                )
                            },
                            shape = RoundedCornerShape(8.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFFE0E0E0),
                                unfocusedBorderColor = Color(0xFFE0E0E0),
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = Color.White
                            ),
                            singleLine = true
                        )
                        IconButton(
                            onClick = { /* Apply promo */ },
                            modifier = Modifier
                                .size(48.dp)
                                .background(Color(0xFFB8A080), RoundedCornerShape(8.dp))
                        ) {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = "Apply",
                                tint = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Delivery Method
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "Delivery Method",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A1A),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        DeliveryOption(
                            text = "Standard",
                            selected = selectedDelivery == "Standard",
                            onClick = { selectedDelivery = "Standard" },
                            modifier = Modifier.weight(1f)
                        )
                        DeliveryOption(
                            text = "Express",
                            selected = selectedDelivery == "Express",
                            onClick = { selectedDelivery = "Express" },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Payment Method
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "Payment Method",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1A1A),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        PaymentOption(
                            text = "Visa",
                            selected = selectedPayment == "Visa",
                            onClick = { selectedPayment = "Visa" }
                        )
                        PaymentOption(
                            text = "Mastercard",
                            selected = selectedPayment == "Mastercard",
                            onClick = { selectedPayment = "Mastercard" }
                        )
                        PaymentOption(
                            text = "PayPal",
                            selected = selectedPayment == "PayPal",
                            onClick = { selectedPayment = "PayPal" }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Order Summary
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .background(Color.White, RoundedCornerShape(12.dp))
                        .padding(16.dp)
                ) {
                    SummaryRow("Subtotal", subtotal)
                    Spacer(modifier = Modifier.height(12.dp))
                    SummaryRow("Shipping Fee", shippingFee)
                    Spacer(modifier = Modifier.height(12.dp))
                    SummaryRow("Discount", -discount, isDiscount = true)
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = Color(0xFFE0E0E0))
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Total",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1A1A)
                        )
                        Text(
                            text = "$${"%.2f".format(total)}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1A1A1A)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Place Order Button
                Button(
                    onClick = {
                        cartViewModel.clearCart()
                        navController.navigate(Screen.OrderConfirmation.route)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(56.dp),
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB8A080)
                    )
                ) {
                    Text(
                        "Place Order",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
fun CartItemCard(
    cartItem: CartItem,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Product Image
        Box(
            modifier = Modifier
                .size(60.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF5F5F5)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = cartItem.product.imageUrl),
                contentDescription = cartItem.product.name,
                modifier = Modifier.size(40.dp),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        // Product Info
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = cartItem.product.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1A1A1A)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$${"%.0f".format(cartItem.product.price)}",
                fontSize = 13.sp,
                color = Color(0xFF6B6B6B)
            )
        }

        // Quantity Controls
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = {
                    if (cartItem.quantity > 1) {
                        onQuantityChange(cartItem.quantity - 1)
                    } else {
                        onRemove()
                    }
                },
                modifier = Modifier
                    .size(28.dp)
                    .background(Color(0xFFF5F5F5), CircleShape)
            ) {
                Icon(
                    Icons.Default.Remove,
                    contentDescription = "Decrease",
                    modifier = Modifier.size(16.dp),
                    tint = Color(0xFF1A1A1A)
                )
            }

            Text(
                text = "${cartItem.quantity}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF1A1A1A)
            )

            IconButton(
                onClick = { onQuantityChange(cartItem.quantity + 1) },
                modifier = Modifier
                    .size(28.dp)
                    .background(Color(0xFFF5F5F5), CircleShape)
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Increase",
                    modifier = Modifier.size(16.dp),
                    tint = Color(0xFF1A1A1A)
                )
            }
        }
    }
}

@Composable
fun DeliveryOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) Color(0xFFB8A080) else Color.White)
            .border(
                width = 1.dp,
                color = if (selected) Color.Transparent else Color(0xFFE0E0E0),
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(
                onClick = onClick,
                indication = null,
                interactionSource = interactionSource
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (selected) Color.White else Color(0xFF1A1A1A)
        )
    }
}

@Composable
fun PaymentOption(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White)
            .border(
                width = 1.dp,
                color = if (selected) Color(0xFFB8A080) else Color(0xFFE0E0E0),
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(
                onClick = onClick,
                indication = null,
                interactionSource = interactionSource
            )
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(CircleShape)
                .border(
                    width = 2.dp,
                    color = if (selected) Color(0xFFB8A080) else Color(0xFFE0E0E0),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            if (selected) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(Color(0xFFB8A080), CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF1A1A1A)
        )
    }
}

@Composable
fun SummaryRow(
    label: String,
    amount: Double,
    isDiscount: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = Color(0xFF6B6B6B)
        )
        Text(
            text = if (isDiscount) "-$${"%.2f".format(-amount)}" else "$${"%.2f".format(amount)}",
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (isDiscount) Color(0xFFE53935) else Color(0xFF1A1A1A)
        )
    }
}

@Preview
@Composable
fun CartScreenPreview() {
    val mockCartRepository = com.example.aureafashionapp.data.repositories.CartRepository()
    val mockCartViewModel = CartViewModel(mockCartRepository)

    val sampleProducts = listOf(
        Product(
            id = 1,
            name = "Pearl Drop Earrings",
            price = 125.00,
            category = "Earrings",
            imageUrl = R.drawable.pic1,
            description = "Beautiful pearl drop earrings for elegant occasions"
        ),
        Product(
            id = 2,
            name = "Leather Crossbody Bag",
            price = 450.00,
            category = "Bags",
            imageUrl = R.drawable.pic3,
            description = "Stylish leather crossbody bag"
        ),
        Product(
            id = 3,
            name = "Silk Scarf",
            price = 95.00,
            category = "Scarves",
            imageUrl = R.drawable.pic5,
            description = "Luxurious silk scarf"
        )
    )

    sampleProducts.forEach { product ->
        mockCartViewModel.addToCart(product)
    }

    CartScreen(
        navController = rememberMockNavController(),
        cartViewModel = mockCartViewModel
    )
}