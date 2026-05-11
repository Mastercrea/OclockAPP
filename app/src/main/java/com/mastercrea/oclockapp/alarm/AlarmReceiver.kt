package com.mastercrea.oclockapp.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.mastercrea.oclockapp.data.SettingsManager
import com.mastercrea.oclockapp.notifications.NotificationHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.Calendar

class AlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val settingsManager = SettingsManager(context)
        val notificationHelper = NotificationHelper(context)
        val alarmScheduler = AlarmScheduler(context)

        val isTest = intent.getBooleanExtra(AlarmScheduler.EXTRA_IS_TEST, false)

        if (isTest) {
            notificationHelper.showHourlyNotification(Calendar.getInstance().get(Calendar.HOUR_OF_DAY))
            return
        }

        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val isEnabled = settingsManager.isServiceEnabled.first()
                if (isEnabled) {
                    val startHour = settingsManager.startHour.first()
                    val endHour = settingsManager.endHour.first()
                    val currentHour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)

                    // Range logic: if start <= end, then [start, end]. 
                    // If start > end, then [start, 23] or [0, end] (overnight).
                    val isInRange = if (startHour <= endHour) {
                        currentHour in startHour..endHour
                    } else {
                        currentHour >= startHour || currentHour <= endHour
                    }

                    if (isInRange) {
                        notificationHelper.showHourlyNotification(currentHour)
                    }
                    
                    // Always schedule next one if enabled
                    alarmScheduler.scheduleNextHourlyAlarm()
                }
            } finally {
                pendingResult.finish()
            }
        }
    }
}
