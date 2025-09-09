package com.example.netscope.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.example.netscope.ui.viewmodels.WifiViewModel

@Composable
fun WifiScreen(wifiViewModel: WifiViewModel = viewModel()) {
    val scanResults by wifiViewModel.scanResults.collectAsState()
    val isScanning by wifiViewModel.isScanning.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { wifiViewModel.startScan() }, enabled = !isScanning) {
            Text("Scan for Wi-Fi Networks")
        }

        if (isScanning) {
            CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
        }

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(scanResults) {
                Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Text("SSID: ${it.SSID}")
                    Text("BSSID: ${it.BSSID}")
                    Text("Signal: ${it.level} dBm")
                }
            }
        }
    }
}