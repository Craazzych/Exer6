package com.example.task6

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                1
            )
        }

        setContent {
            TimerInputScreen { seconds ->
                startTimer(seconds)
            }
        }
    }

    private fun startTimer(seconds: Int) {
        val intent = Intent(this, BackgroundTimerService::class.java)
        intent.putExtra("seconds", seconds)
        startService(intent)
    }
}

@Composable
fun TimerInputScreen(onStart: (Int) -> Unit) {

    var input by remember { mutableStateOf("30") }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Секунды") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            val seconds = input.toIntOrNull() ?: 0
            onStart(seconds)
        }) {
            Text("Запустить таймер")
        }
    }
}