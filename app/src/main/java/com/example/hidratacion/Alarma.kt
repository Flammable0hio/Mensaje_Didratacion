package com.example.hidratacion

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.Worker
import androidx.work.WorkerParameters

class Alarma(context: Context, params: WorkerParameters) : Worker(context, params) {

    override fun doWork(): Result {
        mostrarNotificacion()
        return Result.success()
    }

    private fun mostrarNotificacion() {
        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channelId = "hydration_channel"


        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Recordatorios de hidratación",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Recordatorio para beber agua"
            }
            manager.createNotificationChannel(channel)
        }


        val notificacion = NotificationCompat.Builder(applicationContext, channelId)
            .setSmallIcon(android.R.drawable.ic_menu_report_image)
            .setContentTitle("¡Es hora de beber agua!")
            .setContentText("Tómate un vaso de agua para mantenerte hidratado.")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        manager.notify(1, notificacion)
    }
}