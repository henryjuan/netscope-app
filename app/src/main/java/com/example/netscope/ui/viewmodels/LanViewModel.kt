package com.example.netscope.ui.viewmodels

import android.app.Application
import android.content.Context
import android.net.wifi.WifiManager
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.InetAddress

class LanViewModel(application: Application) : AndroidViewModel(application) {

    private val _discoveredDevices = MutableStateFlow<List<String>>(emptyList())
    val discoveredDevices = _discoveredDevices.asStateFlow()

    private val _isScanning = MutableStateFlow(false)
    val isScanning = _isScanning.asStateFlow()

    fun startScan() {
        viewModelScope.launch(Dispatchers.IO) {
            _isScanning.value = true
            _discoveredDevices.value = emptyList()

            val context = getApplication<Application>().applicationContext
            val wifiManager = context.getSystemService(Context.WIFI_SERVICE) as WifiManager
            val connectionInfo = wifiManager.connectionInfo
            val ipAddress = connectionInfo.ipAddress
            val subnet = "${(ipAddress and 0xFF)}.${(ipAddress shr 8 and 0xFF)}.${(ipAddress shr 16 and 0xFF)}"

            for (i in 1..254) {
                val host = "$subnet.$i"
                val address = InetAddress.getByName(host)
                if (address.isReachable(100)) {
                    val currentDevices = _discoveredDevices.value.toMutableList()
                    currentDevices.add(host)
                    _discoveredDevices.value = currentDevices
                }
            }

            _isScanning.value = false
        }
    }
}
