package com.example.ujian.ui.theme.ujian.repository

import com.example.ujian.ui.theme.ujian.data.User
import com.example.ujian.ui.theme.ujian.data.UserDao

class UserRepository(
    private val userDao: UserDao
) {
    // Register
    suspend fun register(user: User) {
        userDao.register(user)
    }

    // Login
    suspend fun login(
        userName: String,
        password: String
    ): User? {
        return userDao.login(userName, password)
    }
}