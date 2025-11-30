package com.example.aureafashionapp.data.repositories

import com.example.aureafashionapp.data.models.User

object UserRepository {
    private var currentUser: User? = null
    private val registeredUsers = mutableListOf<User>()

    fun registerUser(user: User) {
        val existingIndex = registeredUsers.indexOfFirst {
            it.id == user.id || it.email == user.email
        }

        if (existingIndex != -1) {
            registeredUsers[existingIndex] = user
        } else {
            registeredUsers.add(user)
        }

        currentUser = user
    }

    fun loginUser(email: String, password: String): User? {
        val user = registeredUsers.find { it.email == email && it.password == password }
        currentUser = user
        return user
    }

    fun getCurrentUser(): User? = currentUser

    fun getCurrentUserId(): Int? = currentUser?.id

    fun logout() {
        currentUser = null
    }

    fun isUserLoggedIn(): Boolean = currentUser != null
}