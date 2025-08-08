package com.nursingassistant.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.nursingassistant.R
import com.nursingassistant.domain.Breast
import java.util.*

@Composable
fun HomeScreen() {
    var currentFeeding by remember { mutableStateOf<com.nursingassistant.domain.Feeding?>(null) }
    var currentSleep by remember { mutableStateOf<com.nursingassistant.domain.Sleep?>(null) }
    var lastBreast by remember { mutableStateOf<com.nursingassistant.domain.Breast?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text("Ребёнок 1", style = MaterialTheme.typography.headlineMedium)

        Spacer(Modifier.height(32.dp))

        Row {
            Button(
                onClick = {
                    if (lastBreast != Breast.LEFT) {
                        currentFeeding = com.nursingassistant.domain.Feeding(
                            breast = Breast.LEFT,
                            startTime = Date().time
                        )
                        lastBreast = Breast.RIGHT
                    }
                },
                enabled = currentFeeding == null && lastBreast != Breast.LEFT,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(stringResource(R.string.left_breast))
            }

            Spacer(Modifier.width(16.dp))

            Button(
                onClick = {
                    if (lastBreast != Breast.RIGHT) {
                        currentFeeding = com.nursingassistant.domain.Feeding(
                            breast = Breast.RIGHT,
                            startTime = Date().time
                        )
                        lastBreast = Breast.LEFT
                    }
                },
                enabled = currentFeeding == null && lastBreast != Breast.RIGHT,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(stringResource(R.string.right_breast))
            }
        }

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                if (currentSleep == null) {
                    currentSleep = com.nursingassistant.domain.Sleep(startTime = Date().time)
                }
            },
            enabled = currentSleep == null,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text(stringResource(R.string.sleep))
        }

        Spacer(Modifier.height(32.dp))

        if (currentFeeding != null) {
            val duration by remember { mutableStateOf(System.currentTimeMillis() - currentFeeding!!.startTime) }
            Text("Кормление: ${formatDuration(duration)}")
            Button(onClick = { currentFeeding = null }) {
                Text(stringResource(R.string.stop))
            }
        }

        if (currentSleep != null) {
            val duration by remember { mutableStateOf(System.currentTimeMillis() - currentSleep!!.startTime) }
            Text("Сон: ${formatDuration(duration)}")
            Button(onClick = { currentSleep = null }) {
                Text(stringResource(R.string.stop))
            }
        }
    }
}

private fun formatDuration(ms: Long): String {
    val seconds = (ms / 1000) % 60
    val minutes = (ms / (1000 * 60)) % 60
    val hours = (ms / (1000 * 60 * 60))
    return "%02d:%02d:%02d".format(hours, minutes, seconds)
}