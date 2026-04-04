package com.freshcart.grocery.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.freshcart.grocery.model.Product
import com.freshcart.grocery.ui.theme.DividerGray
import com.freshcart.grocery.ui.theme.Green500
import com.freshcart.grocery.ui.theme.Orange500
import com.freshcart.grocery.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductCard(
    product: Product,
    onAddToCart: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedMultiplier by remember { mutableIntStateOf(1) }

    val currentWeight = formatQuantity(product.weight, selectedMultiplier)
    val currentPrice = product.price * selectedMultiplier

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, DividerGray),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(11.dp)) {

            // Product image (rendered from base64)
            Base64Image(
                base64 = product.imageBase64,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(70.dp)
                    .padding(bottom = 3.dp)
            )

            // Product name
            Text(
                text = product.name,
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Weight Dropdown
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = it }
            ) {
                Row(
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                        .border(1.dp, DividerGray, RoundedCornerShape(4.dp))
                        .padding(horizontal = 6.dp, vertical = 4.dp)
                        .clickable { expanded = true },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(currentWeight, fontSize = 12.sp, color = TextSecondary)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null, modifier = Modifier.size(16.dp))
                }
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    modifier = Modifier.background(Color.White)
                ) {
                    (1..5).forEach { multiplier ->
                        DropdownMenuItem(
                            text = { Text(formatQuantity(product.weight, multiplier), fontSize = 14.sp) },
                            onClick = {
                                selectedMultiplier = multiplier
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(7.dp))

            // Price + Add button row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "₹${currentPrice.toInt()}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Orange500
                )
                FilledIconButton(
                    onClick = { onAddToCart(product.copy(price = currentPrice, weight = currentWeight)) },
                    modifier = Modifier.size(30.dp),
                    shape = RoundedCornerShape(2.dp),
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = Green500,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add ${product.name} to cart",
                        modifier = Modifier.size(17.dp)
                    )
                }
            }
        }
    }
}

private fun formatQuantity(baseWeight: String, multiplier: Int): String {
    if (multiplier == 1) return baseWeight
    val regex = Regex("^(\\d+)\\s*(.*)$")
    val match = regex.find(baseWeight.trim())
    if (match != null) {
        val numStr = match.groupValues[1]
        val suffix = match.groupValues[2]
        val baseNum = numStr.toIntOrNull() ?: 1
        return "${baseNum * multiplier} $suffix".trim()
    }
    return "$multiplier x $baseWeight"
}
