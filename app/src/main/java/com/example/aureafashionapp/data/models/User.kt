// User.kt
package com.example.aureafashionapp.data.models

data class User(
    val id: Int,
    val fullName: String,
    val email: String,
    val password: String, // Add password field
    val profileImage: String? = null
)