package com.example.gods_cleaning_crew.ui.scanner

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SafetyScannerViewModel : ViewModel() {

    private val _scanResult = MutableStateFlow<String?>(null)
    val scanResult: StateFlow<String?> = _scanResult.asStateFlow()

    fun performScan() {
        viewModelScope.launch {
            _scanResult.value = null
            delay(2000)
            _scanResult.value =
                "WARNING: WHMIS Class D, Div 3 (Biohazard) Detected. Required PPE: N95 Respirator, Biohazard Suit."
        }
    }

    fun clearScan() {
        _scanResult.value = null
    }
}
