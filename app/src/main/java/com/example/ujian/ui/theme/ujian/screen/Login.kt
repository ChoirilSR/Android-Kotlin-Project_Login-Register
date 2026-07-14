package com.example.ujian.ui.theme.ujian.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.ujian.ui.theme.ujian.viewmodel.UserViewModel

@Composable
fun Login(
    navController: NavHostController,
    userViewModel: UserViewModel
) {
    //==============
    // Variabel
    // =============
    var userName by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = " Halaman Login",
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            color = Color(0xFF6433C4)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Masukkan username dan password 😊",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        //Username......!
        OutlinedTextField(
            value = userName,
            onValueChange = {
                userName = it
            },
            label = {
                Text(text = "Username",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF000000))
            },

            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Password.....!
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text(text = "Password",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF000000))
            },

            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            )
        )
        Spacer(modifier = Modifier.height(24.dp))

        // Login Button....!
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6433C4)),
            onClick = {
                if (userName.isBlank()) {
                    errorMessage = "Username Tidak Boleh Kosong"
                    return@Button
                }
                if (password.isBlank()) {
                    errorMessage = "Password Tidak Boleh Kosong"
                    return@Button
                }
                if (userName.length < 4) {
                    errorMessage = "Username Minimal 4 Huruf"
                    return@Button
                }
                if (password.length < 5) {
                    errorMessage = "Password Minimal 5"
                    return@Button
                }

                userViewModel.login(
                    userName,
                    password
                ) { success ->

                    if (success) {
                        navController.navigate("home/$userName")
                    } else {
                        errorMessage = "Username Atau Password Salah"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Login",
                fontWeight = FontWeight.Bold,
                color = Color(0xD3FFFFFF),
                fontSize = 25.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = errorMessage,
            color = Color.Red
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {
            Text(
                text = "Belum Punya Akun..!",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(5.dp))

            Text(
                text = "Register Dulu",
                color = Color.Blue,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    navController.navigate("register")
                }
            )
        }
    }
}

