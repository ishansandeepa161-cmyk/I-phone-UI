package com.example.ioslauncher

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class NotificationListener : NotificationListenerService() {
    companion object {
        val activeNotificationsList = mutableListOf<String>()
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val title = sbn?.notification?.extras?.getString("android.title") ?: return
        val text = sbn.notification?.extras?.getString("android.text") ?: ""
        activeNotificationsList.add(0, "$title: $text")
    }
}
