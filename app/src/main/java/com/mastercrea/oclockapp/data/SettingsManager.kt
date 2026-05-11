package com.mastercrea.oclockapp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class SettingsManager(private val context: Context) {

    companion object {
        val START_HOUR = intPreferencesKey("start_hour")
        val END_HOUR = intPreferencesKey("end_hour")
        val SERVICE_ENABLED = booleanPreferencesKey("service_enabled")
    }

    val startHour: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[START_HOUR] ?: 9 // Default 9 AM
    }

    val endHour: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[END_HOUR] ?: 17 // Default 5 PM
    }

    val isServiceEnabled: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[SERVICE_ENABLED] ?: false
    }

    suspend fun setStartHour(hour: Int) {
        context.dataStore.edit { preferences ->
            preferences[START_HOUR] = hour
        }
    }

    suspend fun setEndHour(hour: Int) {
        context.dataStore.edit { preferences ->
            preferences[END_HOUR] = hour
        }
    }

    suspend fun setServiceEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SERVICE_ENABLED] = enabled
        }
    }
}
