package com.example.myapplication.presentation.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.model.SettingType
import com.example.myapplication.domain.usecase.GetSettingTypeUseCase
import com.example.myapplication.domain.usecase.SaveSettingTypeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val getSettingTypeUseCase: GetSettingTypeUseCase,
    private val saveSettingTypeUseCase: SaveSettingTypeUseCase
) : ViewModel() {

    val settingType: StateFlow<SettingType> = getSettingTypeUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(),
            initialValue = SettingType.OPTION_A
        )

    fun updateSettingType(newType: SettingType) {
        viewModelScope.launch {
            saveSettingTypeUseCase(newType)
        }
    }
}