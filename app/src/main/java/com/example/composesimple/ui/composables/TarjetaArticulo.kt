package com.example.composesimple.ui.composables

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.composesimple.data.Articulo

@Composable
fun TarjetaArticulo(articulo: Articulo){
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp)
    ) {
        Row() {
            Text(
                text = articulo.nombre,
                modifier = Modifier.padding(16.dp).weight(3f),
                style = MaterialTheme.typography.headlineLarge,

            )
            Text(
                text = $$"$ $${articulo.precio.toString()}",
                modifier = Modifier.padding(16.dp).weight(1f),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Green
            )
        }
    }
}