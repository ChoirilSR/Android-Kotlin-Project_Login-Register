package com.example.ujian.ui.theme.ujian.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ujian.ui.theme.ujian.data.User
import com.example.ujian.ui.theme.ujian.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(
    private val repository: UserRepository
) : ViewModel() {
    fun register(
        username: String,
        password: String
    ) {
        viewModelScope.launch {
            repository.register(
                User(
                    username = username,
                    password = password
                )
            )
        }
    }
    fun login(
        username: String,
        password: String,
        onResult: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val user = repository.login(username, password)
            onResult(user != null)
        }
    }
}