package com.nurulirfan.experiments

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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

    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Lynx Experiments",
            modifier = Modifier
                .padding(bottom = 24.dp)
                .align(Alignment.CenterHorizontally)
                .semantics {
                    heading()
                },
            fontWeight = FontWeight.Bold,
            fontSize = 8.em,

        )

        Button(
            modifier = Modifier.padding(end = 8.dp),
            onClick = { clickOpenForm(context) }
        ) {
            Text("Open Accessible Form")
        }

        Button(
            modifier = Modifier.padding(end = 8.dp),
            onClick = {
                LynxNetworkBundle.start(context, "https://unpkg.com/@lynx-example/hello-world/dist/main.lynx.bundle")
            }
        ) {
            Text("Load Remote Lynx Bundle")
        }
    }
}