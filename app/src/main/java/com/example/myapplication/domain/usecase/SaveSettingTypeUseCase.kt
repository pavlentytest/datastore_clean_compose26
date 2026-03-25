package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.SettingType
import com.example.myapplication.domain.repository.SettingsRepository

class SaveSettingTypeUseCase(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(type: SettingType) = repository.saveSettingType(type)
}