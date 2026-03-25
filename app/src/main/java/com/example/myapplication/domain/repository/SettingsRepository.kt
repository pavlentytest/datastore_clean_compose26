package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.SettingType
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getSettingType(): Flow<SettingType>
    suspend fun saveSettingType(type: SettingType)
}