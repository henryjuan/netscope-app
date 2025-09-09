package com.example.netscope.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.net.InetSocketAddress
import java.net.Socket

class PortScannerViewModel : ViewModel() {

    private val _openPorts = MutableStateFlow<List<Int>>(emptyList())
    val openPorts = _openPorts.asStateFlow()

    private val _isScanning = MutableStateFlow(false)
    val isScanning = _isScanning.asStateFlow()

    fun startScan(ipAddress: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _isScanning.value = true
            _openPorts.value = emptyList()

            val commonPorts = listOf(21, 22, 23, 25, 53, 80, 110, 135, 139, 143, 443, 445, 993, 995, 1723, 3306, 3389, 5900, 8080)

            for (port in commonPorts) {
                try {
                    val socket = Socket()
                    socket.connect(InetSocketAddress(ipAddress, port), 500)
                    socket.close()

                    val currentOpenPorts = _openPorts.value.toMutableList()
                    currentOpenPorts.add(port)
                    _openPorts.value = currentOpenPorts
                } catch (e: Exception) {
                    // Port is closed
                }
            }

            _isScanning.value = false
        }
    }
}
