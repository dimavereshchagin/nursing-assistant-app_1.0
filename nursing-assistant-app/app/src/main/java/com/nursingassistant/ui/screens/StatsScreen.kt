package com.nursingassistant.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.nursingassistant.R
import com.nursingassistant.util.PdfExporter
import java.util.*

@Composable
fun StatsScreen(context: Context, feedings: List<com.nursingassistant.domain.Feeding>, sleeps: List<com.nursingassistant.domain.Sleep>) {
    var showExportToast by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Статистика", style = MaterialTheme.typography.headlineMedium)

        // График кормлений
        Text("Кормления за день", style = MaterialTheme.typography.titleMedium)
        BarChartView(feedings)

        // Прогресс сна
        val totalSleep = sleeps.sumOf { it.endTime?.minus(it.startTime) ?: 0L }
        val targetSleep = 14 * 60 * 60 * 1000 // 14 часов
        LinearProgressIndicator(
            progress = (totalSleep.toFloat() / targetSleep).coerceAtMost(1f),
            modifier = Modifier.fillMaxWidth()
        )
        Text("Сон: ${formatDuration(totalSleep)} из 14 ч")

        // Кнопка экспорта
        Button(
            onClick = {
                PdfExporter.exportToPdf(context, feedings, sleeps)
                showExportToast = true
            }
        ) {
            Text("Экспорт в PDF")
        }

        if (showExportToast) {
            Toast.makeText(context, "PDF сохранён в Документы", Toast.LENGTH_LONG).show()
            showExportToast = false
        }
    }
}

@Composable
fun BarChartView(feedings: List<com.nursingassistant.domain.Feeding>) {
    AndroidView(
        factory = { ctx ->
            BarChart(ctx).apply {
                description.text = "Кормления по времени"
                xAxis.axisMinimum = 0f
                xAxis.granularity = 1f
                xAxis.valueFormatter = object : com.github.mikephil.charting.formatter.ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return "${value.toInt()}:00"
                    }
                }
                animateY(1000)
            }
        },
        update = { chart ->
            val entries = feedings.groupBy { (Date(it.startTime).hours).toFloat() }
                .map { (hour, list) -> BarEntry(hour, list.size.toFloat()) }

            val set = BarDataSet(entries, "Количество").apply {
                color = androidx.core.content.ContextCompat.getColor(chart.context, R.color.primary)
            }

            chart.data = BarData(set)
            chart.invalidate()
        },
        modifier = Modifier.fillMaxWidth().height(300.dp)
    )
}

private fun formatDuration(ms: Long): String {
    val h = ms / 1000 / 60 / 60
    val m = (ms / 1000 / 60) % 60
    return "$h ч $m мин"
}