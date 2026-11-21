package com.example.pz8_galli_pr25107

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pz8_galli_pr25107.ui.theme.PZ8GalliPr25107Theme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PZ8GalliPr25107Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {

    var currentTime by remember { mutableStateOf("") }
    var currentDate by remember { mutableStateOf("") }


    LaunchedEffect(Unit) {
        while (true) {
            val now = Calendar.getInstance()


            currentTime = SimpleDateFormat("HH:mm:ss", Locale("ru")).format(now.time)


            currentDate = SimpleDateFormat("d MMMM yyyy", Locale("ru")).format(now.time)

            delay(1000L) // Пауза 1 секунда
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = currentTime,
            style = MaterialTheme.typography.titleLarge.copy(
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold
            ),
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = currentDate,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontSize = 24.sp
            ),
            color = MaterialTheme.colorScheme.secondary
        )
    }
}