package com.example.wheaterapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WeatherScreen() {
    val backgroundGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFA0B5EB),
            Color(0xFFEA52F8),
            Color(0xFF0066FF)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = backgroundGradient)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text("El Salvador", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text("25°C", color = Color.White, fontSize = 56.sp, fontWeight = FontWeight.Bold)
            Text("Soleado", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)

            Spacer(modifier = Modifier.height(16.dp))

            SectionLabel("PRONÓSTICO POR HORAS")

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.Transparent),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    HourItem("Ahora", "☀️", "25°")
                    HourItem("14:00", "☀️", "26°")
                    HourItem("16:00", "🌥️", "24°")
                    HourItem("18:00", "🌥️", "22°")
                    HourItem("20:00", "🌙", "20°")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("DETALLES", color = Color.White)

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                        DetailItem("Humedad", "65%")
                        DetailItem("Viento", "12 km/h")
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                        DetailItem("Presión", "1012 hPa")
                        DetailItem("UV", "5")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 ESTE ES EL CAMBIO IMPORTANTE
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // 👈 hace que se estire hasta abajo
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.SpaceEvenly // 👈 distribuye bonito
                ) {
                    WeekDayItem("Lun", "☀️", "28°", "22°")
                    WeekDayItem("Mar", "⛅", "27°", "21°")
                    WeekDayItem("Mié", "🌧️", "26°", "20°")
                    WeekDayItem("Jue", "⛅", "25°", "19°")
                    WeekDayItem("Vie", "🌦️", "24°", "18°")
                }
            }
        }
    }
}

@Composable
fun SectionLabel(text: String) {
    Text(text, color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
}

@Composable
fun HourItem(hour: String, icon: String, temp: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(hour, color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
        Text(icon, fontSize = 20.sp)
        Text(temp, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column {
        Text(label, color = Color.White.copy(alpha = 0.6f), fontSize = 12.sp)
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun WeekDayItem(day: String, icon: String, high: String, low: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(day, color = Color.White)
        Text(icon)
        Text("$high / $low", color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Preview
@Composable
fun PreviewScreen() {
    WeatherScreen()
}