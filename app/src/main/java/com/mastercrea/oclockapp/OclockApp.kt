package com.mastercrea.oclockapp

import android.app.Application
import com.mastercrea.oclockapp.notifications.NotificationHelper

class OclockApp : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationHelper(this).createNotificationChannel()
    }
}
