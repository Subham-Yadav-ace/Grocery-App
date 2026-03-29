package com.freshcart.grocery.ui.components

import android.graphics.BitmapFactory
import android.util.Base64
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale

/**
 * Renders a product image from a base64 string or data URI.
 *
 * Accepts both:
 *   - Full data URIs: "data:image/png;base64,iVBORw0..."
 *   - Plain base64 strings
 *
 * Shows a placeholder box if the string is blank or decoding fails.
 */
@Composable
fun Base64Image(
    base64: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Fit
) {
    // Strip the data URI prefix if present, then decode — memoised per string
    val bitmap = remember(base64) {
        try {
            val raw = if (base64.contains(",")) base64.substringAfter(",") else base64
            val bytes = Base64.decode(raw, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
        } catch (e: Exception) {
            null
        }
    }

    if (bitmap != null) {
        Image(
            bitmap       = bitmap.asImageBitmap(),
            contentDescription = null,
            modifier     = modifier,
            contentScale = contentScale
        )
    } else {
        // Placeholder
        Box(
            modifier          = modifier.background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment  = Alignment.Center
        ) {}
    }
}
