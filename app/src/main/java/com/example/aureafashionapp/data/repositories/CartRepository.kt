package com.example.aureafashionapp.data.repositories

import androidx.compose.runtime.mutableStateListOf
import com.example.aureafashionapp.data.models.CartItem
import com.example.aureafashionapp.data.models.Product

class CartRepository {
    private val _cartItems = mutableStateListOf<CartItem>()
    val cartItems: List<CartItem> get() = _cartItems

    fun addToCart(product: Product) {
        val existingItem = _cartItems.find { it.product.id == product.id }
        if (existingItem != null) {
            // Increase quantity if product already in cart
            val index = _cartItems.indexOf(existingItem)
            _cartItems[index] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            // Add new item to cart
            _cartItems.add(CartItem(product = product))
        }
    }

    fun removeFromCart(productId: Int) {
        _cartItems.removeAll { it.product.id == productId }
    }

    fun updateQuantity(productId: Int, newQuantity: Int) {
        if (newQuantity <= 0) {
            removeFromCart(productId)
            return
        }

        val index = _cartItems.indexOfFirst { it.product.id == productId }
        if (index != -1) {
            val item = _cartItems[index]
            _cartItems[index] = item.copy(quantity = newQuantity)
        }
    }

    fun getCartTotal(): Double {
        return cartItems.sumOf { it.totalPrice }
    }

    fun clearCart() {
        _cartItems.clear()
    }

    fun getCartItemsCount(): Int {
        return cartItems.sumOf { it.quantity }
    }
}