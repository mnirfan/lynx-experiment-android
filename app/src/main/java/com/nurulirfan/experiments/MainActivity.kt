package com.nurulirfan.experiments

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import com.nurulirfan.experiments.ui.theme.LynxExperimentsTheme

data class MenuItem(
    val label: String,
    val onClick: () -> Unit
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LynxExperimentsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Navigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

fun clickOpenForm (context: Context) {
    val url = "main.lynx.bundle"
    if (url.isNotEmpty()) {
        LynxFormDemo.start(context, url)
    } else {
        Toast.makeText(context, "Please modify url", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun Navigation (modifier: Modifier = Modifier) {
    val context = LocalContext.current

    val menuItems = listOf(
        MenuItem(
            label = "Open Lynx Accessible Form",
            onClick = { clickOpenForm(context) }
        ),
        MenuItem(
            label = "Load Remote Lynx Bundle",
            onClick = {
                LynxNetworkBundle.start(context, "https://unpkg.com/@lynx-example/hello-world/dist/main.lynx.bundle")
            }
        ),
        MenuItem(
            label = "Open Lynx Bundle from URL",
            onClick = {
                val intent = Intent(context, OpenLynxURLBottomSheet::class.java)
                context.startActivity(intent)
            }
        ),
        MenuItem(
            label = "Open Native Accessibility Test Page",
            onClick = {
                val intent = Intent(context, TestNativeAccessibility::class.java)
                context.startActivity(intent)
            }
        )
    )

    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .scrollable(
                state = rememberScrollState(),
                orientation = Orientation.Vertical
            )
    ) {
        Text(
            text = "Experiments",
            modifier = Modifier
                .padding(bottom = 28.dp)
                .align(Alignment.CenterHorizontally)
                .semantics {
                    heading()
                },
            fontWeight = FontWeight.Bold,
            fontSize = 8.em,

        )

        LazyColumn (
            modifier = Modifier.fillMaxSize()
        ) {
            items(menuItems.size) { menu ->
                ListItem(
                    headlineContent = {
                        Text(text = menuItems[menu].label)
                    },
                    modifier = Modifier.clickable {
                        menuItems[menu].onClick()
                    }
                )
                HorizontalDivider()
            }
        }
    }
}