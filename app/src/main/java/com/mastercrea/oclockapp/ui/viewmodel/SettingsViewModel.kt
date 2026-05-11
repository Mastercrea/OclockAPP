package com.mastercrea.oclockapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mastercrea.oclockapp.alarm.AlarmScheduler
import com.mastercrea.oclockapp.data.SettingsManager
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val settingsManager: SettingsManager,
    private val alarmScheduler: AlarmScheduler
) : ViewModel() {

    val isServiceEnabled: StateFlow<Boolean> = settingsManager.isServiceEnabled
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val startHour: StateFlow<Int> = settingsManager.startHour
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 9)

    val endHour: StateFlow<Int> = settingsManager.endHour
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 17)

    fun toggleService(enabled: Boolean) {
        viewModelScope.launch {
            settingsManager.setServiceEnabled(enabled)
            if (enabled) {
                alarmScheduler.scheduleNextHourlyAlarm()
            } else {
                alarmScheduler.cancelAlarm()
            }
        }
    }

    fun setStartHour(hour: Int) {
        viewModelScope.launch {
            settingsManager.setStartHour(hour)
        }
    }

    fun setEndHour(hour: Int) {
        viewModelScope.launch {
            settingsManager.setEndHour(hour)
        }
    }

    fun triggerTestNotification() {
        alarmScheduler.scheduleTestAlarm()
    }
}
