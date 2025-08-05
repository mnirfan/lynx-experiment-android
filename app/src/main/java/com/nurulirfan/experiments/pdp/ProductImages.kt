package com.nurulirfan.experiments.pdp

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import coil3.compose.AsyncImage

@Composable
fun ProductImages(modifier: Modifier = Modifier) {
    Box (
        modifier = modifier
            .fillMaxWidth()
    ){
        AsyncImage(
            model = "https://images.tokopedia.net/img/cache/700/VqbcmM/2023/10/25/878ca84b-7e90-4f35-b220-f16c84f5769f.jpg.webp?ect=4g",
            contentDescription = "Foto Produk",
            modifier = Modifier.fillMaxWidth().semantics {
                heading()
            },
        )
    }
}