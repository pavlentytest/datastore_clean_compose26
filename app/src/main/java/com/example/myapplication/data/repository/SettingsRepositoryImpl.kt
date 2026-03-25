package com.example.myapplication.data.repository

import android.util.Log
import com.example.myapplication.data.datasource.SettingsDataStore
import com.example.myapplication.domain.model.SettingType
import com.example.myapplication.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(
    private val settingsDataStore: SettingsDataStore
) : SettingsRepository {

    override fun getSettingType(): Flow<SettingType> = settingsDataStore.settingType

    override suspend fun saveSettingType(type: SettingType) {
        settingsDataStore.saveSettingType(type)
    }
}