package com.example.gurujiastro.core.presentation.uiCommponents

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import com.example.gurujiastro.R

fun Notification(otp: String, context: Context) {
    val channalId = "otp_channal"
    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            channalId,
            "OTP", NotificationManager.IMPORTANCE_HIGH
        )
        manager.createNotificationChannel(channel)
    }
    val notification = NotificationCompat.Builder(context, channalId)
        .setContentTitle("OTP $otp")
        .setContentText("Your otp is $otp")
        .setSmallIcon(R.drawable.logo)
        .build()

    manager.notify(1, notification)


}