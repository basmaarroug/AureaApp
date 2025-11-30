package com.example.aureafashionapp.screens.cart

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.aureafashionapp.data.models.CartItem
import com.example.aureafashionapp.data.models.Product
import com.example.aureafashionapp.data.repositories.CartRepository

class CartViewModel(private val cartRepository: CartRepository) : ViewModel() {
    private val _cartItems = mutableStateOf<List<CartItem>>(emptyList())
    val cartItems: State<List<CartItem>> get() = _cartItems

    private val _cartTotal = mutableStateOf(0.0)
    val cartTotal: State<Double> get() = _cartTotal

    private val _cartItemsCount = mutableStateOf(0)
    val cartItemsCount: State<Int> get() = _cartItemsCount

    init {
        updateCartState()
    }

    fun addToCart(product: Product) {
        cartRepository.addToCart(product)
        updateCartState()
    }

    fun removeFromCart(productId: Int) {
        cartRepository.removeFromCart(productId)
        updateCartState()
    }

    fun updateQuantity(productId: Int, newQuantity: Int) {
        cartRepository.updateQuantity(productId, newQuantity)
        updateCartState()
    }

    fun clearCart() {
        cartRepository.clearCart()
        updateCartState()
    }

    private fun updateCartState() {
        _cartItems.value = cartRepository.cartItems.toList()
        _cartTotal.value = cartRepository.getCartTotal()
        _cartItemsCount.value = cartRepository.getCartItemsCount()
    }
}