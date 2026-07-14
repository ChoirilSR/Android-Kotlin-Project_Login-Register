package com.example.ujian.ui.theme.ujian.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun Home(
    navController: NavHostController,
    username: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp)
    ) {
        // ===================
        // Username + Logout
        // ===================
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = " 👤 $username",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF0000)),
                onClick = {
                    navController.navigate("login") {
                        popUpTo("home/{username}") {
                            inclusive = true
                        }
                    }
                }
            ) {
                Text(text = "Logout",
                    color = Color(0xFFFFFFFF),
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp)
            }
        }
        Spacer(modifier = Modifier.height(80.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Selamat Datang, $username 😇🎉",
                fontSize = 20.sp,
                fontWeight = FontWeight.Black
            )
            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "Sudah Berhasil Menghubungkan ke Room Database",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

