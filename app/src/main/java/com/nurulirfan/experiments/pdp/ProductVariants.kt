package com.nurulirfan.experiments.pdp

import androidx.compose.runtime.Composable

interface VariantItem {
    val variantName: String
    val optionID: String
}

@Composable
fun ProductVariants(
    variants: List<VariantItem>,
    onVariantSelected: (VariantItem) -> Unit
) {

}