package com.example.aureafashionapp.data.repositories

import com.example.aureafashionapp.R
import com.example.aureafashionapp.data.models.Product

class ProductRepository {
    private val products = listOf(
        Product(
            id = 1,
            name = "Aurea Classic Gold Watch",
            price = 59.99,
            category = "Watches",
            imageUrl = R.drawable.pic1,
            description = "Elegant gold-tone watch with minimalist dial and genuine leather strap. Water-resistant and featuring precision quartz movement."
        ),
        Product(
            id = 2,
            name = "Vintage Brown Leather Watch",
            price = 69.50,
            category = "Watches",
            imageUrl = R.drawable.pic2,
            description = "Handcrafted brown leather watch with vintage-inspired design. Features chronograph functionality and sapphire crystal glass."
        ),
        Product(
            id = 4,
            name = "Celestial Diamond Necklace",
            price = 39.99,
            category = "Necklaces",
            imageUrl = R.drawable.pic3,
            description = "Dainty sterling silver necklace with diamond-accented pendant. Perfect for layering or wearing as a standalone statement piece."
        ),
        Product(
            id = 3,
            name = "Pearl & Crystal Drop Earrings",
            price = 22.99,
            category = "Earrings",
            imageUrl = R.drawable.pic4,
            description = "Luxurious drop earrings featuring freshwater pearls and sparkling crystal accents. Hypoallergenic French hooks for comfort."
        ),
        Product(
            id = 5,
            name = "Saffiano Leather Wallet",
            price = 69.99,
            category = "Accessories",
            imageUrl = R.drawable.pic5,
            description = "Premium saffiano leather wallet with multiple card slots and bill compartment. RFID protection keeps your cards secure."
        ),
        Product(
            id = 6,
            name = "Designer Leather Crossbody Bag",
            price = 90.99,
            category = "Bags",
            imageUrl = R.drawable.pic6,
            description = "Chic crossbody bag crafted from genuine leather. Adjustable strap and multiple interior pockets for organized carry."
        )
    )

    fun getAllProducts(): List<Product> {
        return products
    }

    fun getProductById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun getProductsByCategory(category: String): List<Product> {
        return products.filter { it.category.equals(category, ignoreCase = true) }
    }
}