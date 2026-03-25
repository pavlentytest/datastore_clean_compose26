package com.example.myapplication.di

import com.example.myapplication.domain.repository.SettingsRepository
import com.example.myapplication.domain.usecase.GetSettingTypeUseCase
import com.example.myapplication.domain.usecase.SaveSettingTypeUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetSettingTypeUseCase(repository: SettingsRepository): GetSettingTypeUseCase =
        GetSettingTypeUseCase(repository)

    @Provides
    @Singleton
    fun provideSaveSettingTypeUseCase(repository: SettingsRepository): SaveSettingTypeUseCase =
        SaveSettingTypeUseCase(repository)
}