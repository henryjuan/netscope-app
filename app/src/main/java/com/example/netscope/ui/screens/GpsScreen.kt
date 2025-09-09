package com.example.netscope.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.netscope.ui.viewmodels.GpsViewModel

@Composable
fun GpsScreen(gpsViewModel: GpsViewModel = viewModel()) {
    val locationInfo by gpsViewModel.locationInfo.collectAsState()
    val isListening by gpsViewModel.isListening.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        if (isListening) {
            Button(onClick = { gpsViewModel.stopListening() }) {
                Text("Stop GPS Listening")
            }
        } else {
            Button(onClick = { gpsViewModel.startListening() }) {
                Text("Start GPS Listening")
            }
        }

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(locationInfo.toList()) { (key, value) ->
                Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Text("$key: $value")
                }
            }
        }
    }
}