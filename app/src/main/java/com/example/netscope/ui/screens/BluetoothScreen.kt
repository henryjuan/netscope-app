package com.example.netscope.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.netscope.ui.viewmodels.BluetoothViewModel

@SuppressLint("MissingPermission")
@Composable
fun BluetoothScreen(bluetoothViewModel: BluetoothViewModel = viewModel()) {
    val discoveredDevices by bluetoothViewModel.discoveredDevices.collectAsState()
    val isScanning by bluetoothViewModel.isScanning.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { bluetoothViewModel.startScan() }, enabled = !isScanning) {
            Text("Scan for Bluetooth Devices")
        }

        if (isScanning) {
            CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
        }

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(discoveredDevices) {
                Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Text("Name: ${it.name ?: "Unknown"}")
                    Text("Address: ${it.address}")
                }
            }
        }
    }
}