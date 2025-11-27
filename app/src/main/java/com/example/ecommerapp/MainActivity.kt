package com.example.ecommerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ecommerapp.model.Product
import com.example.ecommerapp.ui.screens.CatalogScreen
import com.example.ecommerapp.ui.screens.DetailScreen
import com.example.ecommerapp.ui.theme.EcommerAppTheme
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EcommerAppTheme {
                // Demo: lista de productos (fotos locales en drawable)
                val camisas = listOf(
                    Product(
                        "1",
                        "Camisa SuperDry",
                        200.0,
                        listOf(R.drawable.imagen_1)
                    ),
                    Product(
                        "2",
                        "Gorra Calvin",
                        1600.0,
                        listOf(R.drawable.imagen_2)
                    ),
                    Product(
                        "3",
                        "Buso Monastery",
                        1600.0,
                        listOf(R.drawable.imagen_3)
                    ),
                    Product(
                        "4",
                        "Zapatos Calvin",
                        50.0,
                        listOf(R.drawable.imagen_4)
                    ),
                    Product(
                        "5",
                        "Sudadera Chevignon",
                        1700.0,
                        listOf(R.drawable.imagen_5)
                    ),
                    Product(
                        "6",
                        "Reloj Guess",
                        1800.0,
                        listOf(R.drawable.imagen_6)
                    ),

                )
                var selectedProduct by remember { mutableStateOf<Product?>(null) }

                if (selectedProduct == null) {
                    CatalogScreen(products = camisas, onProductClick = { selectedProduct = it })
                } else {
                    DetailScreen(product = selectedProduct!!, onBack = { selectedProduct = null })
                }
            }
        }
    }
}
