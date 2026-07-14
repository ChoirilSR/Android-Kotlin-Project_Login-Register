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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
fun Register(
    navController: NavHostController,
    userViewModel: UserViewModel
) {
    var userName by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Halaman Register",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF25EAD8)

        )
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = userName,
            onValueChange = {
                userName = it
            },
            label = {
                Text(
                    text = "Username",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF000000)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Next
            )
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text(
                    text = "Password",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF000000)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next,

            )
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = {
                confirmPassword = it
            },
            label = {
                Text(text = "Konfirmasi Password",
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
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25EAD8)),
            onClick = {
                if (userName.isBlank()) {
                    errorMessage = "Username Tidak Boleh Kosong"
                    return@Button
                }
                if (password.isBlank()) {
                    errorMessage = "Password Tidak Boleh Kosong"
                    return@Button
                }
                if (confirmPassword.isBlank()) {
                    errorMessage = "Password Tidak Boleh Kosong"
                    return@Button
                }
                if (userName.length < 4) {
                    errorMessage = "Username Minimal 4 Huruf"
                    return@Button
                }
                if (password.length < 5) {
                    errorMessage = "Password Minimal 5 Karakter"
                    return@Button
                }
                if (password != confirmPassword) {
                    errorMessage = "Password dan Konfirmasi Password Tidak Sama"
                    return@Button
                }
                userViewModel.register(
                    username = userName,
                    password = password
                )

                errorMessage = ""

                navController.navigate("login")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Daftar",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF000000),
                fontSize = 25.sp)
        }
        Spacer(modifier = Modifier.height(50.dp))

        Row {
            Text(
                text = "Sudah Punya Akun..?",
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.width(5.dp))

            Text(
                text = "Login Cepetan ",
                color = Color.Blue,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    navController.navigate("login")
                }
            )
        }
    }
}