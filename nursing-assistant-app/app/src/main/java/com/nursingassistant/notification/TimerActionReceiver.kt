package com.nursingassistant.notification

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class TimerActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val notificationManager = NotificationManager(context)
        notificationManager.hideActiveTimer()
        // Здесь можно отправить событие в ViewModel
        Log.d("TimerAction", "Остановлено уведомление")
    }
}