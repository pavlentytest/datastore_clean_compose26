package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.SettingType
import com.example.myapplication.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

class GetSettingTypeUseCase(
    private val repository: SettingsRepository
) {
    operator fun invoke(): Flow<SettingType> = repository.getSettingType()
}