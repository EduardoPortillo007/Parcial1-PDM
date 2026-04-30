package com.example.parcialrepaso

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

@Composable
fun MiOrden(
    backStack: NavBackStack<NavKey>,
    pedidos: List<Producto>,
    onLimpiar: () -> Unit
) {
    val total = pedidos.sumOf { it.precio }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Mi Orden", fontSize = 24.sp, modifier = Modifier.padding(bottom = 16.dp))

        if (pedidos.isEmpty()) {
            Text("No hay productos en tu orden.")
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(pedidos) { producto ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(producto.nombre)
                        Text("$${producto.precio}")
                    }
                    HorizontalDivider()
                }
            }

            Text(
                text = "Total: $${total}",
                fontSize = 20.sp,
                modifier = Modifier.padding(vertical = 16.dp).align(Alignment.End)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { backStack.removeLastOrNull() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Regresar")
            }

            Button(
                onClick = {
                    onLimpiar()
                    backStack.removeLastOrNull()
                },
                modifier = Modifier.weight(1f),
                enabled = pedidos.isNotEmpty()
            ) {
                Text("Confirmar Orden")
            }
        }
    }
}