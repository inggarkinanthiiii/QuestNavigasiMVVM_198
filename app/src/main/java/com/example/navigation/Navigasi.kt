package com.example.navigasiku.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

// Enum class untuk rute navigasi
enum class Navigasi {
    Formulir,
    TampilanData
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DattaApp() {
    val navController: NavHostController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Form Isian") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE0F7FA)
                )
            )
        }
    ) { isiRuang ->
        NavHost(
            navController = navController,
            startDestination = Navigasi.Formulir.name,
            modifier = Modifier.padding(isiRuang)
        ) {
            // Rute untuk Formulir
            composable(route = Navigasi.Formulir.name) {
                FormIsian(
                    onSubmitBtnClick = { data ->
                        // Navigasi ke TampilanData dan sertakan data sebagai argumen di URL
                        navController.navigate(route = "${Navigasi.TampilanData.name}/$data")
                    }
                )
            }

            // Rute untuk TampilanData, dengan argumen dinamis bernama 'data'
            composable(
                route = "${Navigasi.TampilanData.name}/{data}",
                arguments = listOf(
                    navArgument("data") {
                        type = NavType.StringType
                        // Mengizinkan nilai null untuk menghindari crash jika data tidak ada
                        nullable = true
                    }
                )
            ) { backStackEntry ->
                // Ambil data dari argumen navigasi
                val data = backStackEntry.arguments?.getString("data") ?: "Data tidak ditemukan"

                TampilData(
                    data = data,
                    onBackBtnClick = {
                        // Kembali ke layar sebelumnya
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}