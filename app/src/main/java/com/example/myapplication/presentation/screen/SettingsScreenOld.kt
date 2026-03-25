package com.example.myapplication.presentation.screen

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.domain.model.SettingType
import com.example.myapplication.MyApp
import com.example.myapplication.presentation.viewmodel.SettingsViewModel

@Composable
fun SettingScreenOld() {

    /*val viewModel: SettingsViewModel = viewModel(
       factory = (LocalContext.current.applicationContext as MyApp)
            .settingsViewModelFactory
    )

    val currentType by viewModel.settingType.collectAsStateWithLifecycle()
    Log.d("RRR","CurrentType: ${currentType}")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Выберите значение", style = MaterialTheme.typography.titleMedium)

        SingleChoiceSegmentedButtonRow {
            SettingType.entries.forEach { option ->
                Log.d("RRR","${option}")
                SegmentedButton(
                    selected = currentType == option,
                    onClick = { viewModel.updateSettingType(option) },
                    shape = SegmentedButtonDefaults.itemShape(
                        index = SettingType.entries.indexOf(option),
                        count = 3
                    )
                ) {
                    Text(option.name)
                }
            }
        }
    }

     */
}