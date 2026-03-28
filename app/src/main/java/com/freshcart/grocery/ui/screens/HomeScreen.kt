package com.freshcart.grocery.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.freshcart.grocery.data.popularProducts
import com.freshcart.grocery.data.sampleCategories
import com.freshcart.grocery.data.sampleProducts
import com.freshcart.grocery.navigation.Routes
import com.freshcart.grocery.ui.components.CategoryCard
import com.freshcart.grocery.ui.components.ProductCard
import com.freshcart.grocery.ui.components.SearchBar
import com.freshcart.grocery.ui.theme.Green500
import com.freshcart.grocery.ui.theme.Orange500
import com.freshcart.grocery.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, cartViewModel: CartViewModel) {

    // Search query state — local to this screen
    var searchQuery by remember { mutableStateOf("") }

    // Filter products based on search query
    val displayedProducts = remember(searchQuery) {
        if (searchQuery.isBlank()) popularProducts
        else sampleProducts.filter {
            it.name.contains(searchQuery, ignoreCase = true) ||
            it.category.contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        // ── Top App Bar ──────────────────────────────────
        topBar = {
            TopAppBar(
                title = {
                    Row {
                        Text(
                            text = "🛒 ",
                            fontSize = 20.sp
                        )
                        Text(
                            text = "FreshCart",
                            fontWeight = FontWeight.Bold,
                            color = Green500
                        )
                    }
                },
                actions = {
                    // Cart icon with badge showing item count
                    IconButton(onClick = { navController.navigate(Routes.CART) }) {
                        BadgedBox(
                            badge = {
                                if (cartViewModel.itemCount > 0) {
                                    Badge(containerColor = Orange500) {
                                        Text(
                                            text = cartViewModel.itemCount.toString(),
                                            color = Color.White,
                                            fontSize = 10.sp
                                        )
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Cart",
                                tint = Green500
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = Color.White
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {

            // ── Search Bar ───────────────────────────────
            item {
                SearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it }
                )
            }

            // ── Promo Banner ─────────────────────────────
            if (searchQuery.isBlank()) {
                item {
                    PromoBanner()
                }
            }

            // ── Categories Row ───────────────────────────
            if (searchQuery.isBlank()) {
                item {
                    SectionTitle("Categories")
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(sampleCategories) { category ->
                            CategoryCard(
                                category = category,
                                onClick = {
                                    navController.navigate(Routes.productList(category.name))
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // ── Products Section Title ───────────────────
            item {
                SectionTitle(
                    title = if (searchQuery.isBlank()) "Popular Items" else "Search Results"
                )
            }

            // ── 2-Column Product Grid (fixed height rows) ─
            // LazyVerticalGrid cannot be nested in LazyColumn directly,
            // so we chunk the products and display them in rows manually
            val chunked = displayedProducts.chunked(2)
            items(chunked) { rowItems ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { product ->
                        ProductCard(
                            product = product,
                            onAddToCart = { cartViewModel.addToCart(it) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    // If odd number of items, fill remaining space
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

// ── Reusable section title ────────────────────────────────
@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
    )
}

// ── Promo Banner ─────────────────────────────────────────
@Composable
private fun PromoBanner() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 7.dp)
            .height(106.dp),
        shape = RoundedCornerShape(2.dp),
        colors = CardDefaults.cardColors(containerColor = Green500),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Free Delivery",
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    letterSpacing = (-0.3).sp
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "On first order above ₹299",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.88f),
                    lineHeight = 16.sp
                )
            }
            Text(text = "🛵", fontSize = 38.sp)
        }
    }
}
