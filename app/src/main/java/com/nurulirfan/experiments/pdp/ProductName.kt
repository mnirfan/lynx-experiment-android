package com.nurulirfan.experiments.pdp

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em

@Composable
fun ProductName(modifier: Modifier = Modifier) {
    Row (
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "Kursi Kerja Nyaman",
            style = TextStyle(
                fontSize = 5.em,
            ),
            modifier = Modifier
                .semantics {
                    heading()
                }
                .weight(1f)
                .padding(end = 8.dp)
        )

        Box(
            Modifier
                .semantics {
                    role = Role.Switch
                    stateDescription = "Wishlisted"
                }
                .clickable(
                    onClick = {},
                    role = Role.Switch
                ),
        ) {
            Icon(
                imageVector = Icons.Filled.Favorite,
                contentDescription = "Remove from Wishlist",
                tint = Color.Red,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}