package com.example.parcialrepaso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.parcialrepaso.ui.theme.ParcialrepasoTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParcialrepasoTheme {
                    val backStack = rememberNavBackStack(Screens.Principal)
                    var pedidos by remember { mutableStateOf(listOf<Producto>()) }
                    NavDisplay(
                        backStack = backStack,
                        entryProvider = entryProvider {
                            entry<Screens.Principal> {
                                Pantalla(backStack, pedidos, onAgregarProducto = { pedidos = pedidos.plus(it) })
                            }
                            entry<Screens.MiOrden> {
                                MiOrden(backStack, pedidos, onLimpiar = { pedidos = emptyList() })
                            }
                        }
                    )

            }
        }
    }
}

@Serializable
sealed class Screens : NavKey {
    @Serializable
    data object Principal : Screens()
    @Serializable
    data object MiOrden : Screens()
}

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val imagenUrl: String,
    val tipo: TipoProducto
)

enum class TipoProducto {
    PUPUSA,
    BEBIDA
}

@Composable
fun Pantalla(backStack: NavBackStack<NavKey>,
             pedidos: List<Producto>,
             onAgregarProducto: (Producto) -> Unit
) {
    var Orden by remember { mutableStateOf(listOf<Producto>()) }


    val pupusaImg = "https://comedera.com/wp-content/uploads/sites/9/2023/05/Pupusas-de-queso-shutterstock_1803502444.jpg"
    val cafeImg = "https://i.blogs.es/139e0f/cafe-americano2/840_560.jpeg"
    val chocoImg = "https://cocinaconcoqui.com/wp-content/uploads/2025/12/chocolate-caliente-casero-500x500.jpg"
    val cocaImg = "https://d23esi1h40dfmi.cloudfront.net/wp-content/uploads/2025/08/01124509/00732.jpg"

    val menu = listOf(
        Producto(1, "Pupusa de queso", 0.75, pupusaImg, TipoProducto.PUPUSA),
        Producto(2, "Pupusa de frijol con queso", 0.75, pupusaImg, TipoProducto.PUPUSA),
        Producto(3, "Pupusa revuelta", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(4, "Pupusa de chicharrón", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(5, "Pupusa de loroco con queso", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(6, "Pupusa de ayote", 0.75, pupusaImg, TipoProducto.PUPUSA),
        Producto(7, "Pupusa de espinaca", 0.85, pupusaImg, TipoProducto.PUPUSA),
        Producto(8, "Pupusa de jalapeño con queso", 1.00, pupusaImg, TipoProducto.PUPUSA),
        Producto(9, "Café", 1.00, cafeImg, TipoProducto.BEBIDA),
        Producto(10, "Chocolate", 1.50, chocoImg, TipoProducto.BEBIDA),
        Producto(11, "Coca-Cola", 1.25, cocaImg, TipoProducto.BEBIDA)
    )

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        items(menu) { producto ->
            OutlinedCard(
                onClick = { onAgregarProducto(producto)  },
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(producto.imagenUrl)
                            .crossfade(true)
                            .build(),
                        contentDescription = producto.nombre,
                        modifier = Modifier.fillMaxWidth().height(200.dp),
                        contentScale = ContentScale.Crop
                    )
                    Text(text = producto.nombre, modifier = Modifier.padding(top = 8.dp))
                    Text(text = "$${producto.precio}", modifier = Modifier.padding(top = 4.dp))
                }
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize().padding(30.dp)) {
        Button(
            onClick = { backStack.add(Screens.MiOrden) },
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Text("Ver Mi Orden (${Orden.size})")
        }
    }
}

fun contar(){


}
