package com.example.ujian.ui.theme.ujian.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Insert
    suspend fun register(user: User)

    @Query("SELECT * FROM users WHERE username = :username AND password = :password")
    suspend fun login(
        username: String,
        password: String
    ): User?
}