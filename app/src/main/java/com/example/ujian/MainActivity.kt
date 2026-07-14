package com.example.ujian


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.fillMaxSize //3 import ini biarkan aja
//import androidx.compose.foundation.layout.padding
//import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ujian.ui.theme.UjianTheme
import androidx.navigation.compose.rememberNavController
import com.example.ujian.ui.theme.ujian.navigation.AppNavigation
// Semua Activity
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.ujian.ui.theme.ujian.data.AppDatabase
import com.example.ujian.ui.theme.ujian.data.User
import com.example.ujian.ui.theme.ujian.repository.UserRepository
import com.example.ujian.ui.theme.ujian.viewmodel.UserViewModel
import com.example.ujian.ui.theme.ujian.viewmodel.UserViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UjianTheme {
                val navController = rememberNavController()
                val database = Room.databaseBuilder(
                    applicationContext,
                    AppDatabase::class.java,
                    "user_Database"
                ).build()
                val repository = UserRepository(database.userDao())
                val factory = UserViewModelFactory(repository)
                val userViewModel = ViewModelProvider(
                    this,
                    factory
                )[UserViewModel::class.java]

                AppNavigation(
                    navController = navController,
                    userViewModel = userViewModel
                )
//                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
            }
        }
    }
}
//} Yang saya koment, jangan dihapus

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UjianTheme {
        Greeting("Android")
    }
}