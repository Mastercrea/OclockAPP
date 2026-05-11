package com.mastercrea.oclockapp.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.mastercrea.oclockapp.data.SettingsManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val settingsManager = SettingsManager(context)
            val alarmScheduler = AlarmScheduler(context)

            val pendingResult = goAsync()
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val isEnabled = settingsManager.isServiceEnabled.first()
                    if (isEnabled) {
                        alarmScheduler.scheduleNextHourlyAlarm()
                    }
                } finally {
                    pendingResult.finish()
                }
            }
        }
    }
}
