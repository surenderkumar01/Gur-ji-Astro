//package com.example.gurujiastro.core
//
//import android.app.Notification
//import android.app.NotificationChannel
//import android.app.NotificationManager
//import android.content.Context
//import android.os.Build
//import com.example.gurujiastro.R
//import com.google.firebase.messaging.FirebaseMessagingService
//import com.google.firebase.messaging.RemoteMessage
//
//class firebase : FirebaseMessagingService() {
//    override fun onNewToken(token: String) {
//        super.onNewToken(token)
//    }
//
//    override fun onMessageReceived(message: RemoteMessage) {
//        super.onMessageReceived(message)
//        message.notification?.let {
//            Notification(this, it.title, it.body)
//        }
//
//    }
//}
//
//fun Notification(context: Context, title: String?, body: String?) {
//    val channelId = "channel"
//    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
//
//    if (Build.VERSION.SDK_INT > Build.VERSION_CODES.O) {
//
//        val channel = NotificationChannel(
//            channelId,
//            "", NotificationManager.IMPORTANCE_HIGH
//        )
//
//        manager.createNotificationChannel(channel)
//    }
//
//    val notification = Notification.Builder(context)
//        .setContentTitle(title)
//        .setContentText(body)
//        .setSmallIcon(R.drawable.ic_launcher_foreground)
//        .build()
//
//    manager.notify(1, notification)
//}
