package com.example.ecommerapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ecommerapp.model.Product
import com.example.ecommerapp.ui.components.BottomBar

@Composable
fun CatalogScreen(products: List<Product>, onProductClick: (Product) -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }
    Scaffold(
        bottomBar = {
            BottomBar(selectedIndex = selectedTab, onTabSelected = { selectedTab = it })
        }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            Text(
                text = "SHIRTS",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(16.dp)
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                contentPadding = PaddingValues(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(products) { product ->
                    Card(
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                            .clickable { onProductClick(product) }
                    ) {
                        Column(Modifier.padding(8.dp)) {
                            Image(
                                painter = painterResource(id = product.images.first()),
                                contentDescription = product.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(120.dp)
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(product.name, style = MaterialTheme.typography.bodyLarge)
                            Text("${product.price} USD", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
