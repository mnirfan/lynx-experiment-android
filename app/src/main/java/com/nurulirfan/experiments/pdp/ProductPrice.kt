package com.nurulirfan.experiments.pdp

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em

@Composable
fun ProductPrice(modifier: Modifier = Modifier) {
    Row (
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.Bottom,
    ) {
        Text(
            text = "Rp15.000",
            style = TextStyle(
                fontSize = 6.em,
            ),
            modifier = Modifier.semantics {
                contentDescription = "Harga Rp15.000"
                heading()
            }.padding(end = 8.dp)
        )

        Text(
            text = "Rp20.000",
            style = TextStyle(
                textDecoration = TextDecoration.LineThrough,
                fontSize = 5.em
            ),
            modifier = Modifier.semantics {
                contentDescription = "Sebelum promo Rp20.000"
            }.padding(end = 8.dp)
        )

        Text (
            text = "25%",
            style = TextStyle(
                color = Color.Red,
                fontSize = 5.em
            ),
            modifier = Modifier.semantics {
                contentDescription = "Potongan 25%"
            }
        )
    }
}