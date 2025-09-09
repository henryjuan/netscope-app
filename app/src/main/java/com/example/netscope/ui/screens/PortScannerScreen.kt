package com.example.netscope.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.netscope.ui.viewmodels.PortScannerViewModel

@Composable
fun PortScannerScreen(portScannerViewModel: PortScannerViewModel = viewModel()) {
    var ipAddress by remember { mutableStateOf("") }
    val openPorts by portScannerViewModel.openPorts.collectAsState()
    val isScanning by portScannerViewModel.isScanning.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = ipAddress,
            onValueChange = { ipAddress = it },
            label = { Text("IP Address") }
        )

        Button(
            onClick = { portScannerViewModel.startScan(ipAddress) },
            enabled = !isScanning && ipAddress.isNotEmpty()
        ) {
            Text("Scan Ports")
        }

        if (isScanning) {
            Text("Scanning...", modifier = Modifier.padding(top = 16.dp))
        }

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(openPorts) {
                Text("Port $it is open")
            }
        }
    }
}