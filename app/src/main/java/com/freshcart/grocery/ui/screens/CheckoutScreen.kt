package com.freshcart.grocery.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.freshcart.grocery.navigation.Routes
import com.freshcart.grocery.ui.components.Base64Image
import com.freshcart.grocery.ui.theme.Green100
import com.freshcart.grocery.ui.theme.Green500
import com.freshcart.grocery.ui.theme.Surface
import com.freshcart.grocery.ui.theme.TextSecondary
import com.freshcart.grocery.viewmodel.CartViewModel
import com.freshcart.grocery.viewmodel.OrderState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(navController: NavController, cartViewModel: CartViewModel) {

    // Form state
    var name    by remember { mutableStateOf("") }
    var phone   by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    // Simple validation — all fields must be non-empty
    val isFormValid = name.isNotBlank() && phone.isNotBlank() && address.isNotBlank()

    // Collect order placement state
    val orderState by cartViewModel.orderState.collectAsState()
    val isLoading = orderState is OrderState.Loading

    // Snackbar for errors
    val snackbarHostState = remember { SnackbarHostState() }

    // React to state changes
    LaunchedEffect(orderState) {
        when (val state = orderState) {
            is OrderState.Success -> {
                // Cart already cleared inside ViewModel; navigate to confirmation
                navController.navigate(Routes.ORDER_CONFIRM) {
                    popUpTo(Routes.CART) { inclusive = true }
                }
                cartViewModel.resetOrderState()
            }
            is OrderState.Error -> {
                snackbarHostState.showSnackbar(state.message)
                cartViewModel.resetOrderState()
            }
            else -> { /* Idle / Loading — handled by UI below */ }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Checkout", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Green500
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = Color(0xFFB71C1C),
                    contentColor  = Color.White
                )
            }
        },
        containerColor = Color.White
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ── Delivery Details ──────────────────────────
            SectionHeader("Delivery Details")

            CheckoutTextField(
                value       = name,
                onValueChange = { name = it },
                label       = "Full Name",
                icon        = Icons.Default.Person
            )
            CheckoutTextField(
                value       = phone,
                onValueChange = { phone = it },
                label       = "Phone Number",
                icon        = Icons.Default.Phone,
                keyboardType = KeyboardType.Phone
            )
            CheckoutTextField(
                value       = address,
                onValueChange = { address = it },
                label       = "Delivery Address",
                icon        = Icons.Default.Home,
                singleLine  = false,
                minLines    = 3
            )

            // ── Payment Method ────────────────────────────
            SectionHeader("Payment Method")

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(4.dp),
                colors = CardDefaults.cardColors(containerColor = Green100),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.DeliveryDining,
                        contentDescription = null,
                        tint = Green500,
                        modifier = Modifier.size(28.dp)
                    )
                    Column {
                        Text(
                            text = "Cash on Delivery",
                            fontWeight = FontWeight.SemiBold,
                            color = Green500
                        )
                        Text(
                            text = "Pay when your order arrives",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }
            }

            // ── Order Items ────────────────────────────────
            SectionHeader("Order Items")

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(4.dp),
                colors = CardDefaults.cardColors(containerColor = Surface),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    cartViewModel.cartItems.forEach { cartItem ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .border(1.dp, Color(0xFFEEEEEE), RoundedCornerShape(6.dp))
                                    .background(Color.White),
                                contentAlignment = Alignment.Center
                            ) {
                                Base64Image(
                                    base64 = cartItem.product.imageBase64,
                                    modifier = Modifier.size(36.dp).clip(RoundedCornerShape(4.dp))
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = cartItem.product.name,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "Qty: ${cartItem.quantity}",
                                    color = TextSecondary,
                                    fontSize = 12.sp
                                )
                            }
                            Text(
                                text = "₹${cartItem.totalPrice.toInt()}",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                        HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = Color(0xFFF5F5F5))
                    }
                }
            }

            // ── Order Total Summary ───────────────────────
            SectionHeader("Order Total")

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(4.dp),
                colors = CardDefaults.cardColors(containerColor = Surface),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    TotalRow("Subtotal",     "₹${cartViewModel.subtotal.toInt()}")
                    TotalRow("Delivery Fee", "₹${cartViewModel.deliveryFee.toInt()}")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                    TotalRow(
                        label = "Total",
                        value = "₹${cartViewModel.total.toInt()}",
                        bold  = true
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Place Order Button ────────────────────────
            Button(
                onClick = {
                    if (!isLoading) {
                        cartViewModel.placeOrder(
                            customerName = name,
                            phone        = phone,
                            address      = address
                        )
                    }
                },
                enabled = isFormValid && !isLoading,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Green500,
                    disabledContainerColor = Color(0xFFBDBDBD)
                )
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White,
                        strokeWidth = 2.5.dp
                    )
                } else {
                    Text(
                        text = if (isFormValid) "Place Order 🎉" else "Fill all fields to continue",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ── Small helpers ─────────────────────────────────────────

@Composable
private fun SectionHeader(title: String) {
    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
}

@Composable
private fun CheckoutTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, null, tint = Green500) },
        singleLine = singleLine,
        minLines = minLines,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        shape = RoundedCornerShape(4.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Green500,
            focusedLabelColor  = Green500,
            unfocusedBorderColor = Color(0xFFE0E0E0)
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun TotalRow(label: String, value: String, bold: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = if (bold) Color.Black else TextSecondary,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            fontSize = if (bold) 16.sp else 14.sp
        )
        Text(
            text = value,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            fontSize = if (bold) 16.sp else 14.sp,
            color = if (bold) Green500 else Color.Black
        )
    }
}
