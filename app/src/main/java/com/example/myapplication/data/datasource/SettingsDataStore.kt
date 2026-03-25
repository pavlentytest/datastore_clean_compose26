package com.example.myapplication.data.datasource

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.myapplication.domain.model.SettingType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

class SettingsDataStore(
    private val dataStore: DataStore<Preferences>
) {
    private val SETTING_KEY = stringPreferencesKey("setting_type")

    val settingType: Flow<SettingType> = dataStore.data
        .map { preferences ->
            val value = preferences[SETTING_KEY] ?: SettingType.OPTION_A.name
            SettingType.valueOf(value)
        }
        .catch { emit(SettingType.OPTION_A) }

    suspend fun saveSettingType(type: SettingType) {
        Log.d("RRR","Saved: ${type.name}")
        dataStore.edit { preferences ->
            preferences[SETTING_KEY] = type.name
        }
    }
}