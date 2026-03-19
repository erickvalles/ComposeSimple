package com.example.composesimple.ui.composables


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.composesimple.data.Articulo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(){
    val articulos = remember { mutableStateListOf<Articulo>() }

    var mostrarDialogo by remember { mutableStateOf(false) }
    var nombreTemporal by remember { mutableStateOf("") }
    var precioTemporal by remember { mutableFloatStateOf(0.0f) }

    if(mostrarDialogo){
        AlertDialog(
            onDismissRequest = {mostrarDialogo = false},
            title = { Text("Agregar nuevo artículo") },
            text = {
                Column(modifier = Modifier.size(200.dp)) {
                    TextField(
                        value = nombreTemporal,
                        onValueChange = {nombreTemporal = it}
                    )
                    TextField(
                        value = precioTemporal.toString(),
                        onValueChange = {precioTemporal = it.toFloat()}
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        articulos.add(Articulo(nombre=nombreTemporal,precio=precioTemporal))
                        mostrarDialogo = false
                        nombreTemporal = ""
                        precioTemporal = 0.0f
                    }
                ){
                    Text("Agregar")
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(title = {Text("Mi lista de compras")})
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {mostrarDialogo=true}) {
                Icon(Icons.Default.Add, contentDescription = "Agregar producto")
            }
        }
    ) { padding ->

        LazyColumn(
            contentPadding = padding,
            modifier = Modifier.fillMaxSize()
        ) {
            items(articulos.size){i->
                TarjetaArticulo(articulos[i])
            }
        }

    }


}