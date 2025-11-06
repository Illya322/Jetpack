package com.example.firstappfront

import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import androidx.compose.material3.CircularProgressIndicator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview

//mis imports
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
//imports para el fondo
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstappfront.interfaces.RetrofitInstance


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //todo lo que ponga aqui lo renderiza para la pantalla de android
            WindowDAN()

        }
    }
}

@Composable
fun WindowDAN() {
    // Estados para temperatura y humedad
    var temperatura by remember { mutableStateOf(0f) }
    var humedad by remember { mutableStateOf(0f) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    // Cargar datos al iniciar
    LaunchedEffect(Unit) {
        try {
            val response = RetrofitInstance.api.getWeather()
            temperatura = response.current.temperature_2m
            humedad = response.current.relative_humidity_2m
            isLoading = false
        } catch (e: Exception) {
            error = "Error al cargar datos: ${e.message}"
            isLoading = false
        }
    }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF3177AD),
                        Color(0xFF122A16)
                    )
                )
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Cabeza()

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color.White)
                }
            }
            error != null -> {
                Text(
                    text = error!!,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            }
            else -> {
                Cuerpo(temperatura = temperatura, humedad = humedad)
            }
        }
    }

}
@Composable
fun Cabeza(){
    Box(
        modifier = Modifier
            .fillMaxWidth() // Cambiar a fillMaxWidth en lugar de fillMaxSize
            .wrapContentHeight()
    ) {
        Titulo("Bienvenido", "Illia")
    }
}

@Composable
fun Cuerpo(temperatura: Float, humedad: Float) {
    Box(
        modifier = Modifier
            .fillMaxWidth() // Cambiar a fillMaxWidth
            .wrapContentHeight()
            .padding(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Tarjeta de Temperatura
            WeatherCard(
                icon = Icons.Default.Thermostat,
                value = "$temperatura°C",
                label = "Temperatura",
                gradientColors = listOf(
                    Color(0xFFFF6B6B),
                    Color(0xFFFF8E53)
                ),
                modifier = Modifier.weight(1f)
            )

            // Tarjeta de Humedad
            WeatherCard(
                icon = Icons.Default.WaterDrop,
                value = "$humedad%",
                label = "Humedad",
                gradientColors = listOf(
                    Color(0xFF4ECDC4),
                    Color(0xFF44A8FF)
                ),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun WeatherCard(
    icon: ImageVector,
    value: String,
    label: String,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(20.dp)
            ),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = gradientColors
                    )
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )

                Text(
                    text = value,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Text(
                    text = label,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.White.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
fun Titulo(titulo: String,nombre: String){
    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp)
        .shadow(
            elevation = 4.dp,
            shape = RoundedCornerShape(12.dp)
        )
        .background(
            color = Color(0xFFA8DAA7), // Color amarillo post-it
            shape = RoundedCornerShape(12.dp)
        )
        .padding(16.dp), // Padding interno
        verticalAlignment = Alignment.CenterVertically

    ){
        Image(painter = painterResource(
            R.drawable.ic_launcher_foreground),
            "mi imagen",
            modifier = Modifier
                // Set image size to 40 dp
                .size(40.dp)
                // Clip image to be shaped as a circle
                .clip(CircleShape)
        )

        Column {
            Text(titulo)
            Text(nombre)
        }
    }
}

@Preview
@Composable
fun PreViewAndroid(){
    WindowDAN()
}

