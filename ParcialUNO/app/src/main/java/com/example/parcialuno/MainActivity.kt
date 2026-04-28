package com.example.parcialuno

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
import com.example.parcialuno.ui.theme.ParcialUNOTheme
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedCard
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.text.style.TextAlign
import coil.compose.AsyncImage
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ParcialUNOTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Pantalla01(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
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
fun Pantalla01(modifier: Modifier){

    val pupusaImg = "https://comedera.com/wp-content/uploads/sites/9/2023/05/Pupusas-de-quesoshutterstock_1803502444.jpg"
    val cafeImg = "https://i.blogs.es/139e0f/cafe-americano2/840_560.jpeg"
    val chocoImg = "https://cocinaconcoqui.com/wp-content/uploads/2025/12/chocolate-calientecasero-500x500.jpg"
    val cocaImg = "https://d23esi1h40dfmi.cloudfront.net/wpcontent/uploads/2025/08/01124509/00732.jpg"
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


    Column(modifier = Modifier.fillMaxSize().padding(25.dp))
    {
        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        ){
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa queso",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa de frijol y queso",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa revuelta",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa de chicharron",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa de loroco con queso",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa de ayote",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa de Espinaca",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = pupusaImg,
                    contentDescription = "Imagen de pupusas generica"
                )
                Text(
                    text = "Pupa de jalapeño con queso",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = cafeImg,
                    contentDescription = "Imagen de cafe generica"
                )
                Text(
                    text = "Cafe",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }


        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = chocoImg,
                    contentDescription = "Imagen de choco generica"
                )
                Text(
                    text = "Chocolate",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }


        OutlinedCard(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
            border = BorderStroke(1.dp, Color.Black),
            modifier = Modifier
                .size(width = 340.dp, height = 130.dp)
        )
        {
            Box(modifier = Modifier.padding(20.dp))
            {
                AsyncImage(
                    model = cocaImg,
                    contentDescription = "Imagen de coca generica"
                )
                Text(
                    text = "Chocolate",
                    modifier = Modifier.padding(10.dp),
                    fontSize = 20.sp

                )

            }
        }

    }
}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ParcialUNOTheme {
        Pantalla01(Modifier)
    }
}