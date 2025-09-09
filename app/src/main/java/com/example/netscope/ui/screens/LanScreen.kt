package com.example.netscope.ui.screens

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
import com.example.netscope.ui.viewmodels.LanViewModel

@Composable
fun LanScreen(lanViewModel: LanViewModel = viewModel()) {
    val discoveredDevices by lanViewModel.discoveredDevices.collectAsState()
    val isScanning by lanViewModel.isScanning.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { lanViewModel.startScan() }, enabled = !isScanning) {
            Text("Scan LAN for Devices")
        }

        if (isScanning) {
            CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
        }

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(discoveredDevices) {
                Text(text = it, modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp))
            }
        }
    }
}