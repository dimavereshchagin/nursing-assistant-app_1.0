package com.nursingassistant.util

import android.content.Context
import android.graphics.pdf.PdfDocument
import android.os.Environment
import android.util.Log
import androidx.core.content.ContextCompat
import com.nursingassistant.R
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object PdfExporter {

    fun exportToPdf(context: Context, feedings: List<com.nursingassistant.domain.Feeding>, sleeps: List<com.nursingassistant.domain.Sleep>) {
        val document = PdfDocument()
        val paint = android.graphics.Paint()

        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create() // A4
        val page = document.startPage(pageInfo)

        var y = 50f
        page.canvas.drawText(context.getString(R.string.app_name), 50f, y, paint)

        y += 50f
        page.canvas.drawText("Отчёт за ${SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()).format(Date())}", 50f, y, paint)

        y += 50f
        page.canvas.drawText("Кормления:", 50f, y, paint)
        y += 30f
        feedings.take(20).forEach {
            val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(it.startTime))
            page.canvas.drawText("• $time — ${it.breast.name.lowercase().replaceFirstChar { c -> c.uppercase() }}", 70f, y, paint)
            y += 25f
            if (y > 800) {
                document.finishPage(page)
                y = 50f
                document.startPage(pageInfo)
            }
        }

        y += 50f
        page.canvas.drawText("Сон:", 50f, y, paint)
        y += 30f
        sleeps.take(20).forEach {
            val start = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(it.startTime))
            val end = it.endTime?.let { t -> SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(t)) } ?: "активно"
            page.canvas.drawText("• $start — $end", 70f, y, paint)
            y += 25f
            if (y > 800) {
                document.finishPage(page)
                y = 50f
                document.startPage(pageInfo)
            }
        }

        document.finishPage(page)

        try {
            val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
            val file = File(dir, "NursingReport_${System.currentTimeMillis()}.pdf")
            document.writeTo(FileOutputStream(file))
            document.close()
            Log.d("PDF", "Сохранено: ${file.absolutePath}")
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}