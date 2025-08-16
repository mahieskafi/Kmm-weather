package com.maddie.weatherkmm


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.maddie.weather.model.WeatherInfo
import com.maddie.weather.viewmodel.AndroidWeatherViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun WeatherScreen() {
    val viewModel: AndroidWeatherViewModel = koinViewModel()
    var city by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val weather by viewModel.weather.collectAsState()
    var showResult by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    if (showResult && weather != null) {
        WeatherResultScreen(
            info = weather!!,
            onBack = { showResult = false }
        )
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF90CAF9), Color(0xFF1565C0))
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .padding(horizontal = 32.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Enter city name",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("City") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White.copy(alpha = 0.1f))
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        errorMessage = null
                        isLoading = true
                        try {
                            viewModel.fetchWeather(city)
                        } catch (e: Exception) {
                            errorMessage = e.localizedMessage ?: "Unknown error"
                            isLoading = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !isLoading
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            modifier = Modifier.size(24.dp)
                        )
                    } else {
                        Text("Get Weather")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                if (weather != null) {
                    isLoading = false
                    showResult = true
                }
                errorMessage?.let {
                    Text("Error: $it", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherResultScreen(info: WeatherInfo, onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = when (info.description.lowercase()) {
                        in listOf("clear sky", "sunny") -> listOf(Color(0xFFFFE082), Color(0xFFBA68C8))
                        in listOf("few clouds", "scattered clouds", "broken clouds", "cloudy") -> listOf(Color(0xFF81D4FA), Color(0xFFBA68C8))
                        in listOf("rain", "shower rain", "light rain", "moderate rain", "thunderstorm") -> listOf(Color(0xFF283E51), Color(0xFF485563))
                        else -> listOf(Color(0xFF90CAF9), Color(0xFFBA68C8))
                    }
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WeatherInfoView(info)
        }
    }
}

@Composable
fun WeatherInfoView(info: WeatherInfo) {
    val calendar = java.util.Calendar.getInstance()
    val dateStr = android.text.format.DateFormat.format("EEEE, d'th' MMMM", calendar).toString()
    val timeStr = android.text.format.DateFormat.format("h:mma", calendar).toString().lowercase()

    // Determine background gradient and icon based on weather status
    val bgIconPair: Pair<List<Color>, Int> = when (info.description.lowercase()) {
        in listOf("clear sky", "sunny") ->
            Pair(listOf(Color(0xFFFFE082), Color(0xFFBA68C8)), R.drawable.ic_weather_sunny)
        in listOf("few clouds", "scattered clouds", "broken clouds", "cloudy") ->
            Pair(listOf(Color(0xFF81D4FA), Color(0xFFBA68C8)), R.drawable.ic_weather_cloudy)
        in listOf("rain", "shower rain", "light rain", "moderate rain", "thunderstorm") ->
            Pair(listOf(Color(0xFF283E51), Color(0xFF485563)), R.drawable.ic_weather_rainy)
        else ->
            Pair(listOf(Color(0xFF90CAF9), Color(0xFFBA68C8)), R.drawable.ic_weather_cloudy)
    }
    val bgColors = bgIconPair.first
    val iconRes = bgIconPair.second

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(bgColors)
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(dateStr, fontSize = 18.sp, textAlign = TextAlign.Center, color = Color.White)
            Text(timeStr, fontSize = 36.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color.White)
            Text(info.cityName, fontSize = 18.sp, textAlign = TextAlign.Center, color = Color.White)
            Spacer(modifier = Modifier.height(60.dp))
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = "Weather Icon",
                modifier = Modifier.size(120.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text("${info.temperature.toInt()}°", fontSize = 64.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color.White)
        }
    }
}
