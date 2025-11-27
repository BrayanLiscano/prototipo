package com.example.ecommerapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.ecommerapp.model.Product
import kotlinx.coroutines.launch

@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun DetailScreen(product: Product, onBack: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { product.images.size })
    val scope = rememberCoroutineScope()
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = { onBack() }, modifier = Modifier.align(Alignment.Start)) {
            Text("Volver")
        }
        Spacer(Modifier.height(8.dp))
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        ) { page ->
            Image(
                painter = painterResource(id = product.images[page]),
                contentDescription = "Imagen de producto ${page + 1}",
                modifier = Modifier.fillMaxSize()
            )
        }
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            repeat(product.images.size) { i ->
                val selected = i == pagerState.currentPage
                Box(
                    Modifier
                        .padding(4.dp)
                        .size(if (selected) 10.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (selected) Color.Black else Color.Gray)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            product.images.forEachIndexed { index, imgRes ->
                Image(
                    painter = painterResource(id = imgRes),
                    contentDescription = "Miniatura",
                    modifier = Modifier
                        .size(48.dp)
                        .padding(4.dp)
                        .clip(CircleShape)
                        .clickable {
                            scope.launch { pagerState.scrollToPage(index) }
                        }
                        .background(if (pagerState.currentPage == index) Color.LightGray else Color.Transparent)
                )
            }
        }
        Spacer(Modifier.height(24.dp))
        Text(product.name, style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(4.dp))
        Text("${product.price} USD", style = MaterialTheme.typography.bodyLarge)
    }
}
