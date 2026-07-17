package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.STATIONS
import com.example.data.Stamp
import com.example.data.StampRepository
import com.example.data.Station
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PassportViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: StampRepository
    val allStamps: StateFlow<List<Stamp>>
    
    private val _scannedStationEvent = MutableStateFlow<Station?>(null)
    val scannedStationEvent: StateFlow<Station?> = _scannedStationEvent.asStateFlow()

    private val _scanErrorMessage = MutableStateFlow<String?>(null)
    val scanErrorMessage: StateFlow<String?> = _scanErrorMessage.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = StampRepository(database.stampDao())
        allStamps = repository.allStamps.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    fun scanQRCode(qrcode: String): Boolean {
        val station = STATIONS.find { it.qrcode == qrcode }
        if (station == null) {
            _scanErrorMessage.value = "QR Code นี้ไม่ใช่พาสปอร์ตหนองเรือ"
            return false
        }

        val alreadyCollected = allStamps.value.any { it.qrcode == qrcode }
        if (alreadyCollected) {
            _scanErrorMessage.value = "คุณสะสมจุด \"${station.name}\" ไปเรียบร้อยแล้ว"
            return false
        }

        viewModelScope.launch {
            repository.insert(Stamp(qrcode = qrcode, stationId = station.id))
            _scannedStationEvent.value = station
        }
        return true
    }

    fun clearErrorMessage() {
        _scanErrorMessage.value = null
    }

    fun clearScannedEvent() {
        _scannedStationEvent.value = null
    }

    fun resetPassport() {
        viewModelScope.launch {
            repository.clear()
        }
    }
}
