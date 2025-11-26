package com.carlos.ud3_ac2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.carlos.ud3_ac2.ui.theme.UD3_AC2Theme
import androidx.activity.compose.setContent
import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LayoutFilasColumnas()
        }
    }
}

@Composable
fun LayoutFilasColumnas() {

    val textos = listOf("Texto 1", "Texto 2", "Texto 3", "Texto 4")
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)

    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(40.dp)
        ) {

            // Bloque superior: FILAS
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(text = "Filas", fontSize = 20.sp)

                repeat(4) {
                    Row (
                        horizontalArrangement = Arrangement.spacedBy(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        textos.forEach { texto ->
                            Text(text = texto, fontSize = 16.sp)
                        }
                    }
                }
            }

            // Bloque inferior: COLUMNAS
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(text = "Columnas", fontSize = 20.sp)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    repeat(4) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(20.dp),
                            modifier = Modifier.weight(1f) // columnas proporcionadas
                        ) {
                            textos.forEach { texto ->
                                Text(text = texto, fontSize = 16.sp)
                            }
                        }
                    }
                }
            }
        }

    }


}