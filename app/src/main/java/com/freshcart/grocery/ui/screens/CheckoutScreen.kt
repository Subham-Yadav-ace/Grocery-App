package com.freshcart.grocery.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.freshcart.grocery.navigation.Routes
import com.freshcart.grocery.ui.theme.Green100
import com.freshcart.grocery.ui.theme.Green500
import com.freshcart.grocery.ui.theme.Surface
import com.freshcart.grocery.ui.theme.TextSecondary
import com.freshcart.grocery.viewmodel.CartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(navController: NavController, cartViewModel: CartViewModel) {

    // Form state
    var name    by remember { mutableStateOf("") }
    var phone   by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    // Simple validation — all fields must be non-empty
    val isFormValid = name.isNotBlank() && phone.isNotBlank() && address.isNotBlank()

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
                    cartViewModel.clearCart()
                    navController.navigate(Routes.ORDER_CONFIRM) {
                        // Remove Cart + Checkout from back-stack
                        popUpTo(Routes.CART) { inclusive = true }
                    }
                },
                enabled = isFormValid,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Green500,
                    disabledContainerColor = Color(0xFFBDBDBD)
                )
            ) {
                Text(
                    text = if (isFormValid) "Place Order 🎉" else "Fill all fields to continue",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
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
