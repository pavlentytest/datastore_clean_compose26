package com.example.myapplication

import android.app.Application
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.datasource.SettingsDataStore
import com.example.myapplication.data.repository.SettingsRepositoryImpl
import com.example.myapplication.domain.repository.SettingsRepository
import com.example.myapplication.domain.usecase.GetSettingTypeUseCase
import com.example.myapplication.domain.usecase.SaveSettingTypeUseCase
import com.example.myapplication.presentation.viewmodel.SettingsViewModel

class MyAppOld : Application() {

    private val preferencesDataStore: DataStore<Preferences> by lazy {
        PreferenceDataStoreFactory.create(
            produceFile = { applicationContext.preferencesDataStoreFile("app_settings") }
        )
    }

    private val settingsDataStore: SettingsDataStore by lazy {
        SettingsDataStore(preferencesDataStore)
    }

    private val settingsRepository: SettingsRepository by lazy {
        SettingsRepositoryImpl(settingsDataStore)
    }

    private val getSettingTypeUseCase: GetSettingTypeUseCase by lazy {
        GetSettingTypeUseCase(settingsRepository)
    }

    private val saveSettingTypeUseCase: SaveSettingTypeUseCase by lazy {
        SaveSettingTypeUseCase(settingsRepository)
    }


    val settingsViewModelFactory: ViewModelProvider.Factory by lazy {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
                    return SettingsViewModel(
                        getSettingTypeUseCase,
                        saveSettingTypeUseCase
                    ) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }
}